package com.misanthropy.collections_of_optimizations.mixin.continuity;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import java.util.List;
import me.pepperbell.continuity.api.client.EmissiveSpriteApi;
import me.pepperbell.continuity.client.model.EmissiveBakedModel;
import me.pepperbell.continuity.client.model.ModelObjectsContainer;
import me.pepperbell.continuity.client.model.bakedmodel.ForwardingBakedModel;
import me.pepperbell.continuity.client.render.QuadCollection;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SingleThreadedRandomSource;
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Continuity's emissive textures wrap every block model. For each block it meshes it copied every quad of the model
 * into a collector (and cleared the collector's tables first) just to find out whether any of them has an emissive
 * texture, which almost none do. Look at the quads' textures first: with no emissive one among them Continuity would
 * end up returning nothing anyway, so return nothing right away. Blocks that do have one go through the normal path.
 */
@Mixin(value = EmissiveBakedModel.class, remap = false)
public abstract class MixinContinuityEmissiveSkip {
    @Unique
    private static final Direction[] COO$FACES = {Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, null};

    @Inject(method = "process", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$skipPlainModels(BlockPos pos, BlockState state, ModelData data, ModelObjectsContainer container,
                                     @org.spongepowered.asm.mixin.injection.Coerce Object quadTransform, CallbackInfoReturnable<QuadCollection> cir) {
        if (!CoOConfig.continuitySkipPlainEmissive) {
            return;
        }
        BakedModel original = ((ForwardingBakedModel) (Object) this).getWrappedModel();
        long seed = state.getSeed(pos);
        SingleThreadedRandomSource random = new SingleThreadedRandomSource(seed);
        ChunkRenderTypeSet layers = original.getRenderTypes(state, random, data);
        if (layers.isEmpty()) {
            cir.setReturnValue(null);
            return;
        }
        EmissiveSpriteApi api = EmissiveSpriteApi.get();
        for (RenderType layer : layers) {
            for (Direction face : COO$FACES) {
                random.setSeed(seed);
                List<BakedQuad> quads = original.getQuads(state, face, random, data, layer);
                for (int i = 0, n = quads.size(); i < n; i++) {
                    TextureAtlasSprite sprite = quads.get(i).getSprite();
                    if (sprite != null && api.getEmissiveSprite(sprite) != null) {
                        return;
                    }
                }
            }
        }
        cir.setReturnValue(null);
    }
}
