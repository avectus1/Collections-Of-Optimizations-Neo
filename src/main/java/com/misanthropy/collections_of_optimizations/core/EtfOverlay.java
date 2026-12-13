package com.misanthropy.collections_of_optimizations.core;

import com.mojang.blaze3d.vertex.VertexConsumer;
import traben.entity_texture_features.features.texture_handlers.ETFTexture;
import traben.entity_texture_features.utils.ETFVertexConsumer;

/**
 * Entity Texture Features draws emissive and enchanted overlays from inside the vertex consumer of a pass, so a pass
 * copied from another one would lose them. Only loaded when ETF is installed. Ported from Collections of
 * Optimizations 6.0.19.
 */
final class EtfOverlay {

    private EtfOverlay() {
    }

    static boolean overlaid(VertexConsumer consumer) {
        try {
            ETFTexture texture = consumer instanceof ETFVertexConsumer etf ? etf.etf$getETFTexture() : null;
            return texture != null && (texture.isEmissive() || texture.isEnchanted());
        } catch (Throwable throwable) {
            return true;
        }
    }
}
