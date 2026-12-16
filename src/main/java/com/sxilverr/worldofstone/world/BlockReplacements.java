package com.sxilverr.worldofstone.world;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sxilverr.worldofstone.api.ModInfo;
import com.sxilverr.worldofstone.api.enums.StrataVariant;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class BlockReplacements extends SimpleJsonResourceReloadListener {

    private static final long PICK_SALT = 0x5EEDB10CL;
    private static volatile Rules rules = new Rules(Map.of(), Map.of());

    public BlockReplacements() {
        super(new Gson(), "worldofstone/replacements");
    }

    static boolean has(BlockState state) {
        Rules r = rules;
        if (r.blocks.containsKey(state.getBlock())) return true;
        for (TagKey<Block> tag : r.tags.keySet()) {
            if (state.is(tag)) return true;
        }
        return false;
    }

    static BlockState replace(BlockState state, StrataVariant variant, BlockPos pos) {
        Targets targets = find(rules, state, variant.ordinal());
        return targets == null ? null : StrataWorldgen.copyProperties(targets.pick(pos).defaultBlockState(), state);
    }

    private static Targets find(Rules r, BlockState state, int variant) {
        Targets[] exact = r.blocks.get(state.getBlock());
        if (exact != null && exact[variant] != null) return exact[variant];
        for (Map.Entry<TagKey<Block>, Targets[]> entry : r.tags.entrySet()) {
            Targets targets = entry.getValue()[variant];
            if (targets != null && state.is(entry.getKey())) return targets;
        }
        return null;
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        Map<Block, Targets[]> blocks = new HashMap<>();
        Map<TagKey<Block>, Targets[]> tags = new LinkedHashMap<>();
        for (JsonElement file : files.values()) {
            try {
                JsonObject json = GsonHelper.convertToJsonObject(file, "replacements file");
                List<StrataVariant> regions = regions(json.get("region"));
                for (Map.Entry<String, JsonElement> entry : GsonHelper.getAsJsonObject(json, "replacements").entrySet()) {
                    String source = entry.getKey();
                    Targets[] slots;
                    if (source.startsWith("#")) {
                        slots = tags.computeIfAbsent(TagKey.create(Registries.BLOCK, ModInfo.id(source.substring(1))), t -> new Targets[StrataVariant.ALL.size()]);
                    } else {
                        Optional<Block> from = BuiltInRegistries.BLOCK.getOptional(ModInfo.id(source));
                        if (from.isEmpty()) continue;
                        slots = blocks.computeIfAbsent(from.get(), b -> new Targets[StrataVariant.ALL.size()]);
                    }
                    for (StrataVariant variant : regions) {
                        Targets targets = targets(entry.getValue(), variant);
                        if (targets != null) slots[variant.ordinal()] = targets;
                    }
                }
            } catch (RuntimeException ignored) {
            }
        }
        rules = new Rules(blocks, tags);
    }

    private static List<StrataVariant> regions(JsonElement element) {
        List<StrataVariant> regions = new ArrayList<>();
        for (JsonElement entry : list(element)) {
            String name = GsonHelper.convertToString(entry, "region");
            String path = name.equals("*") ? name : ModInfo.id(name).getPath();
            for (StrataVariant variant : StrataVariant.ALL) {
                if (path.equals("*") || path.equals(variant.toString()) || path.equals(variant.family.toString())) regions.add(variant);
            }
        }
        return regions;
    }

    private static Targets targets(JsonElement value, StrataVariant variant) {
        List<Block> blocks = new ArrayList<>();
        List<Integer> upTo = new ArrayList<>();
        int total = 0;
        for (JsonElement entry : list(value)) {
            JsonObject object = entry.isJsonObject() ? entry.getAsJsonObject() : null;
            String id = object == null ? GsonHelper.convertToString(entry, "block") : GsonHelper.getAsString(object, "block");
            int weight = object == null ? 1 : GsonHelper.getAsInt(object, "weight", 1);
            Optional<Block> block = BuiltInRegistries.BLOCK.getOptional(ModInfo.id(id.replace("{region}", variant.toString())));
            if (block.isEmpty() || weight <= 0) continue;
            total += weight;
            blocks.add(block.get());
            upTo.add(total);
        }
        return blocks.isEmpty() ? null : new Targets(blocks.toArray(Block[]::new), upTo.stream().mapToInt(Integer::intValue).toArray());
    }

    private static Iterable<JsonElement> list(JsonElement element) {
        return element.isJsonArray() ? element.getAsJsonArray() : List.of(element);
    }

    private record Rules(Map<Block, Targets[]> blocks, Map<TagKey<Block>, Targets[]> tags) {
    }

    private record Targets(Block[] blocks, int[] upTo) {

        Block pick(BlockPos pos) {
            if (blocks.length == 1) return blocks[0];
            int roll = StrataWorldgen.hash(pos.getX(), pos.getY(), pos.getZ(), PICK_SALT) % upTo[upTo.length - 1];
            int i = 0;
            while (roll >= upTo[i]) i++;
            return blocks[i];
        }
    }
}
