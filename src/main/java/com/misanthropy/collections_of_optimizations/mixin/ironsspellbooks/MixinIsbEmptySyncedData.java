package com.misanthropy.collections_of_optimizations.mixin.ironsspellbooks;

import com.misanthropy.collections_of_optimizations.CoOConfig;
import io.redspace.ironsspellbooks.capabilities.magic.SyncedSpellData;
import io.redspace.ironsspellbooks.player.ClientMagicData;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Iron's render layers ask for the spell data of every mob in view each frame, and for a mob that can't cast
 * it built a brand new empty spell data (with its own collections) each time. Hand out one empty instance,
 * built the same way, instead.
 */
@Mixin(value = ClientMagicData.class, remap = false)
public abstract class MixinIsbEmptySyncedData {
    @Unique
    private static SyncedSpellData coo$empty;

    @Redirect(method = "getSyncedSpellData", require = 0, at = @At(value = "NEW",
            target = "(Lnet/minecraft/world/entity/LivingEntity;)Lio/redspace/ironsspellbooks/capabilities/magic/SyncedSpellData;"))
    private static SyncedSpellData coo$shareEmptyData(LivingEntity entity) {
        if (!CoOConfig.ironsspellbooksShareEmptySyncedData || entity != null) {
            return new SyncedSpellData(entity);
        }
        SyncedSpellData empty = coo$empty;
        if (empty == null) {
            coo$empty = empty = new SyncedSpellData((LivingEntity) null);
        }
        return empty;
    }
}
