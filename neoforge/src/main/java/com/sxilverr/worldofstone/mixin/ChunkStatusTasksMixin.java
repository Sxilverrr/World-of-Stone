package com.sxilverr.worldofstone.mixin;

import com.sxilverr.worldofstone.world.LateReplacer;
import net.minecraft.server.level.GenerationChunkHolder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.StaticCache2D;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.chunk.status.ChunkStatusTasks;
import net.minecraft.world.level.chunk.status.ChunkStep;
import net.minecraft.world.level.chunk.status.WorldGenContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;

@Mixin(ChunkStatusTasks.class)
public abstract class ChunkStatusTasksMixin {

    @Inject(method = "light", at = @At("HEAD"))
    private static void wos$replaceLateBlocks(WorldGenContext context, ChunkStep step, StaticCache2D<GenerationChunkHolder> chunks,
                                              ChunkAccess chunk, CallbackInfoReturnable<CompletableFuture<ChunkAccess>> cir) {
        if (chunk.getPersistedStatus().isBefore(ChunkStatus.LIGHT)) {
            ChunkStep writable = new ChunkStep(step.targetStatus(), step.directDependencies(), step.accumulatedDependencies(), 0, step.task());
            LateReplacer.run(new WorldGenRegion(context.level(), chunks, writable, chunk), context.generator(), chunk);
        }
    }
}
