package com.misanthropy.collections_of_optimizations.core;

import java.util.function.Supplier;

/**
 * A per-thread value with a fast path in front of ThreadLocal. Some threads (Sodium's chunk builders, C2ME's workers)
 * carry so many thread locals from other mods that each ThreadLocal.get walks a long chain of collisions; on hot
 * paths that was a big part of the cost. Threads are matched to a slot by id and checked by identity; anything that
 * doesn't match falls back to the ThreadLocal. Each slot holds an immutable pair, so a thread only ever gets its own
 * value.
 */
public final class ThreadSlots<T> {
    private static final int SIZE = 256;

    private record Slot<T>(Thread thread, T value) {
    }

    @SuppressWarnings("unchecked")
    private final Slot<T>[] slots = (Slot<T>[]) new Slot[SIZE];
    private final ThreadLocal<T> fallback;

    public ThreadSlots(Supplier<? extends T> initial) {
        this.fallback = ThreadLocal.withInitial(initial);
    }

    public T get() {
        Thread thread = Thread.currentThread();
        int i = (int) (thread.threadId() & (SIZE - 1));
        Slot<T> slot = this.slots[i];
        if (slot != null && slot.thread() == thread) {
            return slot.value();
        }
        T value = this.fallback.get();
        this.slots[i] = new Slot<>(thread, value);
        return value;
    }
}
