package com.misanthropy.collections_of_optimizations.core;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.metadata.language.LanguageMetadataSection;
import net.minecraft.server.packs.resources.ResourceManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * Reads every mod's language files on a background thread as soon as a resource reload starts, instead of on the
 * main thread at the very end of it. The language manager then takes the prepared result if it asks for the same
 * languages from the same resources, and reads them itself otherwise.
 */
public final class LanguagePrefetch {
    private record Prepared(List<String> codes, boolean rightToLeft, ClientLanguage language) {
    }

    private record Job(ResourceManager manager, CompletableFuture<Prepared> result) {
    }

    private static volatile Job job;

    private LanguagePrefetch() {
    }

    public static void start(ResourceManager manager, Executor executor) {
        job = null;
        if (!CoOConfig.vanillaPrepareLanguage) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.getLanguageManager() == null) {
            return;
        }
        String selected = minecraft.getLanguageManager().getSelected();
        job = new Job(manager, CompletableFuture.supplyAsync(() -> prepare(manager, selected), executor));
    }

    public static ClientLanguage take(ResourceManager manager, List<String> codes, boolean rightToLeft) {
        Job current = job;
        job = null;
        if (current == null || current.manager != manager) {
            return null;
        }
        try {
            Prepared prepared = current.result.join();
            return prepared.rightToLeft == rightToLeft && prepared.codes.equals(codes) ? prepared.language : null;
        } catch (RuntimeException e) {
            return null;
        }
    }

    // same steps as LanguageManager.onResourceManagerReload
    private static Prepared prepare(ResourceManager manager, String selected) {
        Map<String, LanguageInfo> languages = new HashMap<>();
        manager.listPacks().forEach(pack -> {
            try {
                LanguageMetadataSection section = pack.getMetadataSection(LanguageMetadataSection.TYPE);
                if (section != null) {
                    section.languages().forEach(languages::putIfAbsent);
                }
            } catch (Exception ignored) {
            }
        });
        List<String> codes = new ArrayList<>(2);
        boolean rightToLeft = false;
        codes.add("en_us");
        if (!"en_us".equals(selected)) {
            LanguageInfo info = languages.get(selected);
            if (info != null) {
                codes.add(selected);
                rightToLeft = info.bidirectional();
            }
        }
        return new Prepared(codes, rightToLeft, ClientLanguage.loadFrom(manager, codes, rightToLeft));
    }
}
