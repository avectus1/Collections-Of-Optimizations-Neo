package com.misanthropy.collections_of_optimizations.mixin.lithostitched;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.SurfaceLazyAccess;
import java.util.List;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

/**
 * Lithostitched's {@code all_of} surface condition is tested for every block of every column its rule covers. It
 * walks its list through an iterator each time; walk an array instead. When every condition in it is one of
 * vanilla's lazy conditions (biome, noise, Y, water, stone depth, steep, hole...) of the same chunk, the answer can
 * only change when that chunk's column or block moves on (vanilla's own lazy conditions rely on the same two
 * counters), so it is kept until one of them does. Same order, same short-circuit, same answers.
 */
@Pseudo
@Mixin(targets = "dev.worldgen.lithostitched.impl.worldgen.surface.condition.AllOfCondition$Condition", remap = false)
public abstract class MixinAllOfSurfaceCondition {

    @Shadow @Final private List<SurfaceRules.Condition> conditions;

    @Unique private SurfaceRules.Condition[] coo$array;
    @Unique private SurfaceLazyAccess.Context coo$lazyContext;
    @Unique private boolean coo$has;
    @Unique private long coo$xz;
    @Unique private long coo$y;
    @Unique private boolean coo$result;

    /**
     * @author Collections of Optimizations
     * @reason An injector here allocated a callback object on every test; the body is short enough to own. With the
     * option off this runs exactly the original loop.
     */
    @Overwrite
    public boolean test() {
        if (!CoOConfig.lithostitchedFastAllOf) {
            for (SurfaceRules.Condition condition : this.conditions) {
                if (!condition.test()) {
                    return false;
                }
            }
            return true;
        }
        SurfaceRules.Condition[] array = coo$array;
        if (array == null) {
            array = coo$prepare();
        }
        SurfaceLazyAccess.Context context = coo$lazyContext;
        if (context == null) {
            return coo$all(array);
        }
        long xz = context.coo$lastUpdateXZ();
        long y = context.coo$lastUpdateY();
        if (coo$has && xz == coo$xz && y == coo$y) {
            return coo$result;
        }
        boolean result = coo$all(array);
        coo$xz = xz;
        coo$y = y;
        coo$result = result;
        coo$has = true;
        return result;
    }

    @Unique
    private SurfaceRules.Condition[] coo$prepare() {
        SurfaceRules.Condition[] array = conditions.toArray(new SurfaceRules.Condition[0]);
        Object shared = null;
        boolean lazy = array.length > 0;
        for (SurfaceRules.Condition condition : array) {
            if (!(condition instanceof SurfaceLazyAccess access) || condition.getClass().getName().indexOf("net.minecraft.") != 0) {
                lazy = false;
                break;
            }
            Object context = access.coo$context();
            if (context == null || shared != null && context != shared) {
                lazy = false;
                break;
            }
            shared = context;
        }
        coo$lazyContext = lazy && shared instanceof SurfaceLazyAccess.Context c ? c : null;
        coo$array = array;
        return array;
    }

    @Unique
    private static boolean coo$all(SurfaceRules.Condition[] array) {
        for (SurfaceRules.Condition condition : array) {
            if (!condition.test()) {
                return false;
            }
        }
        return true;
    }
}
