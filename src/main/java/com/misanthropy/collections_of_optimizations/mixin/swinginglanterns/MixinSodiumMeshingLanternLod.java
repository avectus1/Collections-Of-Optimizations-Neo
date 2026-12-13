package com.misanthropy.collections_of_optimizations.mixin.swinginglanterns;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.misanthropy.collections_of_optimizations.core.LanternLod;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildContext;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildOutput;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.tasks.ChunkBuilderMeshingTask;
import net.caffeinemc.mods.sodium.client.util.task.CancellationToken;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Lets a far hanging lantern into Sodium's chunk mesh as a plain block: Swinging Lanterns makes hanging lanterns
 * invisible to the mesher and draws them itself every frame. Also tells the lantern LOD which block is being
 * meshed, and that a chunk mesh is being built on this thread.
 */
@Mixin(value = ChunkBuilderMeshingTask.class, remap = false)
public abstract class MixinSodiumMeshingLanternLod {
    private static final String EXECUTE = "execute(Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/ChunkBuildContext;Lnet/caffeinemc/mods/sodium/client/util/task/CancellationToken;)Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/ChunkBuildOutput;";

    @WrapMethod(method = EXECUTE, require = 0)
    private ChunkBuildOutput coo$markMeshing(ChunkBuildContext context, CancellationToken token, Operation<ChunkBuildOutput> original) {
        int[] depth = LanternLod.MESHING.get();
        depth[0]++;
        try {
            return original.call(context, token);
        } finally {
            depth[0]--;
        }
    }

    @WrapOperation(method = EXECUTE, require = 0, at = @At(value = "INVOKE",
            target = "Lnet/caffeinemc/mods/sodium/client/world/LevelSlice;getBlockState(III)Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState coo$rememberXyz(LevelSlice slice, int x, int y, int z, Operation<BlockState> original) {
        int[] at = LanternLod.MESH_XYZ.get();
        at[0] = x;
        at[1] = y;
        at[2] = z;
        return original.call(slice, x, y, z);
    }

    @WrapOperation(method = EXECUTE, require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/state/BlockState;getRenderShape()Lnet/minecraft/world/level/block/RenderShape;"))
    private RenderShape coo$farLanternInMesh(BlockState state, Operation<RenderShape> original) {
        RenderShape shape = original.call(state);
        if (shape == RenderShape.INVISIBLE && LanternLod.enabled() && LanternLod.isHangingLantern(state)) {
            int[] at = LanternLod.MESH_XYZ.get();
            if (LanternLod.far(at[0], at[2])) {
                LanternLod.recordMeshed(new BlockPos(at[0], at[1], at[2]), true);
                return RenderShape.MODEL;
            }
            LanternLod.recordMeshed(new BlockPos(at[0], at[1], at[2]), false);
        }
        return shape;
    }

    @WrapOperation(method = EXECUTE, require = 0, at = @At(value = "INVOKE",
            target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer;renderModel(Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;)V"))
    private void coo$rememberPos(BlockRenderer renderer, BakedModel model, BlockState state, BlockPos pos, BlockPos origin, Operation<Void> original) {
        LanternLod.MESH_POS.set(pos);
        try {
            original.call(renderer, model, state, pos, origin);
        } finally {
            LanternLod.MESH_POS.remove();
        }
    }
}
