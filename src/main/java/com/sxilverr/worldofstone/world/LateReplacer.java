package com.sxilverr.worldofstone.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class LateReplacer {

    public static void run(WorldGenLevel level, ChunkGenerator generator, ChunkAccess chunk) {
        BlockPos origin = chunk.getPos().getWorldPosition();
        for (HolderSet<PlacedFeature> step : generator.getBiomeGenerationSettings(level.getBiome(origin)).features()) {
            for (Holder<PlacedFeature> placed : step) {
                Feature<?> feature = placed.value().feature().value().feature();
                if (feature instanceof NoiseReplacerFeature || feature instanceof StrataReplacerFeature
                        || feature instanceof BlobReplacerFeature || feature instanceof VanillaHostSurfaceFeature) {
                    placed.value().place(level, generator, level.getRandom(), origin);
                }
            }
        }
    }

    private LateReplacer() {
    }
}
