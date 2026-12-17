package com.misanthropy.collections_of_optimizations.mixin.swinginglanterns;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import com.misanthropy.collections_of_optimizations.core.LanternLod;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildContext;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildOutput;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.tasks.ChunkBuilderMeshingTask;
import net.caffeinemc.mods.sodium.client.util.task.CancellationToken;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Lets a far hanging lantern into Sodium's chunk mesh as a plain block: Swinging Lanterns makes hanging lanterns
 * invisible to the mesher and draws them itself every frame. Also tells the lantern LOD which block is being
 * meshed, and that a chunk mesh is being built on this thread.
 *
 * The per-block hooks only write a field of this thread's state, fetched once per chunk: no thread-local
 * lookups, removals or wrapper objects per block.
 */
@Mixin(value = ChunkBuilderMeshingTask.class, remap = false)
public abstract class MixinSodiumMeshingLanternLod {
    private static final String EXECUTE = "execute(Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/ChunkBuildContext;Lnet/caffeinemc/mods/sodium/client/util/task/CancellationToken;)Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/ChunkBuildOutput;";
    private static final String RENDER_MODEL = "Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer;renderModel(Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/BlockPos;)V";

    @Unique
    private LanternLod.MeshState coo$mesh;

    @WrapMethod(method = EXECUTE, require = 0)
    private ChunkBuildOutput coo$markMeshing(ChunkBuildContext context, CancellationToken token, Operation<ChunkBuildOutput> original) {
        LanternLod.MeshState mesh = LanternLod.MESH.get();
        LanternLod.MeshState outer = this.coo$mesh;
        BlockPos outerPos = mesh.pos;
        this.coo$mesh = mesh;
        mesh.pos = null;
        mesh.depth++;
        try {
            return original.call(context, token);
        } finally {
            mesh.depth--;
            mesh.pos = outerPos;
            this.coo$mesh = outer;
        }
    }

    @ModifyExpressionValue(method = EXECUTE, require = 0, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/state/BlockState;getRenderShape()Lnet/minecraft/world/level/block/RenderShape;"))
    private RenderShape coo$farLanternInMesh(RenderShape shape, @Local(ordinal = 0) BlockState state, @Local(ordinal = 0) BlockPos.MutableBlockPos blockPos) {
        if (shape == RenderShape.INVISIBLE && LanternLod.enabled() && LanternLod.isHangingLantern(state)) {
            boolean far = LanternLod.far(blockPos.getX(), blockPos.getZ());
            LanternLod.recordMeshed(blockPos, far);
            if (far) {
                return RenderShape.MODEL;
            }
        }
        return shape;
    }

    @ModifyArg(method = EXECUTE, require = 0, index = 2, at = @At(value = "INVOKE", target = RENDER_MODEL))
    private BlockPos coo$rememberPos(BlockPos pos) {
        LanternLod.MeshState mesh = this.coo$mesh;
        if (mesh != null) {
            mesh.pos = pos;
        }
        return pos;
    }

    @Inject(method = EXECUTE, require = 0, at = @At(value = "INVOKE", target = RENDER_MODEL, shift = At.Shift.AFTER))
    private void coo$forgetPos(ChunkBuildContext context, CancellationToken token, CallbackInfoReturnable<ChunkBuildOutput> cir) {
        LanternLod.MeshState mesh = this.coo$mesh;
        if (mesh != null) {
            mesh.pos = null;
        }
    }
}
