package com.sxilverr.worldofstone.mixin;

import com.mojang.datafixers.util.Either;
import com.sxilverr.worldofstone.world.LateReplacer;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ThreadedLevelLightEngine;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;

@Mixin(ChunkStatus.class)
public abstract class ChunkStatusMixin {

    @Inject(method = "generate", at = @At("HEAD"))
    private void wos$replaceLateBlocks(Executor executor, ServerLevel level, ChunkGenerator generator, StructureTemplateManager templates,
                                       ThreadedLevelLightEngine lightEngine,
                                       Function<ChunkAccess, CompletableFuture<Either<ChunkAccess, ChunkHolder.ChunkLoadingFailure>>> toFull,
                                       List<ChunkAccess> chunks,
                                       CallbackInfoReturnable<CompletableFuture<Either<ChunkAccess, ChunkHolder.ChunkLoadingFailure>>> cir) {
        if ((Object) this == ChunkStatus.LIGHT) {
            LateReplacer.run(new WorldGenRegion(level, chunks, ChunkStatus.LIGHT, 0), generator, chunks.get(chunks.size() / 2));
        }
    }
}
