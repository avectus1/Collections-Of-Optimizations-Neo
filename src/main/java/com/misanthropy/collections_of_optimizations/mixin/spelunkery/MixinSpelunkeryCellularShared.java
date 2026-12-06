package com.misanthropy.collections_of_optimizations.mixin.spelunkery;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import com.misanthropy.collections_of_optimizations.core.CellularSearchMemo;
import com.ordana.spelunkery.worldgen.feature_configs.util.FastNoiseLite;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Spelunkery's stone stripes read two cellular noises at the same point for every stone block underground: one for
 * the cell value and one for the distance ratio. Both have the same seed, frequency and rotation, so both run the
 * exact same 27 cell search and only differ in what they hand back from it. Remember the last search on each thread
 * (cell hash and both distances, before any square root) and let the second noise read its answer from it.
 * The search below is the Euclidean branch of FastNoiseLite's SingleCellular, step for step, so every value is the
 * same bit for bit; Manhattan and Hybrid distances are left to the original code.
 */
@Mixin(value = FastNoiseLite.class, remap = false)
public abstract class MixinSpelunkeryCellularShared {
    @Shadow
    private FastNoiseLite.CellularDistanceFunction mCellularDistanceFunction;
    @Shadow
    private FastNoiseLite.CellularReturnType mCellularReturnType;
    @Shadow
    private float mCellularJitterModifier;
    @Shadow
    @Final
    private static float[] RandVecs3D;

    @Shadow
    private static int FastRound(double f) {
        throw new AssertionError();
    }

    @Shadow
    private static float FastMin(float a, float b) {
        throw new AssertionError();
    }

    @Shadow
    private static float FastMax(float a, float b) {
        throw new AssertionError();
    }

    @Shadow
    private static float FastSqrt(float f) {
        throw new AssertionError();
    }

    @Shadow
    private static int Hash(int seed, int xPrimed, int yPrimed, int zPrimed) {
        throw new AssertionError();
    }

    @Unique
    private static final int COO$PRIME_X = 501125321;
    @Unique
    private static final int COO$PRIME_Y = 1136930381;
    @Unique
    private static final int COO$PRIME_Z = 1720413743;

    @Inject(method = "SingleCellular(IDDD)F", at = @At("HEAD"), cancellable = true, require = 0)
    private void coo$sharedSearch(int seed, double x, double y, double z, CallbackInfoReturnable<Float> cir) {
        if (!CoOConfig.spelunkerySharedCellularSearch) {
            return;
        }
        boolean euclidean = this.mCellularDistanceFunction == FastNoiseLite.CellularDistanceFunction.Euclidean;
        if (!euclidean && this.mCellularDistanceFunction != FastNoiseLite.CellularDistanceFunction.EuclideanSq) {
            return;
        }
        float jitterModifier = this.mCellularJitterModifier;
        CellularSearchMemo last = CellularSearchMemo.LAST.get();
        if (!(last.valid && last.seed == seed && last.x == x && last.y == y && last.z == z
                && last.jitter == jitterModifier)) {
            coo$search(last, seed, x, y, z, jitterModifier);
        }
        float distance0 = last.distance0;
        float distance1 = last.distance1;
        FastNoiseLite.CellularReturnType returnType = this.mCellularReturnType;
        if (euclidean && returnType != FastNoiseLite.CellularReturnType.CellValue) {
            distance0 = FastSqrt(distance0);
            distance1 = FastSqrt(distance1);
        }
        float result;
        switch (returnType) {
            case CellValue -> result = last.closestHash * 4.656613E-10f;
            case Distance -> result = distance0 - 1.0f;
            case Distance2 -> result = distance1 - 1.0f;
            case Distance2Add -> result = (distance1 + distance0) * 0.5f - 1.0f;
            case Distance2Sub -> result = distance1 - distance0 - 1.0f;
            case Distance2Mul -> result = distance1 * distance0 * 0.5f - 1.0f;
            case Distance2Div -> result = distance0 / distance1 - 1.0f;
            default -> result = 0.0f;
        }
        cir.setReturnValue(result);
    }

    @Unique
    private static void coo$search(CellularSearchMemo out, int seed, double x, double y, double z, float jitterModifier) {
        int xr = FastRound(x);
        int yr = FastRound(y);
        int zr = FastRound(z);
        float distance0 = Float.MAX_VALUE;
        float distance1 = Float.MAX_VALUE;
        int closestHash = 0;
        float cellularJitter = 0.39614353f * jitterModifier;
        int xPrimed = (xr - 1) * COO$PRIME_X;
        int yPrimedBase = (yr - 1) * COO$PRIME_Y;
        int zPrimedBase = (zr - 1) * COO$PRIME_Z;
        for (int xi = xr - 1; xi <= xr + 1; xi++) {
            int yPrimed = yPrimedBase;
            for (int yi = yr - 1; yi <= yr + 1; yi++) {
                int zPrimed = zPrimedBase;
                for (int zi = zr - 1; zi <= zr + 1; zi++) {
                    int hash = Hash(seed, xPrimed, yPrimed, zPrimed);
                    int idx = hash & 1020;
                    float vecX = (float) (xi - x) + RandVecs3D[idx] * cellularJitter;
                    float vecY = (float) (yi - y) + RandVecs3D[idx | 1] * cellularJitter;
                    float vecZ = (float) (zi - z) + RandVecs3D[idx | 2] * cellularJitter;
                    float newDistance = vecX * vecX + vecY * vecY + vecZ * vecZ;
                    distance1 = FastMax(FastMin(distance1, newDistance), distance0);
                    if (newDistance < distance0) {
                        distance0 = newDistance;
                        closestHash = hash;
                    }
                    zPrimed += COO$PRIME_Z;
                }
                yPrimed += COO$PRIME_Y;
            }
            xPrimed += COO$PRIME_X;
        }
        out.valid = true;
        out.seed = seed;
        out.x = x;
        out.y = y;
        out.z = z;
        out.jitter = jitterModifier;
        out.closestHash = closestHash;
        out.distance0 = distance0;
        out.distance1 = distance1;
    }
}
