package com.misanthropy.collections_of_optimizations.mixin.eeeabsmobs;

import org.spongepowered.asm.mixin.Mixin;

/**
 * Dedicated servers only (see CoOMixinPlugin): EEEAB's Mobs registers its particle factories, item renderers and
 * screens from lambdas in its common platform class, so a dedicated server crashed on startup with "Attempted to
 * load class net/minecraft/client/particle/ParticleProvider for invalid dist DEDICATED_SERVER". This empty mixin
 * lets the plugin blank those client-only methods on servers.
 */
@Mixin(targets = "com.eeeab.eeeabsmobs.platform.NeoForgeEEEABPlatform", remap = false)
public abstract class MixinEeeabsPlatformServerStrip {
}
