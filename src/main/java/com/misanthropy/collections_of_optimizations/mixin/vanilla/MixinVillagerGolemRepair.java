package com.misanthropy.collections_of_optimizations.mixin.vanilla;

import com.google.common.collect.ImmutableList;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.misanthropy.collections_of_optimizations.core.RepairIronGolemBehavior;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.behavior.VillagerGoalPackages;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Adds the golem repair task to the work package of armorers, toolsmiths and weaponsmiths.
 * The task itself checks the config, so it can be turned on or off without rebuilding brains.
 */
@Mixin(value = VillagerGoalPackages.class, remap = false)
public abstract class MixinVillagerGolemRepair {
    @ModifyReturnValue(method = "getWorkPackage", at = @At("RETURN"), require = 0)
    private static ImmutableList<Pair<Integer, ? extends BehaviorControl<? super Villager>>> coo$addGolemRepair(
            ImmutableList<Pair<Integer, ? extends BehaviorControl<? super Villager>>> original,
            VillagerProfession profession, float speedModifier) {
        if (profession != VillagerProfession.ARMORER && profession != VillagerProfession.TOOLSMITH
                && profession != VillagerProfession.WEAPONSMITH) {
            return original;
        }
        return ImmutableList.<Pair<Integer, ? extends BehaviorControl<? super Villager>>>builder()
                .addAll(original)
                .add(Pair.of(6, new RepairIronGolemBehavior()))
                .build();
    }
}
