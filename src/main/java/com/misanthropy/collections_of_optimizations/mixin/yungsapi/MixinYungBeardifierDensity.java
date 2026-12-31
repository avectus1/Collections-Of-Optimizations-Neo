package com.misanthropy.collections_of_optimizations.mixin.yungsapi;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.YungBeardCache;
import com.misanthropy.collections_of_optimizations.core.YungBeardHolder;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.adaptations.EnhancedTerrainAdaptation;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.aquiferoverride.AquiferOverride;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierData;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierHelper;
import net.minecraft.world.level.levelgen.DensityFunction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * YUNG's terrain adaptation density, from boxes worked out once per chunk instead of rebuilt for every sample, and
 * nothing at all for chunks without YUNG pieces nearby. Same sums in the same order, so the same terrain.
 */
@Mixin(value = EnhancedBeardifierHelper.class, remap = false)
public abstract class MixinYungBeardifierDensity {
    @org.spongepowered.asm.mixin.Unique
    private static final boolean COO_VERIFY = System.getenv("COO_VERIFY_YUNG") != null;
    @org.spongepowered.asm.mixin.Unique
    private static final ThreadLocal<double[]> COO_EXPECTED = ThreadLocal.withInitial(() -> new double[2]);
    @org.spongepowered.asm.mixin.Unique
    private static final java.util.concurrent.atomic.AtomicLong COO_CHECKED = new java.util.concurrent.atomic.AtomicLong();
    @org.spongepowered.asm.mixin.Unique
    private static final java.util.concurrent.atomic.AtomicLong COO_DIFFERENT = new java.util.concurrent.atomic.AtomicLong();
    @org.spongepowered.asm.mixin.Unique
    private static final java.util.concurrent.atomic.AtomicLong COO_NONEMPTY = new java.util.concurrent.atomic.AtomicLong();

    @Inject(method = "computeDensity", at = @At("RETURN"), require = 0)
    private static void coo$verify(DensityFunction.FunctionContext ctx, double density, EnhancedBeardifierData data, CallbackInfoReturnable<Double> cir) {
        if (!COO_VERIFY) return;
        double[] e = COO_EXPECTED.get();
        if (e[1] == 0) return;
        e[1] = 0;
        long n = COO_CHECKED.incrementAndGet();
        if (Double.doubleToLongBits(e[0]) != Double.doubleToLongBits(cir.getReturnValueD())) {
            if (COO_DIFFERENT.incrementAndGet() < 10) org.slf4j.LoggerFactory.getLogger("CoO").warn("yung beard differs: {} vs {}", e[0], cir.getReturnValueD());
        }
        if ((n & ((1 << 22) - 1)) == 0) org.slf4j.LoggerFactory.getLogger("CoO").info("yung beard verify: {} checked, {} with pieces, {} different", n, COO_NONEMPTY.get(), COO_DIFFERENT.get());
    }
    @Inject(method = "computeDensity", at = @At("HEAD"), cancellable = true, require = 0)
    private static void coo$cachedDensity(DensityFunction.FunctionContext ctx, double density, EnhancedBeardifierData data, CallbackInfoReturnable<Double> cir) {
        if (!CoOConfig.yungsapiCacheBeardifierBoxes || !(data instanceof YungBeardHolder holder)) return;
        YungBeardCache cache = holder.coo$yungCache();
        if (cache == null) {
            cache = YungBeardCache.build(data);
            holder.coo$setYungCache(cache);
        }
        if (cache.isEmpty()) {
            if (COO_VERIFY) { double[] e = COO_EXPECTED.get(); e[0] = density; e[1] = 1; return; }
            cir.setReturnValue(density);
            return;
        }
        if (COO_VERIFY) COO_NONEMPTY.incrementAndGet();
        int x = ctx.blockX();
        int y = ctx.blockY();
        int z = ctx.blockZ();
        AquiferOverride aquiferOverride = AquiferOverride.NONE;
        int[] boxes = cache.boxes;
        EnhancedTerrainAdaptation[] pieceAdaptations = cache.pieceAdaptations;
        for (int i = 0; i < pieceAdaptations.length; i++) {
            int o = i * 6;
            EnhancedTerrainAdaptation adaptation = pieceAdaptations[i];
            int xDistance = Math.max(0, Math.max(boxes[o] - x, x - boxes[o + 3]));
            int yDistance = Math.max(0, Math.max(boxes[o + 1] - y, y - boxes[o + 4]));
            int zDistance = Math.max(0, Math.max(boxes[o + 2] - z, z - boxes[o + 5]));
            int yDistanceToBottom = y - boxes[o + 1];
            double densityFactor = 0.0;
            if (adaptation != EnhancedTerrainAdaptation.NONE) {
                densityFactor = adaptation.computeDensityFactor(xDistance, yDistance, zDistance, yDistanceToBottom) * 0.8;
            }
            density += densityFactor;
            if (densityFactor != 0.0 && adaptation.getAquiferOverride() != AquiferOverride.NONE) {
                aquiferOverride = adaptation.getAquiferOverride();
            }
        }
        int[] junctions = cache.junctions;
        EnhancedTerrainAdaptation[] junctionAdaptations = cache.junctionAdaptations;
        for (int i = 0; i < junctionAdaptations.length; i++) {
            EnhancedTerrainAdaptation adaptation = junctionAdaptations[i];
            int xDistance = x - junctions[i * 3];
            int yDistance = y - junctions[i * 3 + 1];
            int zDistance = z - junctions[i * 3 + 2];
            double densityFactor = adaptation.computeDensityFactor(xDistance, yDistance, zDistance, yDistance) * 0.4;
            density += densityFactor;
            if (densityFactor != 0.0 && adaptation.getAquiferOverride() != AquiferOverride.NONE) {
                aquiferOverride = adaptation.getAquiferOverride();
            }
        }
        if (COO_VERIFY) { double[] e = COO_EXPECTED.get(); e[0] = density; e[1] = 1; return; }
        if (aquiferOverride != AquiferOverride.NONE) {
            YungBeardifierHelperInvoker.coo$updateAquiferOverrideMask(data, aquiferOverride, x, y, z);
        }
        cir.setReturnValue(density);
    }
}
