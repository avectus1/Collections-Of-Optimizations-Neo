package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;

public final class AlexsMobsGoalTweaks {
    private AlexsMobsGoalTweaks() {
    }

    // only the spider's fly goal is built with an interval of 1 there
    public static int spiderFlyInterval(int randomInterval) {
        if (randomInterval != 1) {
            return randomInterval;
        }
        int configured = CoOConfig.alexsmobsSpiderFlyScanInterval;
        return configured > 0 ? configured : randomInterval;
    }
}
