package com.misanthropy.collections_of_optimizations.mixin.biolith;

import com.misanthropy.collections_of_optimizations.core.BiolithFlatHolder;
import com.misanthropy.collections_of_optimizations.core.BiolithFlatSearch;
import java.lang.reflect.Method;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(targets = "net.minecraft.world.level.biome.Climate$RTree", remap = false)
public abstract class MixinBiolithFlatTree implements BiolithFlatHolder {
    @Unique
    private volatile BiolithFlatSearch coo$biolithFlat;

    @Override
    public BiolithFlatSearch coo$biolithFlat(Object metric) {
        BiolithFlatSearch flat = this.coo$biolithFlat;
        if (flat != null) return flat;
        synchronized (this) {
            flat = this.coo$biolithFlat;
            if (flat == null) {
                Object tree = this;
                try {
                    Method biolith = null;
                    for (Method m : tree.getClass().getMethods()) {
                        if (m.getName().equals("biolith$searchTreeGet") && m.getParameterCount() == 2) biolith = m;
                    }
                    final Method search = biolith;
                    flat = search == null ? BiolithFlatSearch.UNUSABLE : BiolithFlatSearch.build(tree, metric, (point, distance) -> {
                        try {
                            return search.invoke(tree, point, distance);
                        } catch (ReflectiveOperationException e) {
                            throw new IllegalStateException(e);
                        }
                    });
                } catch (Throwable t) {
                    flat = BiolithFlatSearch.UNUSABLE;
                }
                this.coo$biolithFlat = flat;
            }
        }
        return flat;
    }
}
