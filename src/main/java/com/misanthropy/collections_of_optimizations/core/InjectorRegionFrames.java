package com.misanthropy.collections_of_optimizations.core;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.DensityFunction;

/**
 * Lithostitched works out the region of every biome cell before trying its injectors, but only injectors with a
 * region filter compare against it, and they do so before anything else. The lookup hands out a placeholder and
 * the real region is worked out the first time an injector with a filter asks (see MixinParameterMapRegionOnDemand),
 * at most once per cell. Frames are per thread and nest, so a lookup made while another is in progress keeps its
 * own region.
 */
public final class InjectorRegionFrames {
    public static final ResourceKey<?> PENDING =
            ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath("collections_of_optimizations", "pending_region"));

    private static final ThreadLocal<Stack> STACKS = ThreadLocal.withInitial(Stack::new);

    private InjectorRegionFrames() {
    }

    public static final class Frame {
        private Object manager;
        private DensityFunction.FunctionContext context;
        private Holder<?> biome;
        private ResourceKey<?> resolved;
        private boolean deferred;

        public void defer(Object manager, DensityFunction.FunctionContext context, Holder<?> biome) {
            this.manager = manager;
            this.context = context;
            this.biome = biome;
            this.resolved = null;
            this.deferred = true;
        }

        void clear() {
            manager = null;
            context = null;
            biome = null;
            resolved = null;
            deferred = false;
        }
    }

    private static final class Stack {
        Frame[] frames = new Frame[4];
        int depth;
    }

    public static void push() {
        Stack stack = STACKS.get();
        if (stack.depth > 256) {
            // A lookup that threw never popped its frame; nothing deeper than this is real nesting.
            for (int d = 0; d < stack.depth; d++) stack.frames[d].clear();
            stack.depth = 0;
        }
        if (stack.depth == stack.frames.length) {
            stack.frames = java.util.Arrays.copyOf(stack.frames, stack.depth * 2);
        }
        Frame frame = stack.frames[stack.depth];
        if (frame == null) {
            frame = stack.frames[stack.depth] = new Frame();
        }
        frame.clear();
        stack.depth++;
    }

    public static void pop() {
        Stack stack = STACKS.get();
        if (stack.depth > 0) {
            stack.frames[--stack.depth].clear();
        }
    }

    public static Frame top() {
        Stack stack = STACKS.get();
        return stack.depth > 0 ? stack.frames[stack.depth - 1] : null;
    }

    /** The real region for the placeholder, worked out once per frame. */
    public static ResourceKey<?> resolve(java.util.function.BiFunction<DensityFunction.FunctionContext, Holder<?>, ResourceKey<?>> lookup) {
        Frame frame = top();
        if (frame == null || !frame.deferred) {
            throw new IllegalStateException("Lithostitched region asked for outside its biome lookup");
        }
        if (frame.resolved == null) {
            frame.resolved = lookup.apply(frame.context, frame.biome);
        }
        return frame.resolved;
    }

    public static Object manager() {
        Frame frame = top();
        return frame != null ? frame.manager : null;
    }
}
