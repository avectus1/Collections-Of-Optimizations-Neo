package com.misanthropy.collections_of_optimizations.core;

import net.neoforged.neoforgespi.language.IModInfo;
import net.neoforged.fml.loading.moddiscovery.ModFileInfo;
import net.neoforged.fml.loading.LoadingModList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CoOMixinPlugin implements IMixinConfigPlugin {

    private static final Logger LOGGER = LogManager.getLogger("collections_of_optimizations");
    private static final Set<String> WARNED_GROUPS = new HashSet<>();

    private static final String MIXIN_PACKAGE = "com.misanthropy.collections_of_optimizations.mixin.";
    private static final String ELYSIUM_SOUND_CACHE_MIXIN = MIXIN_PACKAGE + "elysiumapi.MixinBlockSoundTransformerCache";
    private static final String ELYSIUM_BLOCK_MIXIN = "net.jadenxgamer.elysium_api.impl.mixin.block.BlockMixin";
    private static final String ELYSIUM_HANDLER_DESC = "(Lnet/minecraft/world/level/block/state/BlockState;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable;)V";
    private static final String ELYSIUM_DISPATCH_OWNER = "com/misanthropy/collections_of_optimizations/core/ElysiumSoundTransformers";
    private static final String MIXIN_MERGED_DESC = "Lorg/spongepowered/asm/mixin/transformer/meta/MixinMerged;";

    /** Mod id a patch group (or config section of the same name) belongs to, or null when it is not tied to one mod. */
    public static String modIdForGroup(String group) {
        return GROUP_TO_MODID.get(group);
    }

    private static final Map<String, String> GROUP_TO_MODID = Map.ofEntries(
            Map.entry("adastra", "ad_astra"),
            Map.entry("alexscaves", "alexscaves"),
            Map.entry("alexsmobs", "alexsmobs"),
            Map.entry("alltheleaks", "alltheleaks"),
            Map.entry("ambientsounds", "ambientsounds"),
            Map.entry("architectury", "architectury"),
            Map.entry("armageddon", "armageddon_mod"),
            Map.entry("arsadditions", "ars_additions"),
            Map.entry("arselemental", "ars_elemental"),
            Map.entry("arsnouveau", "ars_nouveau"),
            Map.entry("artifacts", "artifacts"),
            Map.entry("asyncparticles", "asyncparticles"),
            Map.entry("balm", "balm"),
            Map.entry("bettercombat", "bettercombat"),
            Map.entry("snowrealmagic", "snowrealmagic"),
            Map.entry("biolith", "biolith"),
            Map.entry("simplyswords", "simplyswords"),
            Map.entry("yungsapi", "yungsapi"),
            Map.entry("soulsweapons", "soulsweapons"),
            Map.entry("fdlib", "fdlib"),
            Map.entry("hedgesbestiary", "hedges_bestiary"),
            Map.entry("luminousbeasts", "luminous_beasts"),
            Map.entry("biomeswevegone", "biomeswevegone"),
            Map.entry("bmd", "bosses_of_mass_destruction"),
            Map.entry("borninchaos", "born_in_chaos_v1"),
            Map.entry("cablefacades", "cable_facades"),
            Map.entry("caelus", "caelus"),
            Map.entry("cataclysm", "cataclysm"),
            Map.entry("chimes", "chimes"),
            Map.entry("citadel", "citadel"),
            Map.entry("citadelup", "citadel"),
            Map.entry("witherreincarnated", "witherreincarnated"),
            Map.entry("fdbosses", "fdbosses"),
            Map.entry("copycats", "copycats"),
            Map.entry("corpse", "corpse"),
            Map.entry("create", "create"),
            Map.entry("createaddition", "createaddition"),
            Map.entry("cucumber", "cucumber"),
            Map.entry("curios", "curios"),
            Map.entry("celestisynth", "celestisynth"),
            Map.entry("deeperdarker", "deeperdarker"),
            Map.entry("dungeoncrawl", "dungeoncrawl"),
            Map.entry("dungeonsdelight", "dungeonsdelight"),
            Map.entry("duplicationless", "duplicationless"),
            Map.entry("easyvillagers", "easy_villagers"),
            Map.entry("eeeabsmobs", "eeeabsmobs"),
            Map.entry("elysiumapi", "elysium_api"),
            Map.entry("emf", "entity_model_features"),
            Map.entry("emi", "emi"),
            Map.entry("etf", "entity_texture_features"),
            Map.entry("fancymenu", "fancymenu"),
            Map.entry("farmersdelight", "farmersdelight"),
            Map.entry("cognition", "cognition"),
            Map.entry("snuffles", "snuffles"),
            Map.entry("fluidium", "fluidium"),
            Map.entry("ftbchunks", "ftbchunks"),
            Map.entry("ironsspellbooks", "irons_spellbooks"),
            Map.entry("legendarymonsters", "legendary_monsters"),
            Map.entry("lionfishapi", "lionfishapi"),
            Map.entry("lithostitched", "lithostitched"),
            Map.entry("lootr", "lootr"),
            Map.entry("servercore", "servercore"),
            Map.entry("netherexp", "netherexp"),
            Map.entry("notenoughanimations", "notenoughanimations"),
            Map.entry("patchouli", "patchouli"),
            Map.entry("placebo", "placebo"),
            Map.entry("regionsunexplored", "regions_unexplored"),
            Map.entry("sophisticatedbackpacks", "sophisticatedbackpacks"),
            Map.entry("terrablender", "terrablender"),
            Map.entry("xaerolib", "xaerolib"),
            Map.entry("xaerominimap", "xaerominimap"),
            Map.entry("xaeroworldmap", "xaeroworldmap"),
            Map.entry("amendments", "amendments"),
            Map.entry("dummmmmmy", "dummmmmmy"),
            Map.entry("immediatelyfast", "immediatelyfast"),
            Map.entry("moonlight", "moonlight"),
            Map.entry("shouldersurfing", "shouldersurfing"),
            Map.entry("sliceanddice", "sliceanddice"),
            Map.entry("structurify", "structurify"),
            Map.entry("supplementaries", "supplementaries"),
            Map.entry("chunksending", "chunksending"),
            Map.entry("illusioner", "illusioner"),
            Map.entry("iceberg", "iceberg"),
            Map.entry("lodestone", "lodestone"),
            Map.entry("kubejs", "kubejs"),
            Map.entry("doespotatotick", "doespotatotick"),
            Map.entry("structureessentials", "structureessentials"),
            Map.entry("gnetum", "gnetum"),
            Map.entry("flywheel", "flywheel"),
            Map.entry("byepregen", "byepregen"),
            Map.entry("swinginglanterns", "swinginglanterns"),
            Map.entry("dynamiccrosshair", "dynamiccrosshair"),
            Map.entry("ironslib", "irons_lib"),
            Map.entry("guardvillagers", "guardvillagers"),
            Map.entry("subtleeffects", "subtle_effects"),
            Map.entry("iris", "iris"),
            Map.entry("continuity", "continuity"),
            Map.entry("moreculling", "moreculling"),
            Map.entry("fzzyconfig", "fzzy_config"),
            Map.entry("eternalstarlight", "eternal_starlight"),
            Map.entry("undergarden", "undergarden"),
            Map.entry("spelunkery", "spelunkery"),
            Map.entry("perception", "perception"),
            Map.entry("geckolib", "geckolib"),
            Map.entry("mowziesmobs", "mowziesmobs"),
            Map.entry("emiloot", "emi_loot"),
            Map.entry("toomanyrecipeviewers", "toomanyrecipeviewers"),
            Map.entry("cerbonsapi", "cerbons_api"),
            Map.entry("konkrete", "konkrete"),
            Map.entry("soundphysics", "sound_physics_remastered"),
            Map.entry("malum", "malum"),
            Map.entry("eidolon", "eidolon_repraised"),
            Map.entry("aquamirae", "aquamirae"),
            Map.entry("enderscape", "enderscape"),
            Map.entry("antarchy", "antarchy"),
            Map.entry("species", "species"),
            Map.entry("blur", "blur"),
            Map.entry("obscuretooltips", "obscure_tooltips"),
            Map.entry("morequesttypes", "more_quest_types"),
            Map.entry("dungeonnowloading", "dungeonnowloading"),
            Map.entry("redomesticate", "redomesticate"),
            Map.entry("majruszsdifficulty", "majruszsdifficulty"),
            Map.entry("zeta", "zeta")
    );

    private static final Map<String, Integer> GROUP_MIN_MAJOR = Map.of();

    private static final Map<String, String> GROUP_EXACT_VERSION = Map.of();

    private static final Map<String, String[]> MIXIN_EXACT_VERSION = Map.of();

    private static final Map<String, String[]> GROUP_CONFLICTS = Map.of(
            "geckolib", new String[]{"gbf"},

            "iafdragonfix", new String[]{"iafdragonfix"}
    );

    private static final Map<String, String[]> MIXIN_CONFLICTS = Map.ofEntries(
            Map.entry("emiloot.MixinEmiLootLootJsReparse", new String[]{"emi_loot_fix"}),
            // Sodium and Embeddium already replace ModelPart posing with their own allocation-free code.
            Map.entry("vanilla.MixinModelPartRotationReuse", new String[]{"sodium", "embeddium"}),
            Map.entry("vanilla.MixinBeardifierReach", new String[]{"generator_accelerator", "c2me_opts_worldgen_vanilla", "c2me_opts_accel_opencl", "generatoraccelerator2"}),
            // C2ME's OpenCL acceleration module compiles the noise router and biome lookup for the GPU and runs the
            // noise and biome stages itself; these patches reshape the same density graph / climate tree and stopped
            // worlds from loading next to it, and gain nothing there anyway.
            Map.entry("vanilla.MixinNoiseChunkDensityReuse", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("vanilla.MixinHolderHolderReuse", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("vanilla.MixinNoiseChunkSurfaceShare", new String[]{"c2me_opts_accel_opencl", "generatoraccelerator2"}),
            Map.entry("vanilla.MixinNoiseColumnCellReuse", new String[]{"c2me_opts_accel_opencl", "generatoraccelerator2"}),
            Map.entry("vanilla.MixinNoiseBasedChunkGeneratorColumnHeights", new String[]{"c2me_opts_accel_opencl", "generatoraccelerator2"}),
            Map.entry("vanilla.MixinNoiseBasedChunkGeneratorBeardifier", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("vanilla.MixinClimateRTreeFlatSearch", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("vanilla.MixinClimateRTreeNodeIndex", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("vanilla.MixinClimateRTreeSort", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("vanilla.MixinClimateRTreeWeakLast", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("vanilla.MixinMultiNoiseBiomeLookupCache", new String[]{"c2me_opts_accel_opencl", "generatoraccelerator2", "biolith"}),
            Map.entry("biolith.MixinBiolithBiomeLookupCache", new String[]{"c2me_opts_accel_opencl", "generatoraccelerator2"}),
            Map.entry("biolith.MixinBiolithFlatSearch", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("biolith.MixinBiolithFlatTree", new String[]{"c2me_opts_accel_opencl"}),
            Map.entry("immersiveweathering.MixinAreaCheck", new String[]{"iwt"}),
            Map.entry("immersiveweathering.MixinBlockGrowthHandler", new String[]{"iwt"}),
            // Valkyrien Skies and Sable (Create Aeronautics) overwrite BlockGetter#clip to hit ships / sub-levels;
            // this patch overrides clip in Level, which would hide their version.
            Map.entry("vanilla.MixinLevelDryRaycast", new String[]{"valkyrienskies", "sable"}),
            Map.entry("terrablender.MixinNamespacedSourceLazy", new String[]{"c2me"}),
            Map.entry("elysiumapi.MixinMultiNoiseBiomeSourceReplacers", new String[]{"terrablender"}),


            Map.entry("vanilla.MixinStringRenderOutputFontSet", new String[]{"immediatelyfast"}),
            Map.entry("vanilla.MixinRenderTargetLeakFree", new String[]{"gpumemleakfix"}),
            Map.entry("vanilla.MixinEntityFireScanGate", new String[]{"lithium", "unium"}),
            Map.entry("vanilla.MixinGameEventDispatcherLookup", new String[]{"lithium"}),
            Map.entry("vanilla.MixinStructureCheck", new String[]{"modernfix"}),
            Map.entry("vanilla.MixinServerLevelStructureState", new String[]{"modernfix"}),

            Map.entry("vanilla.MixinItemEntityRenderer", new String[]{"flerovium"}),
            // Unium redirects the same Set#contains in Holder.Reference#is with its own faster tag check
            Map.entry("vanilla.MixinHolderReferenceTagNumbers", new String[]{"unium", "generatoraccelerator2"}),
            // Born in Chaos Optimizer caches the same GeckoLib model locations
            Map.entry("borninchaos.MixinBicGeoModelLocations", new String[]{"borninchaosoptimizer"}),
            // Lomka 1.0 overwrites these methods; an injector into an overwritten method fails to apply
            Map.entry("vanilla.MixinFilePackResourcesPathConcat", new String[]{"lomka"}),
            Map.entry("vanilla.MixinSurfaceSequenceBiomeDispatch", new String[]{"unium"}),
            Map.entry("vanilla.MixinVecDeltaCodec", new String[]{"lomka"}),
            Map.entry("vanilla.MixinCursor3DCounting", new String[]{"lomka"}),
            Map.entry("vanilla.MixinGoalSelectorDisabledFlags", new String[]{"lomka"}),
            Map.entry("vanilla.MixinCameraFluidFog", new String[]{"lomka"}),

            Map.entry("geckolib.MixinAnimationProcessorPoseHold", new String[]{"geckolib_animation_optimizer"}),

            Map.entry("vanilla.MixinChunkMapEntityTracker", new String[]{"vmp", "hariplayer"}),

            Map.entry("vanilla.MixinClientLevelBiomeBlend", new String[]{"betterbiomeblend", "betterbiomereblend"}),

            Map.entry("vanilla.MixinPoseStackAxisRotation", new String[]{"lomka"}),
            Map.entry("vanilla.MixinBlockPosBetweenClosed", new String[]{"lomka"}),
            Map.entry("vanilla.MixinPalettedContainerUniform", new String[]{"lomka", "unium"}),
            Map.entry("elysiumapi.MixinClimateSampler", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinChunkSerializerStateTags", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinGeodeFeatureNoise", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinGeodeFeaturePoints", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinMultifaceBlockFaces", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinOreFeatureTargets", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinPalettedContainerDataCopy", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinRingEarlyAnswer", new String[]{"generatoraccelerator2"}),
            Map.entry("vanilla.MixinTreeFeatureTrimLeaves", new String[]{"generatoraccelerator2"})
    );

    private static final Map<String, Set<String>> INCOMPATIBLE_MODS = Map.of();

    private static final String[] TAKES_EVERYTHING = {"tickweave"};

    private static final Map<String, String[]> MIXIN_REQUIRES = Map.ofEntries(
            Map.entry("emiloot.MixinEmiLootLootJsReparse", new String[]{"lootjs"}),
            Map.entry("swinginglanterns.MixinSodiumMeshingLanternLod", new String[]{"sodium"}),
            Map.entry("swinginglanterns.MixinLanternRenderHelperLod", new String[]{"sodium"}),
            Map.entry("swinginglanterns.MixinLanternChainHelperLod", new String[]{"sodium"}),
            Map.entry("swinginglanterns.MixinSwingingLanternRendererLod", new String[]{"sodium"}),
            Map.entry("swinginglanterns.MixinLevelRendererLanternCamera", new String[]{"sodium"}),
            Map.entry("geckolib.MixinGeckoRendererFastCube", new String[]{"sodium"}),
            Map.entry("snowrealmagic.MixinBetterCombatSwingThroughSnow", new String[]{"bettercombat"}),
            Map.entry("obscuretooltips.MixinLodestoneTooltipIconParticles", new String[]{"lodestone"}),
            Map.entry("elysiumapi.MixinElysiumTerrablenderHelper", new String[]{"terrablender"}),
            Map.entry("species.MixinSpeciesGbfBoneRotation", new String[]{"species", "gbf"}),

            Map.entry("goetyrevelation.MixinATAHelper", new String[]{"curios"}),

            Map.entry("goety.MixinCuriosFinder", new String[]{"curios"}),

            Map.entry("goety.MixinCuriosFinderFilter", new String[]{"curios"}),

            Map.entry("morerelics.MixinMoreRelicsUtil", new String[]{"curios", "relics"}),


            Map.entry("w2w2.MixinXaeronCompatibility", new String[]{"xaerominimap"}),

            Map.entry("summonity.MixinSoloistsSealItem", new String[]{"curios"}),

            Map.entry("summonity.MixinPolychromicNecklaceItem", new String[]{"curios"}),

            Map.entry("summonity.MixinConductiveBatteryItem", new String[]{"curios"}),

            Map.entry("enigmaticlegacy.MixinSuperpositionCurioLookup", new String[]{"curios"}),

            Map.entry("lethality.MixinLethalityCharmScan", new String[]{"curios"}),

            Map.entry("castercuriosbonus.MixinCcbCurioLookup", new String[]{"curios"}),

            Map.entry("legendaryspellbooks.MixinLsTornadoTracker", new String[]{"legendary_monsters"}),

            Map.entry("legendaryspellbooks.MixinLsTornadoScan", new String[]{"legendary_monsters"}),

            Map.entry("meetyourfight.MixinMyfCurioLookup", new String[]{"curios"}),

            Map.entry("meetyourfight.MixinMyfSpectresEye", new String[]{"curios"}),

            Map.entry("copycats.MixinBlockRendererColorContext", new String[]{"sodium"}),

            Map.entry("citadel.MixinAdvancedModelBoxFastRender", new String[]{"sodium"}),

            Map.entry("vanilla.MixinRenderLayerCutoutReplay", new String[]{"sodium"}),

            Map.entry("vanilla.MixinVillagerLayerModelReplay", new String[]{"sodium"}),

            Map.entry("citadel.MixinBasicModelPartFastRender", new String[]{"sodium"}),

            Map.entry("citadelup.MixinUpAdvancedModelBoxFastRender", new String[]{"sodium"}),

            Map.entry("citadelup.MixinUpBasicModelPartFastRender", new String[]{"sodium"}),

            Map.entry("lionfishapi.MixinLionfishModelBoxRender", new String[]{"sodium"}),

            Map.entry("ironsspellbooks.MixinIsbCurioEquipCheck", new String[]{"curios"}),

            Map.entry("l2hostility.MixinCurioCompatHasItem", new String[]{"curios"})
    );

    private static final Map<String, String[]> MIXIN_ANY_OF = Map.of(
            "elysiumapi.MixinClimateSampler", new String[]{"elysium_api", "alexscaves"},
            "vanilla.MixinParticleEngineTextBatch", new String[]{"dummmmmmy", "blessfulled"}
    );

    /** CoO mixins that stand in for another mod's mixin and would clash with it if that one isn't removed. */
    private static final Set<String> NEEDS_MIXIN_CANCELLER = Set.of(
            "ironsspellbooks.MixinIsbAquiferNuke",
            "aquamirae.MixinAquamiraeShellbackParts",
            "cerbonsapi.MixinEntityMultipartHooks",
            "antarchy.Profilers",
            "species.MixinSpeciesGbfBoneRotation"
    );
    /** CoO mixins that target another mod's mixin handler through MixinSquared's @MixinSquared:Handler selector. */
    private static final Set<String> NEEDS_MIXIN_SQUARED = Set.of(
            "cataclysm.MixinCataclysmArmPoseEvent",
            "citadel.MixinCitadelFluidRenderEvent",
            "alexscaves.MixinACSkipDisabledCaveBiomes",
            "alexscaves.MixinAlexsCavesCollideEntities",
            "alexscaves.MixinACCameraShakeScan",
            "subtleeffects.MixinSeCoveredLava",
            "supplementaries.MixinBlockEntityInfoCapSync",
            "fancymenu.MixinPoseStackTrackingGate",
            "bettercombat.MixinOffhandOnlyTwoHandedCheck",
            "celestisynth.MixinCsLeanInvisibility",
            "iceberg.MixinIcebergArmorClassLookup",
            "moonlight.MixinMapItemSavedData"
    );
    private static Boolean squaredPresent;

    private static synchronized boolean mixinSquaredPresent() {
        if (squaredPresent == null) {
            boolean found;
            try {
                found = org.spongepowered.asm.service.MixinService.getService().getBytecodeProvider()
                        .getClassNode("com.bawnorton.mixinsquared.api.MixinCanceller") != null;
            } catch (Throwable throwable) {
                found = false;
            }
            squaredPresent = found;
            if (!found) {
                LOGGER.info("MixinSquared not found; Collections of Optimizations won't replace other mods' mixins");
            }
        }
        return squaredPresent;
    }

    private static final Map<String, Boolean> LOADED_CACHE = new HashMap<>();
    private static final Map<String, Integer> MAJOR_CACHE = new HashMap<>();
    private static final Map<String, String> VERSION_CACHE = new HashMap<>();

    /** True when a mod that forces every CoO patch off is installed. */
    public static boolean allPatchesDisabled() {
        for (String modId : TAKES_EVERYTHING) {
            if (isModPresent(modId)) {
                return true;
            }
        }
        return false;
    }

    /** Whether {@link #shouldApplyMixin} would let this CoO mixin through, for cancellers that swap a mod's mixin for ours. */
    public static boolean wouldApply(String mixinClassName) {
        try {
            return new CoOMixinPlugin().shouldApplyMixin("", mixinClassName);
        } catch (Throwable throwable) {
            return false;
        }
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (!mixinClassName.startsWith(MIXIN_PACKAGE)) {
            return true;
        }
        if (mixinClassName.endsWith("ServerStrip") && !net.neoforged.fml.loading.FMLLoader.getDist().isDedicatedServer()) {
            return false;
        }
        String remainder = mixinClassName.substring(MIXIN_PACKAGE.length());
        String skip = System.getenv("COO_SKIP_MIXINS");
        if (skip != null) {
            for (String prefix : skip.split(",")) {
                if (!prefix.isEmpty() && remainder.startsWith(prefix)) {
                    return false;
                }
            }
        }
        int separator = remainder.indexOf('.');
        if (separator < 0) {
            return true;
        }
        String group = remainder.substring(0, separator);
        for (String modId : TAKES_EVERYTHING) {
            if (isModPresent(modId)) {
                if (WARNED_GROUPS.add("incompatible:" + modId)) {
                    LOGGER.warn("Disabling every Collections of Optimizations patch: '{}' runs entity ticks on worker threads and its own mixins are mandatory, so none of these patches can be applied safely next to it", modId);
                }
                return false;
            }
        }
        for (Map.Entry<String, Set<String>> incompatible : INCOMPATIBLE_MODS.entrySet()) {
            if (incompatible.getValue().contains(remainder) && isModPresent(incompatible.getKey())) {
                if (WARNED_GROUPS.add("incompatible:" + incompatible.getKey())) {
                    LOGGER.warn("Disabling the Collections of Optimizations patches that overlap '{}', it patches the same code", incompatible.getKey());
                }
                return false;
            }
        }
        String[] anyOf = MIXIN_ANY_OF.get(remainder);
        if (anyOf != null) {
            boolean found = false;
            for (String candidate : anyOf) {
                if (isModPresent(candidate)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        } else {
            String modId = GROUP_TO_MODID.get(group);
            if (modId != null && !isModPresent(modId)) {
                return false;
            }
            // Official Citadel and its Unofficial Port use com.github.alexthe666.citadel, Citadel UP uses
            // com.citadel; all three share the "citadel" mod id, so pick the patches by package.
            if ("citadel".equals(group) && !remainder.equals("citadel.MixinCitadelTickRateNoResend")
                    && !modHasClass("citadel", "com/github/alexthe666/citadel/Citadel.class")) {
                return false;
            }
            if ("citadelup".equals(group) && !modHasClass("citadel", "com/citadel/Citadel.class")) {
                return false;
            }
            // AsyncParticles 21.1.5 alphas moved ThreadUtil and dropped TrackedWriteMap, and keep block entity reads
            // safe on their own; this patch is only for the older versions that have both.
            if ("asyncparticles".equals(group)
                    && !(modHasClass("asyncparticles", "neoforge/fun/qu_an/minecraft/asyncparticles/client/util/ThreadUtil.class")
                    && modHasClass("asyncparticles", "neoforge/fun/qu_an/minecraft/asyncparticles/client/util/TrackedWriteMap.class"))) {
                if (WARNED_GROUPS.add("asyncparticles-api")) {
                    LOGGER.info("Skipping AsyncParticles patches: this AsyncParticles version no longer has the classes they use");
                }
                return false;
            }
            // Patches that hook into another mod's own mixin need that mixin to be registered; some unofficial ports
            // ship the class but leave it out of their mixin config (Citadel's 1.21.1 port keeps only 3 of 16).
            // Official Enderscape (net.bunten) and the 1.21.1 backport (net.penumbra) need different patches.
            if (remainder.startsWith("enderscape.")) {
                boolean backport = remainder.contains("Backport");
                String probe = backport ? "net/penumbra/enderscape/registry/sound/EnderscapeSoundTypeOverrides.class"
                        : remainder.contains("SoundType") ? "net/bunten/enderscape/registry/EnderscapeSoundTypeOverrides.class"
                        : "net/bunten/enderscape/registry/EnderscapeStructureMusic.class";
                if (!modHasClass("enderscape", probe)) {
                    return false;
                }
            }
            String[] method = NEEDS_METHOD.get(remainder);
            if (method != null && !modClassHasMethod(method[0], method[1], method[2], method[3])) {
                return false;
            }
            String[] needs = NEEDS_MOD_MIXIN.get(remainder);
            if (needs != null && !modRegistersMixin(needs[0], needs[1])) {
                if (WARNED_GROUPS.add("modmixin:" + remainder)) {
                    LOGGER.info("Skipping {}: {} does not register its {} mixin", remainder, needs[0], needs[1]);
                }
                return false;
            }
            Integer minMajor = GROUP_MIN_MAJOR.get(group);
            if (modId != null && minMajor != null && majorVersion(modId) < minMajor) {
                if (WARNED_GROUPS.add(group)) {
                    LOGGER.warn("Disabling '{}' optimizations: installed '{}' version is unsupported{}",
                            group, modId,
                            "iceandfire".equals(modId)
                                    ? " (Ice and Fire: Community Edition is not supported - use the original Ice and Fire mod to enable these optimizations)"
                                    : "");
                }
                return false;
            }
            String exact = GROUP_EXACT_VERSION.get(group);
            if (modId != null && exact != null && !exact.equals(modVersion(modId))) {
                if (WARNED_GROUPS.add(group)) {
                    LOGGER.warn("Disabling '{}' optimizations: they were verified against '{}' {} but {} is installed",
                            group, modId, exact, modVersion(modId));
                }
                return false;
            }
        }
        String[] conflicts = GROUP_CONFLICTS.get(group);
        if (conflicts != null) {
            for (String conflict : conflicts) {
                if (isModPresent(conflict)) {
                    return false;
                }
            }
        }
        String[] mixinConflicts = MIXIN_CONFLICTS.get(remainder);
        if (mixinConflicts != null) {
            for (String conflict : mixinConflicts) {
                if (isModPresent(conflict)) {
                    return false;
                }
            }
        }
        String[] pinned = MIXIN_EXACT_VERSION.get(remainder);
        if (pinned != null && !pinned[1].equals(modVersion(pinned[0]))) {
            return false;
        }
        if ((NEEDS_MIXIN_CANCELLER.contains(remainder) || NEEDS_MIXIN_SQUARED.contains(remainder)) && !mixinSquaredPresent()) {
            return false;
        }
        String[] required = MIXIN_REQUIRES.get(remainder);
        if (required != null) {
            for (String dependency : required) {
                if (!isModPresent(dependency)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        if (mixinClassName.endsWith("ServerStrip")) {
            ClientRefStripper.strip(targetClass, "com/eeeab/eeeabsmobs/client/");
        }
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        if (ELYSIUM_SOUND_CACHE_MIXIN.equals(mixinClassName)) {
            rewireElysiumSoundHandler(targetClass);
        }
        if (mixinClassName.endsWith("HugeMethods") && !"false".equals(System.getProperty("coo.splitHugeMethods"))) {
            HugeMethodSplitter.split(targetClass);
        }
    }

    private static void rewireElysiumSoundHandler(ClassNode target) {
        String handler = null;
        for (MethodNode method : target.methods) {
            if ((method.access & Opcodes.ACC_STATIC) == 0 && ELYSIUM_HANDLER_DESC.equals(method.desc)
                    && mergedFrom(method, ELYSIUM_BLOCK_MIXIN)) {
                handler = method.name;
                method.access = (method.access & ~(Opcodes.ACC_PRIVATE | Opcodes.ACC_PROTECTED)) | Opcodes.ACC_PUBLIC;
                break;
            }
        }
        if (handler == null) {
            LOGGER.info("Collections of Optimizations: Elysium sound handler not found in {}, cache stays off", target.name);
            return;
        }
        List<MethodInsnNode> calls = new ArrayList<>();
        for (MethodNode method : target.methods) {
            for (AbstractInsnNode insn : method.instructions) {
                if (insn instanceof MethodInsnNode call && call.owner.equals(target.name) && call.name.equals(handler)
                        && call.desc.equals(ELYSIUM_HANDLER_DESC)
                        && (call.getOpcode() == Opcodes.INVOKEVIRTUAL || call.getOpcode() == Opcodes.INVOKESPECIAL)) {
                    calls.add(call);
                }
            }
        }
        for (MethodNode method : target.methods) {
            for (MethodInsnNode call : calls) {
                if (method.instructions.contains(call)) {
                    method.instructions.set(call, new MethodInsnNode(Opcodes.INVOKESTATIC, ELYSIUM_DISPATCH_OWNER, "dispatch",
                            "(L" + target.name + ";" + ELYSIUM_HANDLER_DESC.substring(1), false));
                }
            }
        }
        LOGGER.info("Collections of Optimizations: routed {} Elysium sound handler call(s) through the cache", calls.size());
    }

    private static boolean mergedFrom(MethodNode method, String mixin) {
        return mergedFrom(method.visibleAnnotations, mixin) || mergedFrom(method.invisibleAnnotations, mixin);
    }

    private static boolean mergedFrom(List<AnnotationNode> annotations, String mixin) {
        if (annotations == null) {
            return false;
        }
        for (AnnotationNode annotation : annotations) {
            if (MIXIN_MERGED_DESC.equals(annotation.desc) && annotation.values != null) {
                for (int i = 0; i + 1 < annotation.values.size(); i += 2) {
                    if ("mixin".equals(annotation.values.get(i)) && mixin.equals(annotation.values.get(i + 1))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // CoO mixin -> {mod id, class file, method name, "static"/"instance"/"any"} it targets, for mods whose ports
    // renamed the method or changed whether it is static
    private static final Map<String, String[]> NEEDS_METHOD = Map.of(
            "alexsmobs.MixinAlexsMobsServerEvents", new String[]{"alexsmobs", "com/github/alexthe666/alexsmobs/event/ServerEvents.class", "onEntityFinalizeSpawn", "static"},
            "alexsmobs.MixinAlexsMobsServerEventsInstance", new String[]{"alexsmobs", "com/github/alexthe666/alexsmobs/event/ServerEvents.class", "onEntityFinalizeSpawn", "instance"},
            "alexsmobs.MixinAlexsMobsServerEventsJoin", new String[]{"alexsmobs", "com/github/alexthe666/alexsmobs/event/ServerEvents.class", "onEntityJoinLevel", "static"},
            // only the ContinuityNeoForge port has this class; the official Continuity build for NeoForge is laid out differently
            "continuity.MixinContinuityEmissiveSkip", new String[]{"continuity", "me/pepperbell/continuity/client/model/bakedmodel/ForwardingBakedModel.class", "getWrappedModel", "instance"}
    );

    private static final Map<String, Boolean> METHOD_CACHE = new HashMap<>();

    /** Whether a class in the mod's jar declares a method with this name (and static-ness, unless "any"). */
    private static synchronized boolean modClassHasMethod(String modId, String classFile, String methodName, String kind) {
        return METHOD_CACHE.computeIfAbsent(modId + "|" + classFile + "|" + methodName + "|" + kind, key -> {
            try {
                ModFileInfo modFile = LoadingModList.get().getModFileById(modId);
                if (modFile == null) {
                    return false;
                }
                java.nio.file.Path path = modFile.getFile().findResource(classFile);
                if (!java.nio.file.Files.exists(path)) {
                    return false;
                }
                org.objectweb.asm.ClassReader reader = new org.objectweb.asm.ClassReader(java.nio.file.Files.readAllBytes(path));
                boolean[] found = {false};
                reader.accept(new org.objectweb.asm.ClassVisitor(org.objectweb.asm.Opcodes.ASM9) {
                    @Override
                    public org.objectweb.asm.MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                        boolean isStatic = (access & org.objectweb.asm.Opcodes.ACC_STATIC) != 0;
                        if (name.equals(methodName) && ("any".equals(kind) || isStatic == "static".equals(kind))) {
                            found[0] = true;
                        }
                        return null;
                    }
                }, org.objectweb.asm.ClassReader.SKIP_CODE);
                return found[0];
            } catch (Throwable throwable) {
                return false;
            }
        });
    }

    // CoO mixin -> {mod id, simple name of that mod's mixin it depends on}
    private static final Map<String, String[]> NEEDS_MOD_MIXIN = Map.of(
            "citadel.MixinCitadelTickRateNoResend", new String[]{"citadel", "MinecraftServerMixin"},
            "citadel.MixinCitadelFluidRenderEvent", new String[]{"citadel", "ItemBlockRenderTypesMixin"},
            "alexscaves.MixinACSkipDisabledCaveBiomes", new String[]{"alexscaves", "MultiNoiseBiomeSourceMixin"},
            "alexscaves.MixinAlexsCavesCollideEntities", new String[]{"alexscaves", "EntityMixin"},
            "alexscaves.MixinACCameraShakeScan", new String[]{"alexscaves", "CameraMixin"}
    );

    private static final Map<String, Boolean> MOD_MIXIN_CACHE = new HashMap<>();

    /** Whether one of the mod's mixin configs lists this mixin. True when the configs cannot be read. */
    private static synchronized boolean modRegistersMixin(String modId, String mixinName) {
        return MOD_MIXIN_CACHE.computeIfAbsent(modId + "|" + mixinName, key -> {
            try {
                ModFileInfo modFile = LoadingModList.get().getModFileById(modId);
                if (modFile == null) {
                    return true;
                }
                java.nio.file.Path root = modFile.getFile().findResource("");
                boolean sawConfig = false;
                try (java.util.stream.Stream<java.nio.file.Path> files = java.nio.file.Files.list(root)) {
                    for (java.nio.file.Path file : (Iterable<java.nio.file.Path>) files::iterator) {
                        String name = file.getFileName().toString();
                        if (!name.endsWith(".json") || !name.contains("mixins")) {
                            continue;
                        }
                        sawConfig = true;
                        String text = java.nio.file.Files.readString(file);
                        if (text.contains("\"" + mixinName + "\"") || text.contains("." + mixinName + "\"")) {
                            return true;
                        }
                    }
                }
                return !sawConfig;
            } catch (Throwable throwable) {
                return true;
            }
        });
    }

    private static final Map<String, Boolean> CLASS_CACHE = new HashMap<>();

    /** Whether the jar of the given mod contains this class file. */
    private static synchronized boolean modHasClass(String modId, String classFile) {
        return CLASS_CACHE.computeIfAbsent(modId + "|" + classFile, key -> {
            try {
                ModFileInfo modFile = LoadingModList.get().getModFileById(modId);
                return modFile != null && java.nio.file.Files.exists(modFile.getFile().findResource(classFile));
            } catch (Throwable throwable) {
                return false;
            }
        });
    }

    private static synchronized boolean isModPresent(String modId) {
        Boolean cached = LOADED_CACHE.get(modId);
        if (cached != null) {
            return cached;
        }
        boolean present;
        try {
            present = LoadingModList.get().getModFileById(modId) != null;
        } catch (Throwable throwable) {
            present = false;
        }
        LOADED_CACHE.put(modId, present);
        return present;
    }

    private static synchronized int majorVersion(String modId) {
        Integer cached = MAJOR_CACHE.get(modId);
        if (cached != null) {
            return cached;
        }
        int major = Integer.MAX_VALUE;
        String version = modVersion(modId);
        int end = 0;
        while (end < version.length() && Character.isDigit(version.charAt(end))) {
            end++;
        }
        if (end > 0) {
            major = Integer.parseInt(version.substring(0, Math.min(end, 9)));
        }
        MAJOR_CACHE.put(modId, major);
        return major;
    }

    private static synchronized String modVersion(String modId) {
        String cached = VERSION_CACHE.get(modId);
        if (cached != null) {
            return cached;
        }
        String version = "";
        try {
            ModFileInfo modFile = LoadingModList.get().getModFileById(modId);
            if (modFile != null) {
                for (IModInfo mod : modFile.getMods()) {
                    if (mod.getModId().equals(modId)) {
                        version = mod.getVersion().toString();
                        break;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        VERSION_CACHE.put(modId, version);
        return version;
    }
}
