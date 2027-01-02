package com.misanthropy.collections_of_optimizations;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.fml.event.config.ModConfigEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;

public final class CoOConfig {
    public static boolean vanillaClassPresenceGoals = true;
    public static boolean vanillaSkipAbsentEffectRemoval = true;
    public static boolean vanillaReuseModelPartRotation = true;
    public static boolean vanillaPathfindingBackoff = true;
    public static boolean vanillaGossipTransferCache = true;
    public static boolean isbAffinityRingGuiLight = true;
    public static boolean ironsspellbooksShareEmptySyncedData = true;
    public static boolean obscureTooltipsNoIconParticles = true;
    public static boolean aquamiraeLakeIceRegionFix = true;
    public static boolean xaerolibFrameConfigMemo = true;
    public static int guardvillagersShieldFollowInterval = 10;
    public static int alexsmobsRaccoonBegInterval = 4;
    public static boolean flywheelWarmPrograms = true;
    public static boolean flywheelParkWorkers = true;
    public static boolean createSkipIdleBehaviourTicks = true;
    public static boolean createReleaseContraptionRenderLevels = true;
    public static boolean createCacheRuntimeData = true;
    public static boolean vanillaWeakBiomeSearchSlot = true;
    public static boolean vanillaTickingLevelMemo = true;
    public static boolean vanillaSnapshotEntityUnloads = true;
    public static boolean vanillaShareTemplatePositions = true;
    public static boolean vanillaReuseNoiseColumnCells = true;
    public static boolean vanillaReuseGradientRandom = true;
    public static boolean vanillaReuseBiomeListEncoding = true;
    public static boolean vanillaMultifaceWithoutStreams = true;
    public static boolean vanillaMemoBlockTickChunk = true;
    public static boolean vanillaSpawnChunkScope = true;
    public static boolean vanillaReleaseStructureTemplates = true;
    public static int vanillaStructureTemplateIdleSeconds = 300;
    public static int vanillaStructureTemplateSweepTicks = 1200;
    public static boolean tmrvSlotStackMemo = true;
    public static int tmrvRebuiltRecipeCache = 256;
    public static boolean immediatelyfastLayerOrderCache = true;
    public static boolean placeboHashComponents = true;
    public static boolean konkreteDeferVolumeThread = true;
    public static boolean soundphysicsFastRaycast = true;
    public static boolean soundphysicsLastChunk = true;
    public static boolean malumIdleLivingTick = true;
    public static boolean eidolonThrallCheck = true;
    public static boolean eidolonBoneArmorScan = true;
    public static boolean enderscapeSoundTypeCache = true;
    public static boolean enderscapeStructureMusicScan = true;
    public static boolean enderscapeMusicPlayerLeak = true;
    public static boolean blurFrameLogging = true;
    public static boolean mowziesmobsIdleEntityData = true;
    public static boolean mowziesmobsRenderTypeCache = true;
    public static boolean emiLootServerData = true;
    public static boolean emiLootReparseAfterLootJs = true;
    public static boolean isbSharedRecipeScrolls = true;
    public static boolean geckolibEasing = true;
    public static boolean geckolibKeyframeLookup = true;
    public static boolean undergardenRepelPaletteCheck = true;
    public static boolean undergardenScintlingGooCheck = true;
    public static boolean undergardenMuncherGriefing = true;
    public static boolean undergardenSkipCleanInfectionSync = true;
    public static boolean xaeroworldmapMarkOnlyChangedChunk = true;
    public static int xaeroworldmapTileRefreshMillis = 1500;
    public static int xaeroworldmapSkippedChunksPerMilli = 16;
    public static boolean xaeroworldmapWriteWithinRenderDistance = true;
    public static boolean vanillaMarkLoadedChunkOnce = true;
    public static boolean vanillaBudgetLightPolls = true;
    public static boolean vanillaCopyPalettesByEntry = true;
    public static boolean vanillaListPaletteWithMask = true;
    public static boolean geckolibShareAnimationData = true;
    public static boolean citadelSkipNonLavaFluidRenderEvent = true;
    public static boolean byepregenDirectSectionLookup = true;
    public static int swinginglanternsStaticBeyond = 48;
    public static boolean spelunkerySharedCellularSearch = true;
    public static boolean spelunkeryStripeLookupMemo = true;
    public static boolean spelunkeryStripeQuartBiome = true;
    public static boolean spelunkeryShareStripeNoise = true;
    public static boolean perceptionTrailColors = true;
    public static boolean shouldersurfingPatternMemo = true;
    public static boolean subtleeffectsTickerRemoval = true;
    public static boolean subtleeffectsRangeOnce = true;
    public static boolean subtleeffectsGeyserRandom = true;
    public static boolean subtleeffectsChestLookup = true;
    public static boolean subtleeffectsIdleWater = true;
    public static boolean subtleeffectsCoveredLava = true;
    public static boolean subtleeffectsSharedBiome = true;
    public static boolean alexsmobsLeakGuard = true;
    public static boolean citadelLeakGuard = true;
    public static boolean citadelTrackingOnlyBroadcast = true;
    public static boolean citadelBoundedPathQueue = true;
    public static boolean witherreincarnatedSkipIdleWitherScans = true;
    public static boolean fdbossesSkipArenaProtectionScan = true;
    public static boolean fdbossesSkipKineticFieldCollision = true;
    public static boolean fdbossesSkipHellscapeSkyScan = true;
    public static boolean fdbossesLocalOnlyPhaseSphereTick = true;
    public static boolean alexscavesCaveMapRelease = true;
    public static boolean xaeroSlimeSeedsLeakGuard = true;
    public static boolean morequesttypesBufferSweep = true;
    public static boolean clientUnloadRelease = true;
    public static boolean majruszsdifficultyForgetPhantomPlayer = true;
    public static boolean eeeabsmobsBossTargetRelease = true;
    public static boolean citadelSkipSameTickRate = true;
    public static boolean elysiumapiFastTransformerLookup = true;
    public static boolean morequesttypesFlatSummonScan = true;
    public static boolean notenoughanimationsFreezeCheckPerTick = true;
    public static boolean dungeonnowloadingLeakGuard = true;
    public static boolean arselementalSpellEntityReloadGuard = true;
    public static boolean redomesticateFastTamedCheck = true;
    public static boolean majruszsdifficultySpawnLimitMemo = true;
    public static boolean majruszsdifficultySkipSpawnRatePlayerScan = true;
    public static boolean vanillaFreeLeakedRenderTargets = true;
    public static boolean vanillaFlatBiomeSearch = true;
    public static boolean vanillaFastZipPackPaths = true;
    public static boolean vanillaFastBiomeTreeSort = true;
    public static boolean vanillaFastAttributeInstanceLookup = true;
    public static boolean vanillaClientFireImmuneMemo = true;
    public static boolean vanillaCacheResourceLocationString = true;
    public static boolean vanillaCacheBiomeLookups = true;
    public static boolean structureessentialsCheckFinalStateOnce = true;
    public static boolean sophisticatedbackpacksLazyShapes = true;
    public static boolean ironsspellbooksFlatSpellcasterScan = true;
    public static boolean emfReuseCompiledAnimations = true;
    public static boolean emfIndexedResourceExists = true;
    public static boolean emfCompiledPatterns = true;
    public static boolean doespotatotickRememberUpdateFix = true;
    public static boolean chunksendingCacheOnlyWhenShared = true;
    public static boolean alltheleaksSkipServerStopGc = true;
    public static boolean alltheleaksLazyLeakSummary = true;
    public static boolean alexscavesSkipDisabledBiomeHook = true;
    public static boolean alexscavesSkipUnlistedDimensionHook = true;
    public static boolean vanillaSkipEmptyOutlineOverlay = true;
    public static boolean vanillaNoBossFog = false;
    public static boolean vanillaPrepareLanguage = true;
    public static boolean vanillaGeodeNoiseBound = true;
    public static boolean mowzieShareChamberColumns = true;
    public static boolean vanillaSkipDeclinedFireworkSpark = true;
    public static boolean vanillaKeepOptionsOnLoadError = true;
    public static boolean alexscavesSkipDeadCaveMaps = true;
    public static boolean alexscavesRadiumEntityCollisions = true;
    public static boolean alexscavesSkipMovingBlockSearch = true;
    public static boolean alexscavesSkipCameraShakeScan = true;
    public static boolean alexscavesBiomeSampleTickCache = true;
    public static int chunksendingCacheSweepInterval = 20;
    public static boolean illusionerSkipIdleEncounterTick = true;
    public static boolean borninchaosCorpseFishEffectRefresh = true;
    public static boolean icebergCacheArmorClassLookup = true;
    public static boolean lodestoneSkipIdleDepthCopy = true;
    public static boolean kubejsSkipIdleHighlightPass = true;
    public static boolean xaeroworldmapSkipUploadBenchmark = true;
    public static boolean xaeroworldmapMarkLayersOnce = true;
    public static boolean xaeroworldmapLazyTileHeights = true;
    public static boolean xaerolibPersistBlockColors = true;
    public static boolean xaeroMinimapSkipHiddenRadar = true;
    public static boolean xaeroMinimapDeferRadarUpdate = true;
    public static boolean immediatelyfastReuseFallbackSets = true;
    public static boolean immediatelyfastMemoLayerOrder = true;

    public static final ModConfigSpec SPEC;

    private static final List<Runnable> BAKERS = new ArrayList<>();

    private static ModConfigSpec.BooleanValue fastBiomeBlendValue;

    public static boolean masterEnabled = true;
    public static boolean releaseStoppedServer = true;
    public static boolean goetyawakenScanOncePerTick = true;
    public static boolean almostunifiedBucketDuplicates = true;
    public static boolean kubejsIndexGeneratedPack = true;
    public static boolean immersiveaircraftSkipEmptyVehicleTrace = true;

    public static boolean curiosSkipSlotlessEntities = true;
    public static boolean curiosSkipClientTickOnNonPlayers = true;
    public static boolean curiosSkipNonPlayerRenderLayer = true;
    public static boolean curiosCacheEntitySlotLookup = true;
    public static boolean curiosFastEquippedItemMiss = true;
    public static boolean curiosFastFindFirstMiss = true;
    public static boolean curiosCacheItemKeys = true;
    public static boolean celestisynthLeanInvisibility = true;
    public static boolean dynamiccrosshairSkipEmptyHalf = true;
    public static boolean swinginglanternsCheapDebugStageCheck = true;
    public static boolean curiosReuseCurioMapView = true;
    public static boolean curiosReconcileCachedSlotModifiers = true;
    public static boolean curiosThreadSafeCaches = true;
    public static boolean curiosSkipForeignCapabilityLookup = true;

    public static boolean artifactsSkipClientTickOnNonPlayers = true;
    public static boolean artifactsFastPathKittySlippers = true;
    public static boolean artifactsFastPathUmbrella = true;

    public static boolean caelusSkipGroundedNonPlayers = true;

    public static boolean blockswapPaletteFilteredRetroGen = true;
    public static boolean blockswapScanPaletteIds = true;
    public static boolean justdirethingsAvoidChunkTickets = true;
    public static boolean justdirethingsLeanAreaPreviewScan = true;
    public static boolean goetydelightSkipIdleVisualEffects = true;
    public static boolean goetydelightLeanLogScan = true;
    public static boolean goetydelightCacheLogItems = true;

    public static boolean regionsunexploredCacheFurnaceBurnTimes = true;

    public static boolean gnetumSingleModIdLookup = true;

    public static boolean endinglibraryLeanCameraCapLookup = true;

    public static boolean bettercombatCacheWeaponAttributes = true;
    public static boolean bettercombatOffhandOnlyTwoHandedCheck = true;

    public static boolean citadelFastModelRender = true;

    public static boolean cofhCacheTranslucentRenderers = true;

    public static boolean createDedupeBigOutlineProbes = true;
    public static int createBigOutlinePickInterval = 5;

    public static boolean xaerolibCacheConfigProfile = true;
    public static boolean xaerolibCacheEnforcementCheck = true;

    public static int xaeroworldmapVramPollInterval = 500;
    public static int xaeroworldmapRenderProcessInterval = 4;
    public static boolean tooltipoverhaulCacheFrameTagKeys = true;
    public static boolean cablefacadesSkipEmptyLookup = true;
    public static boolean cablefacadesSkipGuardWhenEmpty = true;
    public static boolean fancymenuCacheScreenBlacklist = true;

    public static boolean geckolibReuseRenderVectors = true;
    public static boolean geckolibFastCubeWrite = true;
    public static boolean geckolibCacheBoneLookup = true;

    public static boolean saintsdragonsSkipRedundantBoneTracking = true;
    public static boolean saintsdragonsCacheShakeScan = true;
    public static boolean saintsdragonsCacheSkyfallScan = true;
    public static boolean saintsdragonsDrawHudOncePerFrame = true;
    public static boolean saintsdragonsSkipNonSeatBoneCapture = true;

    public static boolean immediatelyfastSingleBufferLookup = true;
    public static boolean immediatelyfastSkipIdleLayers = true;


    public static int fancymenuSeamlessCaptureInterval = 30;
    public static boolean fancymenuSkipRedundantScaleWrites = true;
    public static boolean fancymenuPinRenderStateToRenderThread = true;
    public static boolean fancymenuCacheScreenIdentifiers = true;
    public static boolean fancymenuMemoLocalSources = true;

    public static boolean emfDropZeroAngerEntries = true;
    public static boolean emfCacheNbtPerTick = true;
    public static boolean emiReleaseHistoryOnLeave = true;
    public static boolean emfCacheBlockEntityTypeName = true;
    public static boolean fancymenuTrackPoseStackOnlyInScreens = true;
    public static boolean emfParseTokensWithoutExceptions = true;
    public static boolean etfStacklessPropertyExceptions = true;

    public static boolean shouldersurfingSkipIdleCrosshairPick = true;
    public static double shouldersurfingCameraSweepStep = 0.125;
    public static boolean shouldersurfingMemoAdaptiveItemPatterns = true;

    public static boolean mowziesmobsReuseKnownLeader = true;
    public static boolean mahoutsukaiMemoAllEntities = true;
    public static boolean geckolibReuseBoneQueues = true;
    public static boolean geckolibPrimitiveEasing = true;
    public static boolean geckolibKeyframeLocals = true;
    public static boolean geckolibParseMolangNumbersWithoutExceptions = true;
    public static boolean ldlibSkipMissingMetadataThrow = true;
    public static int geckolibHoldDistantPosePixels = 0;
    public static int fancymenuInternetProbeSeconds = 600;
    public static boolean vanillaMemoBiomeFogColour = true;
    public static boolean vanillaSkipOrderIndependentSort = true;
    public static boolean vanillaMemoSkyColourPerTick = true;
    public static boolean vanillaSkipEmptyBeardifier = true;
    public static boolean vanillaPurgeStalePlayerMaps = true;
    public static boolean vanillaReuseNoiseChunkDensityGraph = true;
    public static boolean vanillaShareSurfaceEstimates = true;
    public static boolean vanillaPaceFramesBeforeSwap = false;


    public static boolean oculusSkipSignTextInShadowPass = true;
    public static boolean oculusSkipGlintInShadowPass = true;
    public static boolean oculusSkipNameTagsInShadowPass = true;
    public static boolean oculusSkipBannerPatternsInShadowPass = true;
    public static boolean oculusSkipBatchingWithoutShaders = true;

    public static boolean vanillaCacheArmorModelBakes = true;
    public static boolean vanillaCacheOutlineEdges = true;

    public static boolean lootrSkipIdleTileTicker = true;
    public static boolean lootrKeepFreshChunks = true;
    public static boolean servercoreBroadcastRetry = true;
    public static boolean guardVillagersWorldgenVariant = true;
    public static boolean snowRealMagicBetterCombatSwingThrough = true;
    public static boolean alexsmobsRhinoStrollTrustFirst = true;
    public static boolean betterFpsDistSodiumVideoScreen = true;

    public static boolean naturesauraFastAuraChunkSweep = true;
    public static boolean naturesauraResolveWatchedChunks = true;

    public static int xaeroMinimapRenderFpsCap = 0;
    public static boolean w2w2DeferWaypointSave = true;

    public static boolean terrablenderCacheNamespaceRule = true;
    public static boolean terrablenderThreadLocalAreaCache = true;
    public static boolean terrablenderDedupeStackedLayers = true;

    public static boolean biomeswevegoneSkipForeignChunkTerrain = true;

    public static boolean biolithRestampSwappedBiomeSource = true;
    public static boolean biolithEarlyRegistryCapture = true;
    public static boolean biolithReuseBiomeEntries = true;
    public static boolean biolithFlatSearch = true;
    public static boolean simplyswordsSkipSwarmScanWithoutBees = true;
    public static boolean yungsapiCacheBeardifierBoxes = true;
    public static boolean fdlibSweepSourcesOnSoundThread = true;
    public static boolean hedgesbestiarySkipEggBlockSync = true;
    public static boolean hedgesbestiaryFixFlyerNavigationLoop = true;
    public static boolean hedgesbestiaryTemptCheckTameFirst = true;
    public static boolean hedgesbestiaryCacheBeamRenderType = true;
    public static int hedgesbestiaryTearacudaFleeScanInterval = 4;
    public static int hedgesbestiaryHuntingScanSlowdown = 2;
    public static boolean luminousbeastsSkipRedundantDimensionRefresh = true;
    public static boolean luminousbeastsReuseModelLocations = true;
    public static boolean luminousbeastsSkipForeignAnimationSync = true;
    public static boolean luminousbeastsShareAnimationBuilds = true;
    public static boolean luminousbeastsCacheProcedureTags = true;

    public static boolean terramitySkipItemAnimationCopies = true;
    public static boolean terramitySkipForeignEntityAnimations = true;
    public static boolean terramityMemoizeProcedureRaycasts = true;
    public static boolean terramitySkipClientCurioScans = true;
    public static boolean terramitySkipArmorAnimationScan = true;
    public static boolean terramityFixPhasingShaderStomp = true;

    public static boolean armageddonSkipForeignEntityAnimations = true;
    public static boolean armageddonCacheProgressionIds = true;

    public static boolean borninchaosSkipItemAnimationCopies = true;
    public static boolean borninchaosSkipForeignEntityAnimations = true;
    public static boolean borninchaosReuseModelLocations = true;
    public static boolean borninchaosSkipRedundantDimensionRefresh = true;
    public static boolean borninchaosNarrowMinionScans = true;

    public static boolean brutalbossesSkipNonLivingBossCapability = true;
    public static boolean brutalbossesLeanBossUiTick = true;

    public static boolean brutalityFixDoubleTickCounters = true;
    public static int brutalityProximityScanInterval = 4;
    public static boolean brutalityFastArmorSetCheck = true;
    public static boolean brutalitySealTypeNoThrow = true;
    public static boolean brutalitySkipUnwatchedEffectSync = true;
    public static boolean brutalitySkipIdleBlightScan = true;

    public static boolean mutantmonstersLeanSpawnLimitScan = true;
    public static boolean mutantmonstersSkipEmptyShoulderLookup = true;

    public static boolean manybowsSkipInactiveOriginsQuiver = true;
    public static boolean cncSkipClientEncounterScans = true;
    public static int cncEncounterScanInterval = 5;
    public static boolean cncSkipForeignEntityAnimations = true;
    public static boolean cncSkipRedundantDimensionRefresh = true;
    public static boolean cncGateCaribouDashScan = true;
    public static boolean cncCacheWechugeFogScan = true;
    public static int cncSasquatchTextureScanInterval = 4;
    public static boolean cncSkipClientWoodKnockScan = true;
    public static boolean cncFixSobbingShaderStomp = true;

    public static boolean crittersandcompanionsGateRedPandaAvoidGoal = true;
    public static int crittersandcompanionsKoiLuckScanInterval = 10;
    public static boolean crittersandcompanionsMemoNecklaceLookup = true;
    public static boolean crittersandcompanionsSkipEmptyLeashRender = true;
    public static int crittersandcompanionsCritterItemScanInterval = 4;
    public static boolean crittersandcompanionsFastBehaviourLookup = true;

    public static boolean cucumberLeanTileDispatch = true;
    public static boolean cucumberLeanTagTooltip = true;
    public static boolean cucumberCacheTagLookup = true;

    public static boolean konkreteDeferSoundVolumeThread = true;

    public static boolean dynamictreesLeanLeafPlacement = true;
    public static boolean dynamictreesLeanLeafHydration = true;
    public static boolean dynamictreesCacheThickTrunkShape = true;
    public static boolean dynamictreesBoundedRapidRot = true;

    public static boolean mysticalagricultureLeanAugmentLookup = true;
    public static boolean mysticalagricultureLeanAbilityCache = true;
    public static boolean mysticalagricultureSkipIdleSoulExtractor = true;
    public static boolean mysticalagricultureMemoCropNameKey = true;
    public static boolean mysticalagricultureCacheFurnaceRecipe = true;

    public static boolean skarriermobsSkipForeignEntityAnimations = true;
    public static boolean skarriermobsLeanDaylightBurnScan = true;
    public static boolean skarriermobsLeanResisteelToolScan = true;
    public static boolean skarriermobsLeanResisteelSwordScan = true;
    public static boolean skarriermobsLeanResisteelSetTracking = true;
    public static boolean skarriermobsLeanTargetProximityScans = true;
    public static boolean skarriermobsNarrowRegionScans = true;
    public static boolean industrialforegoingSkipStasisTagChurn = true;
    public static boolean enigmaticaddonsSkipUnsetPersistentData = true;
    public static boolean enigmaticaddonsSkipIdleFrostScan = true;
    public static boolean enigmaticdelicacySkipUnsetPersistentData = true;
    public static int enigmaticlegacyGuardianHeartScanInterval = 4;
    public static boolean enigmaticlegacyNarrowCursedRingAngerScan = true;
    public static boolean enigmaticlegacyGroupTabMembers = true;
    public static boolean enigmaticlegacyPruneAngeredGuardians = true;
    public static boolean enigmaticlegacyCachedCurioLookup = true;
    public static boolean travelopticsLeanClimbCurioScan = true;
    public static boolean travelopticsLeanCastEffectChecks = true;
    public static boolean celestialenchantmentsSkipUnenchantedTick = true;
    public static boolean celestialenchantmentsLeanSlotEnchScan = true;
    public static boolean celestialcoreLeanItemTransformScan = true;
    public static boolean celestialcoreMatchStatBlockRecipe = true;
    public static boolean adamsarsplusLeanDisruptionPurge = true;
    public static boolean adamsarsplusSkipClientFlameAura = true;
    public static int adamsarsplusFlameAuraScanInterval = 10;
    public static boolean uniqueaccessoriesLeanWaistWarmerScan = true;
    public static boolean uniqueaccessoriesSkipUnsetPersistentData = true;

    public static boolean bloodmagicCacheArcRecipeList = true;
    public static boolean bloodmagicCacheArcFurnaceRecipe = true;
    public static boolean bloodmagicFastRoutingConnectivity = true;

    public static boolean animusCacheEquivalencyPreview = true;

    public static boolean patchouliCacheBookItemLookup = true;

    public static boolean structurifyFastStructureSetLookup = true;
    public static boolean structurifySkipDisabledStructureChecks = true;
    public static boolean structurifyLeanHeightCache = true;
    public static boolean structurifyLeanOverlapSections = true;
    public static boolean structurifyCacheStructureSetEntries = true;
    public static boolean structurifySkipStartCheckWrap = true;
    public static int structurifyHeightCacheSize = 4096;
    public static boolean structurifyHeightCacheWorldReset = true;

    public static boolean lithostitchedFastTemplateShuffle = true;
    public static boolean lithostitchedCacheBiomeModifierList = true;
    public static boolean lithostitchedReuseSampledDensity = true;
    public static boolean lithostitchedSkipUnusedRegions = true;
    public static boolean lithostitchedFastAllOf = true;
    public static boolean lithostitchedLazyRegions = true;
    public static boolean lithostitchedReplaceByBiome = true;
    public static boolean lithostitchedIdentityDensityValues = true;
    public static boolean lithostitchedClimateFirst = true;
    public static boolean lithostitchedCacheBlockSwapMap = true;

    public static boolean bossesriseNarrowCinematicScan = true;
    public static boolean bossesriseLeanVfxScan = true;
    public static boolean soulsweaponsLeanDespawnTimer = true;
    public static boolean soulsweaponsCacheModPresence = true;
    public static boolean soulsweaponsSkipIdlePostureMax = true;
    public static boolean soulsweaponsSendBarsOnChange = true;
    public static boolean soulsweaponsSkipIdleBuildupTick = true;
    public static boolean konweaponSkipItemAnimationCopies = true;
    public static boolean immersiveaircraftBatchOverlay = true;
    public static boolean ftbchunksSkipHiddenMinimapWork = true;
    public static boolean ftbchunksFastRegionWrite = true;
    public static boolean ftbchunksMemoMinimapRegions = true;
    public static boolean ftbchunksCoalesceMinimapUploads = true;

    public static boolean jeiWeakUnsupportedContainers = true;
    public static boolean radiumPartEntityCollisions = true;
    public static boolean radiumMemoEntityTouchableFlag = true;
    public static boolean radiumNoThrowMethodOverrideScan = true;
    public static boolean radiumFixHashPaletteCopy = true;
    public static boolean radiumKeepBorderListeners = true;
    public static boolean farmersdelightShareToolActionScan = true;
    public static boolean terrablenderLazyNamespaceRules = true;
    public static boolean vanillaSkipIrrelevantFireScan = true;
    public static boolean vanillaDryRaycast = true;
    public static boolean vanillaTrimUnreachableLeaves = true;
    public static boolean vanillaParallelMipmaps = true;
    public static int vanillaDebugScreenRefreshMs = 100;
    public static boolean vanillaReplayVillagerLayers = true;
    public static boolean vanillaRingEarlyAnswer = true;
    public static boolean vanillaParkServerBlockEntities = true;
    public static boolean vanillaUnparkOnTickingChange = true;
    public static boolean vanillaSleepIdleItems = true;
    public static boolean vanillaMergeSettledItems = true;
    public static boolean vanillaSleepIdleOrbs = true;
    public static boolean vanillaSleepIdleArrows = true;
    public static boolean vanillaSleepIdleArmorStands = true;
    public static boolean vanillaLeanGameEventLookup = true;
    public static boolean vanillaPrecheckBlockRemovalScan = true;
    public static boolean vanillaPrecheckRepellentScan = true;
    public static boolean vanillaDeferSunBurnWetCheck = true;
    public static boolean vanillaSkipEmptyDisabledFlags = true;
    public static boolean forgeStatusPingChannelGroups = true;
    public static boolean forgeRenderLayerMemo = true;
    public static boolean forgePlainTranslationFormat = true;
    public static boolean forgeCustomPayloadHeapCopy = true;
    public static boolean vanillaBoundBeardifierReach = true;
    public static boolean vanillaNumberTagChecks = true;
    public static boolean vanillaDeferBlockedTickContainers = true;
    public static boolean vanillaShareColumnHeights = true;
    public static boolean createSinglePassContraptionCollision = true;
    public static boolean ftbchunksDisableMapWriting = false;
    public static boolean ftbchunksDisableWaystoneIcons = false;
    public static boolean punchyCacheResourceStackMisses = true;
    public static boolean punchySkipEmfDebugTrace = true;
    public static boolean punchyMemoBlacklistMatch = true;
    public static boolean punchyCacheItemIds = true;
    public static boolean punchySkipUnusedGeoScan = true;
    public static boolean punchyMemoActiveMixOptions = true;
    public static boolean punchyMemoAnimationMerge = true;
    public static boolean punchyMemoSpearChecks = true;
    public static boolean embeddiumCacheShaderSources = true;
    public static boolean alltheleaksSkipCrashReportGc = true;
    public static boolean l2hostilitySkipTraitlessCapLookup = true;
    public static boolean l2hostilityLeanCurioItemCheck = true;
    public static boolean l2hostilityNamePlateSightPerTick = true;
    public static boolean fallentraitsCacheSpawnBonus = true;
    public static boolean fallentraitsClampInfernalFollowRange = true;
    public static boolean fallentraitsIndexDevourers = true;
    public static boolean fallentraitsSkipUnchangedRelicModifiers = true;
    public static boolean fallentraitsSkipUnusedStreakReset = true;
    public static boolean fallentraitsSkipUnsetPersistentData = true;
    public static boolean fallentraitsSkipUnmarkedEffectOwner = true;
    public static boolean fallentraitsSkipIdleRootSlotList = true;
    public static boolean fallentraitsCacheRenderScale = true;
    public static boolean fallentraitsSkipUnchangedDayNightModifiers = true;
    public static boolean iceandfireFastEntityDataLookup = true;
    public static boolean iceandfireSkipPathDebugRender = true;
    public static boolean iceandfireSkipEmptyArmorLayer = true;
    public static boolean iceandfireCacheDragonTexture = true;
    public static boolean iceandfireSkipEmptyDragonLayers = true;
    public static boolean iceandfireLeanMultipartTick = true;
    public static int iceandfireDragonTargetSearchHeight = 32;
    public static boolean iafdragonfixStructureDens = true;
    public static int iafdragonfixRoostSpawnDistance = 800;
    public static int iafdragonfixCaveSpawnDistance = 800;
    public static boolean mowziesmobsFastCapabilityLookup = true;
    public static boolean mowziesmobsDedupeCapabilityAttach = true;
    public static boolean mowziesmobsCacheCameraShakeScan = true;
    public static int mowziesmobsBossMusicPacketInterval = 5;
    public static boolean mowziesmobsSkipMissingPrevTargetThrow = true;
    public static boolean mowziesmobsLeanBoneLookup = true;
    public static boolean mowziesmobsHoistChainRenderMatrix = true;
    public static int mowziesmobsDynamicChainSubstepCap = 4;
    public static boolean mowziesmobsCacheUmvuthanaLeader = true;
    public static boolean mowziesmobsLeanModelBoxVectors = true;
    public static boolean mowziesmobsSkipBlankElokosaTransform = true;
    public static boolean mowziesmobsSharedThreatScan = true;
    public static boolean mowziesmobsTamedAvoidFirst = true;
    public static boolean mowziesmobsLeaderById = true;
    public static boolean mowziesmobsShortcutPathTypes = true;
    public static boolean mowziesmobsSkipWeightlessCycles = true;
    public static boolean mowziesmobsLeanLayerBoneScan = true;
    public static boolean mowziesmobsCacheEffectRenderTypes = true;
    public static boolean pickupnotifierSkipOpaqueSpriteBuffer = true;
    public static boolean placeboSkipEmptyEnchantmentEvent = true;

    public static boolean photonLeanParticleQuads = true;
    public static boolean photonLeanParticleLight = true;
    public static boolean photonLeanTrailVertices = true;
    public static boolean photonDropEmptyEffectCacheEntries = true;
    public static boolean integratedapiSkipEmptyBeardifier = true;
    public static boolean echelonCacheTierAttributeUuids = true;
    public static boolean elysiumapiMemoClimateSample = true;
    public static boolean elysiumapiCacheSoundTransformers = true;
    public static boolean balmMemoDynamicModelKeys = true;
    public static boolean balmCacheConfigIdentifier = true;

    public static boolean dungeoncrawlSkipBlockEntityProbe = true;

    public static boolean moonlightSkipEmptyMapMarkerScan = true;

    public static boolean pehkuiLeanScaleTick = true;
    public static boolean pehkuiMemoModifierType = true;
    public static boolean pehkuiCacheEveryScaleType = true;

    public static boolean tonsofenchantsSkipAbsentAttributeRemoval = true;
    public static boolean tonsofenchantsFrostbiteSkipClient = true;
    public static boolean tonsofenchantsLeanAttributeLookup = true;
    public static boolean tonsofenchantsSinglePhasePlayerTick = true;

    public static boolean subtleeffectsDisplayTickPlan = true;
    public static boolean subtleeffectsMemoBiomeFiddles = true;
    public static boolean subtleeffectsIdleFluidHooks = true;
    public static boolean subtleeffectsUnusedBubbleTint = true;
    public static boolean subtleeffectsOneRangeCheck = true;
    public static boolean subtleeffectsDryChestTicker = true;
    public static boolean subtleeffectsLeanTickerRemoval = true;

    public static boolean immersiveweatheringFastSpread = true;
    public static boolean immersiveweatheringGrowthTable = true;
    public static boolean immersiveweatheringOneChanceRoll = true;
    public static boolean immersiveweatheringAreaScan = true;
    public static boolean immersiveweatheringLeanFluidGenerators = true;
    public static boolean immersiveweatheringLeafPileTint = true;

    public static boolean arsengSkipDeadRelayListeners = true;
    public static boolean arsengGateGenericInvWrapper = true;

    public static boolean perceptionShareDefaultTrailData = true;

    public static boolean quarkSkipPigLitterTagChurn = true;

    public static boolean zetaLeanStructureReplacement = true;
    public static boolean zetaShareEventWrappers = true;

    public static boolean goetyCacheCapabilityOptional = true;
    public static boolean goetySkipCapabilityFallback = true;
    public static boolean goetyCacheBrewEffects = true;
    public static boolean goetyFastEmptyAllyCheck = true;
    public static boolean goetyFastCurioItemMiss = true;
    public static boolean goetyMemoCurioFilter = true;
    public static boolean goetySkipBossMusicTargetLookup = true;
    public static boolean goetyCacheFogWightScan = true;
    public static boolean goetyCacheShakeScan = true;

    public static boolean cataclysmCacheShakeScan = true;
    public static boolean cataclysmSkipIdleAnimate = true;
    public static boolean cataclysmReuseLayerPose = true;
    public static boolean cataclysmLeanPoseReset = true;
    public static boolean cataclysmCacheCicleTexture = true;
    public static boolean cataclysmCacheTentacleLight = true;
    public static boolean cataclysmPruneLightningRenders = true;
    public static boolean cataclysmScanOnlyOnDamageTicks = true;
    public static boolean cataclysmSkipClientBeamEntityScan = true;
    public static boolean cataclysmSkipEmpScanWithoutEmp = true;
    public static boolean cataclysmTentacleDistanceBeforeSight = true;
    public static boolean cataclysmUnsyncedMissileFuse = true;
    public static boolean cataclysmSandstormSoundCleanup = true;
    public static boolean cataclysmCacheCapabilities = true;
    public static boolean cataclysmShareItemRenderer = true;
    public static boolean cataclysmBossMusicOnChange = true;
    public static boolean cataclysmFastStructureCheck = true;
    public static boolean cataclysmBasaltPrecheck = true;
    public static boolean cataclysmSkipIdleArmPoseEvent = true;
    public static boolean cataclysmQuietTentacleLoad = true;
    public static boolean cataclysmLazyMonstrousHelmScan = true;
    public static boolean cataclysmLeanDeeplingSwimRefresh = true;
    public static boolean cataclysmDeeplingRideCheckFirst = true;
    public static boolean cataclysmSwimCheckFirst = true;
    public static boolean cataclysmLeanMonstrosityBlockBreaking = true;
    public static boolean cataclysmLeanRiftBlockBreaking = true;
    public static boolean cataclysmSkipServerLegSolver = true;
    public static boolean cataclysmCacheHomeDimension = true;
    public static boolean dodosmobsCacheShakeScan = true;
    public static boolean eeeabsmobsCacheShakeScan = true;
    public static boolean fromtheshadowsCacheShakeScan = true;
    public static boolean gtbcsCacheShakeScan = true;

    public static boolean gtbcsgeomancyGateGrandmasterSpawnScan = true;
    public static boolean gtbcsgeomancySkipNonCasterCastingTick = true;
    public static boolean legendarymonstersCacheShakeScan = true;
    public static int legendarymonstersBossMusicInterval = 10;
    public static boolean legendarymonstersSkipDeadZoomWork = true;
    public static boolean legendarymonstersGuardCameraNullPlayer = true;
    public static boolean legendarymonstersFixAnnihilatorProcChance = true;

    public static boolean mythsandlegendsCacheFogBossScan = true;
    public static boolean mythsandlegendsCacheShakeScan = true;

    public static boolean ambientsoundsMemoBiomeMatch = true;

    public static boolean timmStreamMusic = true;
    public static boolean timmSkipStructureScan = true;
    public static boolean timmCacheMusic = true;
    public static boolean timmDebugLogToDebug = true;
    public static int arsnouveauSkyTextureInterval = 1;

    public static boolean arselementalFixGlobalHealBoost = true;
    public static boolean arselementalSkipBangleScan = true;
    public static boolean arselementalLeanCurioFallback = true;
    public static boolean arselementalSkipNonSonicMirrorRoll = true;
    public static boolean arselementalFixCurioBagKeybind = true;
    public static boolean pehkuiMemoInteractionBoxScales = true;
    public static boolean pehkuiCacheClientScales = true;

    public static boolean relicsClampEssenceSpeed = true;
    public static boolean morerelicsHoistEquippedCurios = true;
    public static boolean morerelicsSafeDelayedTasks = true;
    public static boolean terracurioCachedCurioLookup = true;
    public static boolean terracurioLeanAttributeMap = true;
    public static boolean terracurioSkipIdleAggroScan = true;
    public static boolean terracurioSkipUnchangedIceFlag = true;
    public static boolean cosmeticarmorPerPlayerRestoreQueue = true;
    public static double relicsEssenceMaxSpeed = 4.0D;

    public static boolean morehitboxesSkipAbsentMultiPartFilter = true;

    public static boolean goetyrevelationCacheHaloLookup = true;
    public static boolean revelationfixSkipMobFluidStandScan = true;
    public static boolean revelationfixSkipOutlineScan = true;
    public static boolean revelationfixSkipNonSpiderHurtByTargetEvents = true;

    public static boolean macabreSkipForeignEntityAnimations = true;
    public static boolean macabreSkipItemAnimationCopies = true;
    public static boolean macabreCoalesceVariableSync = true;

    public static boolean alexsmobsSkipCreeperAvoidGoals = true;
    public static int alexsmobsSpiderFlyScanInterval = 10;
    public static boolean alexsmobsReleaseLevelMaps = true;
    public static boolean alexsmobsCrowScanPrecheck = true;

    public static boolean alexscavesMemoRareBiomeQuads = true;
    public static boolean alexscavesMemoClimateSample = true;
    public static boolean alexscavesCacheShakeScan = true;
    public static boolean alexscavesSingleMagnetQuery = true;

    public static boolean architecturyDirectEventDispatch = true;

    public static boolean adastraMemoPlanetDefaults = true;

    public static boolean supplementariesLeanEndermanSkullWatch = true;
    public static boolean supplementariesSkipNonSignCapSync = true;
    public static boolean supplementariesMemoMapTintLookup = true;

    public static boolean amendmentsSkipIdleSwaySync = true;

    public static boolean copycatsMemoStateOcclusion = true;
    public static boolean copycatsFastMigrationChecks = true;
    public static boolean copycatsCachedModelConfig = true;
    public static boolean copycatsLeanVirtualWorldCheck = true;

    public static int itemEntityRenderCap = 1;
    public static boolean vanillaMemoGlyphFontSet = true;
    public static boolean vanillaMemoOutlineStyle = true;
    public static boolean vanillaFasterStructureLocation = true;
    public static boolean vanillaTrimTemplateTopAir = true;
    public static boolean vanillaFixBoatFallDamage = false;
    public static boolean vanillaPredictableItemDrops = false;
    public static boolean vanillaLeanTrackerSectionPos = true;
    public static boolean vanillaLeanSuffocationScan = true;
    public static boolean vanillaLeanMenuBroadcast = true;
    public static boolean vanillaLeanTrackerDelta = true;
    public static boolean vanillaCacheBiomeQuartLookups = true;
    public static boolean vanillaMemoCameraFluid = true;
    public static boolean vanillaIndexModFiles = true;
    public static boolean vanillaIndexModFilesInBackground = true;
    public static boolean vanillaIndexModFileListing = true;
    public static boolean vanillaCachePackNamespaces = true;
    public static boolean vanillaSkipAbsentPackNamespaces = true;
    public static boolean vanillaPlaceFeaturesWithoutStreams = true;
    public static boolean vanillaSkipEmptyOwnerUuidParse = true;
    public static boolean vanillaCacheStaticHardwareReport = true;
    public static boolean vanillaIndexZipPacks = true;
    public static boolean vanillaMemoSkyColour = true;
    public static boolean vanillaPurgeGhostPlayers = true;
    public static boolean vanillaFastBiomeBlend = true;
    public static double vanillaMovementCheckSlack = 100.0D;
    public static boolean vanillaDisableFlyingKick = true;
    public static boolean vanillaCacheModelPartLookups = true;
    public static boolean vanillaLeanKeyframeAnimation = true;
    public static boolean vanillaSkipFadedKeyframeAnimations = true;
    public static boolean vanillaSkipUnusedShaderSamplers = true;
    public static boolean vanillaCacheEntityRenderers = true;
    public static boolean vanillaReuseEntityMeshes = false;
    public static boolean vanillaReuseBlockEntityMeshes = false;
    public static int vanillaMeshReuseHz = 0;
    public static int vanillaBlockEntityMeshReuseHz = 60;
    public static String vanillaMeshReuseAllow = "";
    public static boolean vanillaCacheStateTags = true;
    public static int vanillaChunkSaveCompressionLevel = -1;
    public static boolean vanillaPoolChunkInflaters = true;
    public static boolean vanillaSurfaceBiomeDispatch = true;
    public static boolean citadelIdentityMergedRules = true;
    public static boolean citadelBiomeDispatchSurfaceRules = true;
    public static boolean continuityPlainRandom = true;
    public static boolean continuitySkipPlainEmissive = true;
    public static boolean morecullingCacheCantCull = true;
    public static boolean morecullingCacheFaces = true;
    public static boolean irisCacheTranslucencyOrder = true;
    public static boolean irisSparseClearTimeSize = true;
    public static boolean fzzyconfigFrameConditionMemo = true;
    public static boolean eternalstarlightSkipPlainAccessoryStacks = true;
    public static boolean vanillaUniformSectionLookup = true;
    public static boolean vanillaClientDoorHalfSync = true;
    public static boolean vanillaServerDoorResync = true;
    public static boolean vanillaEatWhenFull = false;
    public static boolean villagersRepairGolems = false;
    public static boolean vanillaAxisAlignedRotation = true;
    public static boolean vanillaLeanBlockPosRange = true;
    public static boolean createsolarMemoGogglesLookup = true;
    public static int xaeroworldmapUploadHeadroomMicros = 1000;
    public static boolean xaeroworldmapOpenReflectedFields = true;
    public static boolean xaeroworldmapOrphanUploadPbo = true;
    public static boolean xaeroworldmapIdleMapFrameWait = true;
    public static int xaeroworldmapMapFrameSpinTail = 200;
    public static boolean gnetumMemoCacheSettings = true;
    public static boolean mcreatorShareDefaultPlayerVariables = true;

    public static boolean distanthorizonsClearBiomeCachesOnUnload = true;
    public static boolean distanthorizonsMemoBiomeBlendColors = true;
    public static boolean distanthorizonsCacheChunkBiomeLookup = true;

    public static boolean summonityCacheOwnedMinionScans = true;
    public static int summonityIdleTargetScanInterval = 4;
    public static boolean summonityCacheDragonParts = true;
    public static boolean summonityFastCurioMiss = true;
    public static boolean summonitySkipUnchangedSlotSync = true;
    public static boolean summonityMemoDroneModifierIds = true;

    public static boolean oddaccessoriesFastCurioMiss = true;
    public static boolean oddaccessoriesGateMealToyScan = true;
    public static int oddaccessoriesCloakAggroScanInterval = 4;
    public static int oddaccessoriesCloakActionBarInterval = 10;
    public static int oddaccessoriesNameUpdateInterval = 10;
    public static boolean oddaccessoriesMemoBagRewardPool = true;
    public static boolean titaniumSkipRedundantProgressWrite = true;
    public static boolean titaniumMemoRecipeLists = true;
    public static boolean titaniumSkipEmptyTransferScan = true;
    public static boolean titaniumCachedFacingState = true;

    public static boolean domesticationinnovationFastEnchantLookup = true;
    public static boolean domesticationinnovationSafeCollarPrune = true;

    public static boolean moreartifactsFastEquipState = true;
    public static boolean moreartifactsTickEndPhaseOnly = true;
    public static boolean moreartifactsPruneDamageMaps = true;

    public static boolean simplymoreSkipUnheldFootfalls = true;

    public static boolean celestisynthFastCapabilityLookup = true;

    public static boolean hexereiDisableDynamicLights = true;
    public static boolean hexereiCacheLightToggle = true;
    public static boolean hexereiSkipEmptyLightScan = true;
    public static boolean hexereiLazyModelSwaps = false;

    public static boolean covenantofthesevenTickEndPhaseOnly = true;
    public static boolean covenantofthesevenSilenceDebugSpam = true;

    public static int simplyswordsConfigRereadInterval = 1000;

    public static boolean apothicattributesSkipReplacedTooltipModifiers = true;

    public static int easyvillagersDirtyMarkInterval = 20;

    public static boolean companionsLeanEntityTracker = true;
    public static boolean companionsDeferTeslaRebuild = true;
    public static int companionsTeslaPruneInterval = 200;
    public static boolean companionsFastOwnerWalk = true;

    public static boolean immersivearmorsLeanSteampunkOverlay = true;
    public static boolean immersivearmorsSkipClientSetBonusWrite = true;

    public static int starcatcherFishRadarScanIntervalMs = 5000;
    public static boolean starcatcherTournamentProfileFallback = true;

    public static boolean neobackportsCacheComponentDefaults = true;

    public static boolean faunifyLeanPlayerProximityScan = true;
    public static int faunifyMillipedeParentScanInterval = 20;

    public static int undergardenRotspawnRepelScanRadius = 48;
    public static boolean undergardenStaggerRotspawnRepelScan = true;
    public static boolean undergardenLeanScintlingGooTrail = true;
    public static int undergardenScintlingIdleGooInterval = 10;
    public static boolean undergardenMuncherRespectMobGriefing = true;
    public static boolean undergardenSkipRedundantMasticatorSpeedSync = true;
    public static boolean undergardenTolerateUnregisteredForgottenTargets = true;

    public static boolean darkdoppelgangerLeanBossBarNameCheck = true;
    public static boolean darkdoppelgangerFixDoubleMinionSpawn = true;
    public static boolean darkdoppelgangerSkipDuplicateSpellScan = true;

    public static boolean torchmasterCacheLevelLightRegistry = true;
    public static boolean torchmasterMegaTorchRangeCheckFirst = true;

    public static boolean textanimatorSkipUnknownEffectTags = true;
    public static boolean textanimatorStacklessEffectErrors = true;
    public static boolean textanimatorSkipIdleTypewriterProbe = true;
    public static boolean textanimatorParseParamsWithoutExceptions = true;
    public static boolean itemfiltersCacheTagFilterKeys = true;

    public static boolean cognitionSkipClientInfection = true;
    public static boolean cognitionCacheInfectingRecipes = true;
    public static boolean cognitionLeanPlayerScan = true;
    public static boolean cognitionSkipForeignTooltipScan = true;

    public static boolean opposingforceCacheStealthVisibility = true;
    public static boolean opposingforceSkipClientEffectTicks = true;

    public static boolean peyroscytheServerOnlyAuraScans = true;
    public static int peyroscytheAuraEffectApplyInterval = 10;
    public static boolean peyroscytheBlackFlameWingsServerOnlyContact = true;

    public static boolean somakespellsSkipUnlinkedConnectionTick = true;
    public static boolean somakespellsCacheBalanceUuids = true;

    public static boolean biomancySkipEmptySpawnQuery = true;
    public static boolean biomancyCacheSpatialStorage = true;
    public static boolean biomancyCacheSpatialLevelKey = true;

    public static boolean notenoughanimationsCachePetScan = true;
    public static boolean notenoughanimationsSkipServerSwordTracking = true;

    public static boolean lethalitySkipDuplicateTickPhases = true;
    public static boolean lethalityServerOnlyBiomeBladeState = true;
    public static boolean lethalityLeanBonusDropCheck = true;
    public static boolean lethalitySkipUnequippedCharmScan = true;
    public static boolean lethalityFixServerSideSosName = true;

    public static boolean castercuriosbonusCachedCurioLookup = true;
    public static boolean castercuriosbonusServerOnlyManaToHealth = true;
    public static boolean castercuriosbonusPerPlayerCurioThrottle = true;

    public static boolean legendaryspellbooksLeanTornadoScan = true;
    public static boolean legendaryspellbooksLocalPlayerDriftScan = true;
    public static int legendaryspellbooksAnnihilationBonusInterval = 10;

    public static boolean meetyourfightCachedCurioLookup = true;
    public static boolean meetyourfightServerOnlyGlowSweep = true;

    public static boolean bmdLeanWardSpawnScan = true;
    public static boolean bmdLeanMonolithExplosionScan = true;
    public static boolean bmdLeanLevitationFlightScan = true;
    public static boolean bmdSinglePlayerTickPhase = true;

    public static boolean mahoutsukaiSkipClientAuthorityTick = true;
    public static boolean mahoutsukaiLeanRipperTick = true;
    public static boolean mahoutsukaiLeanProjectorEnchantScan = true;
    public static boolean mahoutsukaiFixStaffSensitivity = true;
    public static boolean mahoutsukaiPurgeInsightTargets = true;

    public static boolean primitivemobsSkipVillagerGoblinAvoid = false;
    public static int primitivemobsVillagerGoblinAvoidInterval = 5;
    public static int primitivemobsSheepmanPiglinAvoidInterval = 5;

    public static int ribbitsWaterCropsScanInterval = 20;
    public static int ribbitsFishScanInterval = 20;
    public static int ribbitsBandScanInterval = 10;
    public static boolean ribbitsFixPerformerCrash = true;
    public static boolean hazennstuffCacheGeoResources = true;

    public static boolean speciesFixDoubleRenderListener = true;
    public static int speciesWickedHauntScanInterval = 20;
    public static int speciesLimpetScareScanInterval = 10;

    public static boolean cookingforblockheadsIdempotentCompatReload = true;
    public static boolean cookingforblockheadsCacheOvenSmeltingResult = true;
    public static boolean cookingforblockheadsOvenFacingFromState = true;
    public static boolean cookingforblockheadsIndexRecipeBookScan = true;

    public static boolean integratedvillagesIsolateWorkstationPicks = true;

    public static boolean deeperdarkerLeanBreakEvent = true;
    public static boolean deeperdarkerFixSculkJawGuards = true;
    public static boolean deeperdarkerFixSculkJawRepeatBite = true;
    public static boolean deeperdarkerLeanStaffChargeTag = true;
    public static boolean deeperdarkerReuseHeartRandom = true;

    public static boolean goetyhostilityLeanBossMusicTick = true;
    public static boolean goetyhostilityLeanGolemProximityScan = true;
    public static boolean goetyhostilityLeanWildfireDropProbe = true;

    public static boolean goetycataclysmRegisterGolemsOnce = true;
    public static boolean goetycataclysmSkipGolemUnloadSweep = true;
    public static boolean goetycataclysmFixWantLootingCheck = true;
    public static boolean goetycataclysmLeanNecromancerSummonCheck = true;


    public static int cnbCactemFollowElderScanInterval = 10;
    public static int cnbCactemBecomeElderScanInterval = 20;
    public static int cnbCactemTradeScanInterval = 10;
    public static int cnbCactemHealScanInterval = 10;
    public static int cnbSporelingConvertScanInterval = 10;
    public static boolean cnbSkipClientAnimDataWrites = true;

    public static boolean mobgrindingutilsFastEnderInhibitorScan = true;
    public static boolean mobgrindingutilsLeanFanBroadcast = true;
    public static boolean mobgrindingutilsCacheChickenSwellModel = true;
    public static boolean mobgrindingutilsLeanChickenTag = true;

    public static boolean transmogIdentityAppearanceCache = true;

    public static boolean ironsspellbooksLeanCurioEquipCheck = true;
    public static boolean ironsspellbooksClearStaleSyncedData = true;
    public static boolean ironsspellbooksReuseArmorModelLocations = true;

    public static boolean hostilenetworksCacheModelHolder = true;
    public static boolean hostilenetworksSkipBrokenModelOnKill = true;
    public static boolean hostilenetworksLeanEntityCache = true;

    public static boolean extrahnnFixSharedBaseDrop = true;
    public static boolean extrahnnCacheStoredModels = true;
    public static int extrahnnRenderedModelCap = 4;

    public static boolean sanguinenetworksThrottleSync = true;
    public static boolean sanguinenetworksCacheTickStats = true;
    public static boolean sanguinenetworksSkipClientRerender = true;

    public static boolean l2archeryCacheBowUpgrades = true;
    public static boolean l2archeryCacheArrowTexture = true;
    public static boolean l2archerySkipIdleBowFov = true;
    public static boolean l2archeryCacheBowInfoText = true;

    public static boolean l2backpackLeanBagCount = true;
    public static boolean l2backpackLeanBagTagRead = true;
    public static boolean l2backpackCacheBackLayerScan = true;

    public static boolean l2libraryLeanEffectIconScan = true;
    public static boolean l2libraryFixStopTrackingSync = true;
    public static boolean l2libraryCacheTrackedEffects = true;
    public static boolean l2libraryLeanCapabilityResolve = true;
    public static boolean l2librarySkipEmptyConditionalTick = true;

    public static boolean l2complementsLeanAttackChecks = true;
    public static boolean l2complementsLeanEnchantmentLookup = true;
    public static boolean l2complementsSkipUnrelatedTooltips = true;
    public static boolean l2complementsFixBreakerSetRace = true;

    public static boolean blessfulledFixGeckolibHurtOverlay = true;
    public static boolean blessfulledSkipInvisibleHurtOverlay = true;
    public static boolean blessfulledSkipIdleSwingSound = true;
    public static boolean blessfulledBatchPopupFlush = true;

    public static boolean tomeofbloodFixMimicAugmentIndex = true;
    public static boolean tomeofbloodCacheLivingUpgradeUuids = true;
    public static boolean tomeofbloodSilenceServerStartLog = true;

    public static boolean betterspellcastingExpireQueuedSpell = true;
    public static int betterspellcastingQueuedSpellWindow = 40;
    public static boolean betterspellcastingSkipRedundantSwingPacket = true;

    public static boolean arsadditionsSkipStowedCharmTick = true;
    public static boolean arsadditionsCacheRuinedPortalScan = true;
    public static int arsadditionsMagelightParticleDistance = 32;

    public static boolean duplicationlessLazyEntityTracker = true;

    public static boolean fluidiumCacheClaimLookups = true;
    public static boolean fluidiumRefreshDepartedDimension = true;

    public static int corpseIdleScanInterval = 20;
    public static int corpseDeathSweepInterval = 300;

    public static boolean storagedrawersCacheCountLabels = true;
    public static boolean storagedrawersNarrowCountSyncRadius = true;
    public static boolean skyarenaLeanSpawnScan = true;
    public static int skyarenaSpawnScanCacheTicks = 20;
    public static boolean skyarenaPruneAltarPlayerMaps = true;
    public static boolean simplyswordsoverhaulRestoreDashStateOnLogout = true;
    public static boolean simplyswordsoverhaulResetSchedulerOnServerStop = true;
    public static boolean simplyswordsoverhaulLeanMoltenEdgeBuffs = true;

    public static boolean puffishattributesSkipEmptyModifiers = true;

    public static boolean toomanyglyphsLeanChainSearch = true;
    public static int toomanyglyphsRayParticleBudget = 1024;

    public static boolean tactBatchCompendiumUnlockSave = true;
    public static boolean tactClampSubterranodonMeter = true;

    public static boolean dummmmmmySkipUnusedDamageNumbers = true;

    public static boolean sophisticatedbackpacksSkipEntityDataChecks = true;
    public static int dummmmmmyScarecrowScanInterval = 10;
    public static boolean dummmmmmyTolerateUnregisteredDamageTypes = true;
    public static boolean dummmmmmyBatchDamageNumberFlush = true;

    public static boolean refinedmodSkipClientWaveTerrain = true;
    public static boolean refinedmodLeanWaveTerrainScan = true;
    public static boolean refinedmodDisableWaveTerraforming = false;
    public static boolean refinedmodClampHuntersMarkBonus = true;
    public static boolean refinedmodDiscardOwnerlessStormBlade = true;
    public static int refinedmodHuntersMarkMapCap = 512;

    public static boolean farmersdelightLeanBasketScan = true;
    public static boolean farmersdelightSkipNoopItemSync = true;
    public static boolean farmersdelightSkipEmptyStoveWork = true;
    public static boolean farmersdelightSkipClientTemptGoals = true;
    public static boolean farmersdelightLeanTemptGoalPriority = true;
    public static boolean farmersdelightCacheOverlayLookup = true;

    public static boolean netherexpCacheAntidoteEffect = true;
    public static boolean netherexpLeanSanctumCompassTick = true;
    public static boolean netherexpLeanSanctumCompassTooltip = true;
    public static boolean netherexpLeanCandlePlayerScan = true;
    public static boolean netherexpThrottleCandleEffectRefresh = true;

    public static boolean powahSkipIdleEnergyPush = true;
    public static boolean powahLeanContainerCharge = true;
    public static boolean powahSkipIdlePlayerCharge = true;
    public static boolean powahSkipNoopItemEnergyWrites = true;

    public static boolean arsnspellsLeanManaBarOverlayGate = true;
    public static boolean arsnspellsLeanSourceJarTick = true;
    public static boolean arsnspellsLeanResonanceTick = true;
    public static boolean arsnspellsCarryCooldownsThroughClone = true;

    public static boolean modularroutersFastExtruderSideCheck = true;
    public static boolean modularroutersCacheTargetHandlerLookup = true;
    public static boolean modularroutersClampVacuumRegulator = true;
    public static boolean modularroutersSkipEmptyBeamTick = true;

    public static boolean lionfishapiLeanFluidCollision = true;
    public static boolean lionfishapiSkipIdleFluidRenderEvent = true;
    public static boolean lionfishapiCacheModelDescendants = true;
    public static boolean lionfishapiFastModelRender = true;
    public static boolean lionfishapiReuseBoxRotations = true;
    public static boolean lionfishapiCacheModelParts = true;
    public static boolean lionfishapiLeanModelAnimator = true;
    public static boolean lionfishapiLeanKeyframeAnimation = true;

    public static boolean tomeofwondersSafeSquillSchoolWorldgen = true;
    public static boolean tomeofwondersServerOnlyWhirligigPower = true;
    public static int tomeofwondersBaitfishSchoolCap = 24;

    public static boolean bowenchantsDrawSpeedBowsOnly = true;
    public static boolean bowenchantsStrictEnhancedPower = true;

    public static boolean createadditionFixAmbientSoundToggle = true;
    public static boolean createadditionSoundscapeTickOnce = true;
    public static boolean createadditionLeanHeldWireCheck = true;

    public static boolean snufflesServerSideFluffRegrow = true;
    public static boolean snufflesLeanCarpetTouchCheck = true;
    public static boolean snufflesCacheModelParts = true;

    public static boolean mekaweaponsGunClientOnlySound = true;
    public static boolean mekaweaponsGunServerOnlyLaser = true;
    public static boolean mekaweaponsTanaSweepNeedsFullSwing = true;
    public static boolean mekaweaponsBowOffhandArrowStats = true;

    public static boolean dungeonsdelightPerPlayerTenacityInterval = true;
    public static boolean dungeonsdelightLeanMonsterEffectSwap = true;
    public static boolean dungeonsdelightLeanYamAura = true;
    public static boolean dungeonsdelightNoDuplicateZombieAdd = true;
    public static boolean dungeonsdelightSharedFeralBiteRandom = true;
    public static boolean dungeonsdelightSkipInvisibleRushOverlay = true;

    public static boolean chimesSkipClientPhantomScan = true;
    public static int chimesPhantomScanInterval = 4;

    public static boolean sliceanddiceSkipWetAirWithoutSprinklers = true;
    public static boolean sliceanddiceSkipClientWetAirExtinguish = true;
    public static boolean sliceanddiceWetAirExtinguishOnlyBurning = true;

    public static boolean projectiledamageSkipAppliedWeaponModifiers = true;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        define(builder);
        SPEC = builder.build();
    }

    private CoOConfig() {
    }

    @FunctionalInterface
    private interface BoolSink {
        void accept(boolean value);
    }

    private static ModConfigSpec.BooleanValue gate(ModConfigSpec.BooleanValue value, BoolSink sink) {
        BAKERS.add(() -> sink.accept(masterEnabled && value.get()));
        return value;
    }

    private static void gate(ModConfigSpec.IntValue value, int disabled, IntConsumer sink) {
        BAKERS.add(() -> sink.accept(masterEnabled ? value.get() : disabled));
    }

    private static void gate(ModConfigSpec.DoubleValue value, double disabled, DoubleConsumer sink) {
        BAKERS.add(() -> sink.accept(masterEnabled ? value.get() : disabled));
    }

    private static void plain(ModConfigSpec.BooleanValue value, BoolSink sink) {
        BAKERS.add(() -> sink.accept(value.get()));
    }

    private static void plain(ModConfigSpec.IntValue value, IntConsumer sink) {
        BAKERS.add(() -> sink.accept(value.get()));
    }

    private static void plain(ModConfigSpec.DoubleValue value, DoubleConsumer sink) {
        BAKERS.add(() -> sink.accept(value.get()));
    }

    private static void define(ModConfigSpec.Builder builder) {
        builder.comment("Master switch for every patch in this mod. Useful for A/B testing.").push("general");
        ModConfigSpec.BooleanValue master = builder.define("enabled", true);
        BAKERS.add(() -> masterEnabled = master.get());
        builder.pop();

        builder.comment("EMI patches.").push("emi");
        gate(builder
                .comment("Clear EMI's recipe screen back and forward history when you leave a world. Client.")
                .define("releaseHistoryOnLeave", true), v -> emiReleaseHistoryOnLeave = v);
        gate(builder
                .comment("Make EMI Loot read the loot tables again after LootJS has changed them, so its loot pages show the drops LootJS added or removed instead of the stock ones.")
                .define("emiLootShowLootJsChanges", true), v -> emiLootReparseAfterLootJs = v);
        builder.pop();

        builder.comment("Dynamic Crosshair patches (client).").push("dynamiccrosshair");
        gate(builder.comment("Skip the plain half of the crosshair (a screen-sized framebuffer cleared and drawn every frame) when the crosshair has nothing in it.")
                .define("skipEmptyHalf", true), v -> dynamiccrosshairSkipEmptyHalf = v);
        builder.pop();

        builder.comment("Celestisynth patches.").push("celestisynth");
        gate(builder.comment("Answer its invisibility check without creating its data on every entity asked, and without the extra objects. Same answers.")
                .define("leanInvisibility", true), v -> celestisynthLeanInvisibility = v);
        builder.pop();

        builder.comment("Curios API patches.").push("curios");
        gate(builder.comment("Build the cache key of an item's default stack once instead of on every curio search by item.")
                .define("cacheItemKeys", true), v -> curiosCacheItemKeys = v);
        gate(builder
                .comment("Skip the per-tick curios handler for entity types that have no curio slots at all.")
                .define("skipSlotlessEntities", true), v -> curiosSkipSlotlessEntities = v);
        gate(builder
                .comment("Skip the client-side curios tick for non-player entities.")
                .define("skipClientTickOnNonPlayers", true), v -> curiosSkipClientTickOnNonPlayers = v);
        gate(builder
                .comment("Never attach the Curios render layer to non-player entity renderers.")
                .define("skipNonPlayerRenderLayer", true), v -> curiosSkipNonPlayerRenderLayer = v);
        gate(builder
                .comment("Cache the per-entity curio slot lookup on the entity itself.")
                .define("cacheEntitySlotLookup", true), v -> curiosCacheEntitySlotLookup = v);
        gate(builder
                .comment("Answer 'this entity is not wearing that item' from a per-tick set instead of a full curios inventory walk.")
                .define("fastEquippedItemMiss", true), v -> curiosFastEquippedItemMiss = v);
        gate(builder
                .comment("Answer ICuriosItemHandler#findFirstCurio(Item) from the same per-tick set instead of walking every slot handler.")
                .define("fastFindFirstMiss", true), v -> curiosFastFindFirstMiss = v);
        gate(builder
                .comment("Hand out one reusable unmodifiable view of an entity's curio slot map instead of wrapping the map again on every single call.")
                .define("reuseCurioMapView", true), v -> curiosReuseCurioMapView = v);
        gate(builder
                .comment("Stop Curios from throwing away extra slots that a different slot type is providing, and stop the per tick scan that goes with it. Server.")
                .define("reconcileCachedSlotModifiers", true), v -> curiosReconcileCachedSlotModifiers = v);
        gate(builder
                .comment("Make the two caches Curios keys by slot name safe to touch from two threads.")
                .define("threadSafeCaches", true), v -> curiosThreadSafeCaches = v);
        gate(builder
                .comment("Answer other mods' capability questions on living entities without looking up the entity's curio slots first. Turn it off for stock behaviour.")
                .define("skipForeignCapabilityLookup", true), v -> curiosSkipForeignCapabilityLookup = v);
        builder.pop();

        builder.comment("Artifacts patches.").push("artifacts");
        gate(builder
                .comment("Skip the client-side Artifacts living tick for non-player entities.")
                .define("skipClientTickOnNonPlayers", true), v -> artifactsSkipClientTickOnNonPlayers = v);
        gate(builder
                .comment("Skip the kitty slippers curios scan when the entity has no last-hurt-by mob.")
                .define("fastPathKittySlippers", true), v -> artifactsFastPathKittySlippers = v);
        gate(builder
                .comment("Skip the charm of sinking curios scan when the umbrella glide check cannot pass anyway.")
                .define("fastPathUmbrella", true), v -> artifactsFastPathUmbrella = v);
        builder.pop();

        builder.comment("Caelus patches.").push("caelus");
        gate(builder
                .comment("Skip the flight attribute lookup for non-player entities that are not already fall-flying.")
                .define("skipGroundedNonPlayers", true), v -> caelusSkipGroundedNonPlayers = v);
        builder.pop();

        builder.comment("Better Combat patches.").push("bettercombat");
        gate(builder
                .comment("Cache WeaponRegistry#getAttributes per item. Stock does a registry reverse lookup plus a map get on every Player#getItemBySlot call, twice.")
                .define("cacheWeaponAttributes", true), v -> bettercombatCacheWeaponAttributes = v);
        gate(builder
                .comment("Run Better Combat's two-handed offhand check only when the offhand slot is asked for.")
                .define("offhandOnlyTwoHandedCheck", true), v -> bettercombatOffhandOnlyTwoHandedCheck = v);
        builder.pop();

        builder.comment("Citadel patches.").push("citadel");
        gate(builder.comment("Citadel merges its surface rules into the overworld's for every chunk and looks the result up by hashing the whole rule tree under a shared lock. Look it up by identity first. Same rules. Server, world generation.")
                .define("identityMergedRules", true), v -> citadelIdentityMergedRules = v);
        gate(builder.comment("Surface rules registered with Citadel (Alex's Caves' cave biomes) are each a biome test that every block of every chunk runs through. Look the block's biome up once and run only that biome's rules, then the overworld's. Same blocks. Server.")
                .define("biomeDispatchSurfaceRules", true), v -> citadelBiomeDispatchSurfaceRules = v);
        gate(builder
                .comment("Draw Citadel model boxes (Alex's Mobs, Alex's Caves and every other Citadel model) through Embeddium's bulk vertex writer, the same path Embeddium gives vanilla models.")
                .define("fastModelRender", true), v -> citadelFastModelRender = v);
        gate(builder
                .comment("Send Citadel's mob animation updates only to the players that can see the mob, instead of to every player on the server. Server.")
                .define("trackingOnlyBroadcast", true), v -> citadelTrackingOnlyBroadcast = v);
        gate(builder
                .comment("Cap Citadel's pathfinding queue at 256 waiting jobs. Stock lets it grow without limit when many Alex's Mobs and Alex's Caves mobs ask for paths at once, so the paths that finally arrive are minutes old. Server.")
                .define("boundedPathQueue", true), v -> citadelBoundedPathQueue = v);
        gate(builder.comment("Citadel posts an event through the whole event bus every time the chunk builder asks which render layer a fluid goes in, once per water block meshed. Client.")
                .define("skipNonLavaFluidRenderEvent", true), v -> citadelSkipNonLavaFluidRenderEvent = v);
        builder.pop();

        builder.comment("Qliphoth Awakening patches.").push("fdbosses");
        gate(builder
                .comment("Skip the arena protection sweep while no boss spawner is loaded. Qliphoth Awakening listens to every block break, every block placement and every explosion on the server, and the first thing each of those listeners does is ask the world for every boss spawner in a 200 block cube. Server.")
                .define("skipArenaProtectionScan", true), v -> fdbossesSkipArenaProtectionScan = v);
        gate(builder
                .comment("Skip the Chesed kinetic field collision query while no kinetic field is loaded.")
                .define("skipKineticFieldCollision", true), v -> fdbossesSkipKineticFieldCollision = v);
        gate(builder
                .comment("Skip the hellscape sky scan while no boss spawner is loaded on the client. Client.")
                .define("skipHellscapeSkyScan", true), v -> fdbossesSkipHellscapeSkyScan = v);
        gate(builder
                .comment("Only run the client half of the Phase Sphere tick for your own player. Client.")
                .define("localOnlyPhaseSphereTick", true), v -> fdbossesLocalOnlyPhaseSphereTick = v);
        builder.pop();

        builder.comment("Wither Reincarnated patches.").push("witherreincarnated");
        gate(builder
                .comment("While no Wither is loaded, skip the box search every mob runs to look for a Wither to flee from, and the client's scans of every entity for Wither music and for the Wither glow it draws every frame.")
                .define("skipIdleWitherScans", true), v -> witherreincarnatedSkipIdleWitherScans = v);
        builder.pop();

        builder.comment("Create patches.").push("create");
        gate(
         builder.comment("Free each contraption's client render world when the contraption goes away. Client.")
            .define("releaseContraptionRenderLevels", true),
         v -> createReleaseContraptionRenderLevels = v
      );
        gate(
         builder.comment("Skip the behaviours of a Create block that have nothing to tick. Every tick every Create machine, shaft and cog walks all of its behaviours and calls their tick, and for most behaviours that tick only counts down a timer that leads to nothing because they never react to it.")
            .define("skipIdleBehaviourTicks", true),
         v -> createSkipIdleBehaviourTicks = v
      );
        gate(
         builder.comment("Create works out its wood cutting recipes by checking every item in the game against a few patterns, on the main thread, every time a world is opened.")
            .define("cacheRuntimeData", true),
         v -> createCacheRuntimeData = v
      );
        gate(builder
                .comment("Read each block position at most once per big outline pick. Stock tests a 3x3x3 neighbourhood at every raycast step, so neighbouring steps re-read the same positions.")
                .define("dedupeBigOutlineProbes", true), v -> createDedupeBigOutlineProbes = v);
        gate(builder
                .comment("Shortest gap, in milliseconds, between Create's big outline raycasts. Create casts a fresh ray from your eye to your reach limit on every frame drawn, so above a hundred frames a second it casts far more often than the outline can visibly change. Skipped frames keep the previous target, which also feeds block breaking and placing, so a value here is how stale that target may get. Vanilla only recalculates it every 50. 0 casts on every frame.")
                .defineInRange("bigOutlinePickInterval", 5, 0, 50), 0, v -> createBigOutlinePickInterval = v);
        gate(builder
                .comment("Build the collision boxes of Create contraptions and trains in one pass. Turn it off for stock behaviour.")
                .define("singlePassContraptionCollision", true), v -> createSinglePassContraptionCollision = v);
        builder.pop();

        builder.comment("XaeroLib patches.").push("xaerolib");
        gate(builder
                .comment("Remember Xaero's effective config values for the rest of the frame on the render thread. Client.")
                .define("frameConfigMemo", true), v -> xaerolibFrameConfigMemo = v);
        gate(
         builder.comment("Keep the map colour Xaero's minimap and world map work out for each block texture in a small file and reuse it next time.")
            .define("persistBlockColors", true),
         v -> xaerolibPersistBlockColors = v
      );
        gate(builder
                .comment("Resolve the active config profile once per client tick instead of on every single config read.")
                .define("cacheConfigProfile", true), v -> xaerolibCacheConfigProfile = v);
        gate(builder
                .comment("Answer the server-enforcement check once per client tick. Stock runs a second full config read inside every config read.")
                .define("cacheEnforcementCheck", true), v -> xaerolibCacheEnforcementCheck = v);
        builder.pop();

        builder.comment("Xaero's World Map patches.").push("xaeroworldmap");
        gate(
         builder.comment("Give new map tiles a shared empty height table and make each tile its own copy only when a height is first written.")
            .define("lazyTileHeights", true),
         v -> xaeroworldmapLazyTileHeights = v
      );
        gate(
         builder.comment("Skip the world map's texture upload benchmark. For the first few hundred map texture uploads of every launch, of each of seven kinds, Xaero's World Map waits for the graphics card to finish all queued work twice per upload just to time it, and the timings are only ever shown in a debug line. Client.")
            .define("skipUploadBenchmark", true),
         v -> xaeroworldmapSkipUploadBenchmark = v
      );
        gate(
         builder.comment("Mark a map region's other cave layers as outdated once per frame instead of once for every chunk written into it. Client.")
            .define("markLayersOnce", true),
         v -> xaeroworldmapMarkLayersOnce = v
      );
        gate(builder
                .comment("Milliseconds between the map limiter's free VRAM query, which stock fires a blocking glGetIntegerv for on every single frame. 0 restores the stock every frame behaviour. Client.")
                .defineInRange("vramPollInterval", 500, 0, 60000), 0, v -> xaeroworldmapVramPollInterval = v);
        gate(builder
                .comment("Run the map tile upload pass at most this often in milliseconds instead of once per rendered frame, so its per frame time budget stops scaling with framerate. The world map screen is never throttled. 0 disables.")
                .defineInRange("renderProcessInterval", 4, 0, 200), 0, v -> xaeroworldmapRenderProcessInterval = v);
        gate(builder
                .comment("Wait out the world map screen's frame budget by parking instead of spinning.")
                .define("idleMapFrameWait", true), v -> xaeroworldmapIdleMapFrameWait = v);
        gate(builder
                .comment("Microseconds of the world map frame budget still spent spinning, so the wait ends on time even though the operating system wakes a parked thread late. Raise it if the map screen feels choppier than before, lower it to give the core back sooner.")
                .defineInRange("mapFrameSpinTail", 200, 0, 1600), 1600, v -> xaeroworldmapMapFrameSpinTail = v);
        gate(builder
                .comment("Microseconds of upload headroom the map assumes a saturated frame still has. Stock hardcodes 3000 and spends a quarter of it uploading region textures every frame, so at 200fps the map takes 750us of a 5ms frame. The floor only applies once the frame has no time left, so lowering it changes nothing at 60fps. The world map screen always uses the stock value. 3000 restores stock.")
                .defineInRange("uploadHeadroomMicros", 1000, 100, 3000), 3000, v -> xaeroworldmapUploadHeadroomMicros = v);
        gate(builder
                .comment("Discard the old contents of a region texture's pixel buffer before mapping it for writing.")
                .define("orphanUploadPbo", true), v -> xaeroworldmapOrphanUploadPbo = v);
        gate(builder
                .comment("Open Xaero's World Map reflected fields once instead of paying the access check on every read.")
                .define("openReflectedFields", true), v -> xaeroworldmapOpenReflectedFields = v);
        gate(builder.comment("A block change, a light update or a chunk loading or unloading made the map redraw that chunk and all eight around it on the render thread. Client.")
                .define("markOnlyChangedChunk", true), v -> xaeroworldmapMarkOnlyChangedChunk = v);
        gate(builder.comment("Every chunk that changes made the map work out the colour of all 4096 pixels of its 4x4 chunk square again on the render thread. A square that keeps changing is redrawn at most this often, in milliseconds, so freshly explored land can take that long to show up. 0 redraws on every change like stock. Client.")
                .defineInRange("tileRefreshMillis", 1500, 0, 10000), 0, v -> xaeroworldmapTileRefreshMillis = v);
        gate(builder.comment("How many already mapped chunks the map writer may walk past per millisecond. Stock keeps walking through every loaded chunk until it finds one to update or has used its share of the frame, so with a large loaded area it always takes that share, even standing still. 0 keeps stock. Ignored while the world map screen is open. Client.")
                .defineInRange("skippedChunksPerMilli", 16, 0, 10000), 0, v -> xaeroworldmapSkippedChunksPerMilli = v);
        gate(builder.comment("Only write chunks inside your render distance into the world map. In singleplayer Xaero maps everything the game keeps loaded, so with far terrain mods (CheapRD and the like) the writer walks a much bigger area. Client.")
                .define("writeWithinRenderDistance", true), v -> xaeroworldmapWriteWithinRenderDistance = v);
        builder.pop();

        builder.comment("FancyMenu patches.").push("fancymenu");
        gate(builder
                .comment("Seconds between seamless world loading screenshots. FancyMenu reads back the whole framebuffer each time, which stalls the render thread. Stock behaviour is 1.")
                .defineInRange("seamlessCaptureInterval", 30, 1, 600), 1, v -> fancymenuSeamlessCaptureInterval = v);
        gate(builder
                .comment("Skip FancyMenu's ThreadLocal render scale write when the value is unchanged. Stock writes it on every PoseStack push, pop and scale.")
                .define("skipRedundantScaleWrites", true), v -> fancymenuSkipRedundantScaleWrites = v);
        gate(builder
                .comment("Hold FancyMenu's render scale, translation and rotation in plain fields for the render thread instead of in ThreadLocals. Client.")
                .define("pinRenderStateToRenderThread", true), v -> fancymenuPinRenderStateToRenderThread = v);
        gate(builder
                .comment("Remember which screen identifier belongs to which screen instead of working it out again on every render call. Client.")
                .define("cacheScreenIdentifiers", true), v -> fancymenuCacheScreenIdentifiers = v);
        gate(builder
                .comment("Remember whether a screen class is on FancyMenu's blacklist instead of running every blacklist rule against its name on each render call. Client.")
                .define("cacheScreenBlacklist", true), v -> fancymenuCacheScreenBlacklist = v);
        gate(builder
                .comment("Seconds between FancyMenu's internet availability probes, an HTTPS request to docs.fancymenu.net that the mod makes every 20 seconds. 0 keeps the stock interval. Client.")
                .defineInRange("internetProbeSeconds", 600, 0, 86400), 0, v -> fancymenuInternetProbeSeconds = v);
        gate(builder
                .comment("Remember where a local image, text or video path of a menu layout points once it has been checked, instead of asking the disk for its real path again every time a menu opens. Client.")
                .define("memoLocalSources", true), v -> fancymenuMemoLocalSources = v);
        gate(builder
                .comment("Only track the pose stack for FancyMenu while a screen is open.")
                .define("trackPoseStackOnlyInScreens", true), v -> fancymenuTrackPoseStackOnlyInScreens = v);
        builder.pop();

        builder.comment("Entity Model Features patches.").push("emf");
        gate(
         builder.comment("Compile the handful of regular expressions EMF checks every animation variable against once instead of on every check, and walk animation text with a plain character loop instead of a stream, while models load.")
            .define("compiledPatterns", true),
         v -> emfCompiledPatterns = v
      );
        gate(
         builder.comment("Answer the misses of the model file existence check from the list EMF already made. Client.")
            .define("indexedResourceExists", true),
         v -> emfIndexedResourceExists = v
      );
        gate(
         builder.comment("Keep each compiled animation class EMF makes and hand the same class back whenever a model with the same animations is built again. Client.")
            .define("reuseCompiledAnimations", true),
         v -> emfReuseCompiledAnimations = v
      );
        gate(builder
                .comment("Stop the anger time map growing one entry per neutral mob ever rendered.")
                .define("dropZeroAngerEntries", true), v -> emfDropZeroAngerEntries = v);
        gate(builder
                .comment("Remember each nbt() animation result per entity for one client tick instead of serialising the whole entity to NBT and regex matching it on every frame. Client.")
                .define("cacheNbtPerTick", true), v -> emfCacheNbtPerTick = v);
        gate(builder
                .comment("Cache block entity type names instead of looking them up on every frame.")
                .define("cacheBlockEntityTypeName", true), v -> emfCacheBlockEntityTypeName = v);
        gate(builder
                .comment("Stop the animation expression parser throwing a stack trace for every variable name it reads. Client.")
                .define("parseTokensWithoutExceptions", true), v -> emfParseTokensWithoutExceptions = v);
        builder.pop();

        builder.comment("Better FPS Dist patches.").push("betterfpsdist");
        gate(builder
                .comment("Open Sodium's video settings (or Reese's Sodium Options) instead of the vanilla Video Settings screen that Better FPS Dist opens when Sodium is installed. Client.")
                .define("sodiumVideoScreen", true), v -> betterFpsDistSodiumVideoScreen = v);
        builder.pop();

        builder.comment("Snow! Real Magic! patches.").push("snowrealmagic");
        gate(builder
                .comment("With Better Combat, swing through grass and plants covered by Snow! Real Magic! snow like through normal plants, instead of the swing stopping at them. Client.")
                .define("betterCombatSwingThrough", true), v -> snowRealMagicBetterCombatSwingThrough = v);
        builder.pop();

        builder.comment("ServerCore patches.").push("servercore");
        gate(builder
                .comment("Keep resending a chunk's block changes until they actually reach players.")
                .define("broadcastRetry", true), v -> servercoreBroadcastRetry = v);
        builder.pop();

        builder.comment("Lootr patches.").push("lootr");
        gate(builder
                .comment("Skip Lootr's per-server-tick container conversion pass while its queues are empty.")
                .define("skipIdleTileTicker", true), v -> lootrSkipIdleTileTicker = v);
        gate(builder
                .comment("Keep Lootr waiting on a chunk the server still holds (generated but not fully loaded yet), and give other chunks a few seconds, before it gives up on their loot chests.")
                .define("keepFreshChunks", true), v -> lootrKeepFreshChunks = v);
        builder.pop();

        builder.comment("Xaero's Minimap patches.").push("xaerominimap");
        gate(
         builder.comment("Rebuild the radar entity lists right after the frame that holds the client tick instead of inside the tick. Client.")
            .define("deferRadarUpdate", true),
         v -> xaeroMinimapDeferRadarUpdate = v
      );
        gate(
         builder.comment("Skip the radar entity lists while the minimap is hidden and no screen is open. Client.")
            .define("skipHiddenRadar", true),
         v -> xaeroMinimapSkipHiddenRadar = v
      );
        gate(builder
                .comment("Maximum times per second the minimap redraws its map contents. Anything below the client frame rate leaves a visibly stale minimap, so this is off by default. 0 restores the stock every frame behaviour. Client.")
                .defineInRange("renderFpsCap", 0, 0, 260), 0, v -> xaeroMinimapRenderFpsCap = v);
        builder.pop();

        builder.comment("Xaero's + Waystones compatibility patches.").push("w2w2");
        gate(builder
                .comment("Collapse the waypoint file writes this mod does when waystone data arrives.")
                .define("deferWaypointSave", true), v -> w2w2DeferWaypointSave = v);
        builder.pop();

        builder.comment("Oh The Biomes We've Gone patches.").push("biomeswevegone");
        gate(builder
                .comment("Skip the Crag Gardens and Basalt Barrera terrain passes in chunks where neither biome can show up.")
                .define("skipForeignChunkTerrain", true), v -> biomeswevegoneSkipForeignChunkTerrain = v);
        builder.pop();

        builder.comment("Biolith patches.").push("biolith");
        gate(builder
                .comment("Re-tag the biome source with its dimension after another mod swaps it.")
                .define("restampSwappedBiomeSource", true), v -> biolithRestampSwappedBiomeSource = v);
        gate(builder
                .comment("Hand Biolith the registries at the start of WorldStem instead of the end.")
                .define("earlyRegistryCapture", true), v -> biolithEarlyRegistryCapture = v);
        gate(builder
                .comment("Return Biolith's cached biome list without entering its lock. Biolith synchronizes on the biome source on every single biome lookup, and world generation runs those lookups on several threads at once.")
                .define("reuseBiomeEntries", true), v -> biolithReuseBiomeEntries = v);
        gate(builder
                .comment("Run Biolith's biome search (best and second-best biome for every lookup) over a flat copy of the biome tree. Same order, same pruning, same answers, without the objects Biolith creates on every lookup. Each tree is checked against Biolith's own search before it is used.")
                .define("flatSearch", true), v -> biolithFlatSearch = v);
        builder.pop();

        builder.comment("Simply Swords patches.").push("simplyswords");
        gate(builder
                .comment("Skip the every-tick search for an active Hivemind swarm (a walk over every entity in the level) when the level has none of Simply Swords' bees.")
                .define("skipSwarmScanWithoutBees", true), v -> simplyswordsSkipSwarmScanWithoutBees = v);
        builder.pop();

        builder.comment("Soulslike Weaponry patches.").push("soulsweapons");
        gate(builder.comment("Read the Chungus despawn timer that is checked on every entity every tick without creating and saving a data tag on every entity. Server.")
                .define("leanDespawnTimer", true), v -> soulsweaponsLeanDespawnTimer = v);
        gate(builder.comment("Send the posture, target posture and frost bars to players only when they change (and every five seconds), instead of every tick. Server.")
                .define("sendBarsOnChange", true), v -> soulsweaponsSendBarsOnChange = v);
        gate(builder.comment("Skip the posture, bleed and frost tick for mobs that have none of the three, on ticks where it can't do anything.")
                .define("skipIdleBuildupTick", true), v -> soulsweaponsSkipIdleBuildupTick = v);
        builder.pop();

        builder.comment("YUNG's API patches.").push("yungsapi");
        gate(builder
                .comment("Work out each structure piece's padded box for YUNG's terrain adaptation once per chunk instead of again for every density sample, and skip the work in chunks with no YUNG pieces nearby. Same terrain. Server.")
                .define("cacheBeardifierBoxes", true), v -> yungsapiCacheBeardifierBoxes = v);
        builder.pop();

        builder.comment("FDLib patches.").push("fdlib");
        gate(builder
                .comment("Sweep finished music sources on the sound thread a few times a second, instead of asking OpenAL about every one of them on the render thread every frame.")
                .define("sweepSourcesOnSoundThread", true), v -> fdlibSweepSourcesOnSoundThread = v);
        builder.pop();

        builder.comment("Hedge's Bestiary patches.").push("hedgesbestiary");
        gate(builder
                .comment("Stop every Hedge's Bestiary egg from resending itself to the client on every tick of its hatch countdown (a block update, a block entity packet and a chunk section rebuild on the client, twenty times a second per egg, for data the client never reads). Only the chunk is marked for saving now; the cracking stages still show, since those go through the block state.")
                .define("skipEggBlockSync", true), v -> hedgesbestiarySkipEggBlockSync = v);
        gate(builder
                .comment("Fix the Dawn Dove and Zappet rebuilding their navigator, move control and look control on every tick until their first flight. They get the navigator that matches whether they fly, as they already do after a landing.")
                .define("fixFlyerNavigationLoop", true), v -> hedgesbestiaryFixFlyerNavigationLoop = v);
        gate(builder
                .comment("Check whether a mob can be tempted at all before searching for a player holding its food. The tempt goal searched first and only then checked whether breeding needs the mob tamed, throwing the search away for every wild one. Same answers.")
                .define("temptCheckTameFirst", true), v -> hedgesbestiaryTemptCheckTameFirst = v);
        gate(builder
                .comment("Build the Zappet's zap beam render type once per texture instead of on every frame the beam is drawn. Client.")
                .define("cacheBeamRenderType", true), v -> hedgesbestiaryCacheBeamRenderType = v);
        gate(builder
                .comment("Ticks between the Tearacuda's searches for predators to flee from (every living entity in a twenty block box, every other tick, per Tearacuda, in schools of up to eight). They start fleeing a few ticks later. Goals only run on even ticks, so odd values round down. 2 is stock.")
                .defineInRange("tearacudaFleeScanInterval", 4, 2, 40), 2, v -> hedgesbestiaryTearacudaFleeScanInterval = v);
        gate(builder
                .comment("How many times less often the mod's predators look for prey (every living entity within their follow range, up to sixty blocks for the Dawn Dove). They pick up prey a little later; aggression towards players and responses to being hit are not affected. 1 is stock.")
                .defineInRange("huntingScanSlowdown", 2, 1, 10), 1, v -> hedgesbestiaryHuntingScanSlowdown = v);
        builder.pop();

        builder.comment("Luminous Beasts patches.").push("luminousbeasts");
        gate(builder
                .comment("Skip the size refresh every Luminous Beasts mob does at the end of each base tick (which fires the entity size event and rebuilds the bounding box) when the size would not change. Every other refresh still runs.")
                .define("skipRedundantDimensionRefresh", true), v -> luminousbeastsSkipRedundantDimensionRefresh = v);
        gate(builder
                .comment("Reuse the model, animation and texture locations of the mod's GeckoLib models instead of parsing new ones several times per mob per frame. Client.")
                .define("reuseModelLocations", true), v -> luminousbeastsReuseModelLocations = v);
        gate(builder
                .comment("Turn away every entity that is not a Luminous Beasts mob from the mod's animation sync handler with one cached class check, instead of checking it against all thirty nine of its mob classes every tick on both sides.")
                .define("skipForeignAnimationSync", true), v -> luminousbeastsSkipForeignAnimationSync = v);
        gate(builder
                .comment("Reuse one finished GeckoLib animation per name for the mod's animation controllers instead of building a new one every frame. GeckoLib only reads them, so a shared copy plays the same. Client.")
                .define("shareAnimationBuilds", true), v -> luminousbeastsShareAnimationBuilds = v);
        gate(builder
                .comment("Build the tags the Tree Ents' leaf checks and the boat handler use once, instead of parsing and looking them up on every check. Same tags.")
                .define("cacheProcedureTags", true), v -> luminousbeastsCacheProcedureTags = v);
        builder.pop();

        builder.comment("TerraBlender patches.").push("terrablender");
        gate(builder
                .comment("Cache TerraBlender's per-block namespace lookup for the duration of a biome.")
                .define("cacheNamespaceRule", true), v -> terrablenderCacheNamespaceRule = v);
        gate(builder
                .comment("Give every chunk generation worker its own copy of TerraBlender's region noise cache instead of one cache behind a lock.")
                .define("threadLocalAreaCache", true), v -> terrablenderThreadLocalAreaCache = v);
        gate(builder
                .comment("Build a TerraBlender namespace's surface rules only when a chunk first needs them. Turn it off for stock behaviour.")
                .define("lazyNamespaceRules", true), v -> terrablenderLazyNamespaceRules = v);
        gate(builder
                .comment("Drop repeated layers of TerraBlender's overworld and nether surface rules. Turn it off for stock behaviour.")
                .define("dedupeStackedLayers", true), v -> terrablenderDedupeStackedLayers = v);
        builder.pop();

        builder.comment("Born in Chaos patches.").push("borninchaos");
        gate(builder
                .comment("Let a Corpse Fish in water keep its Dolphin's Grace until it has half run out instead of re-applying a fresh one every tick, which fires the effect events and sends an effect packet to every nearby player each tick.")
                .define("corpseFishEffectRefresh", true), v -> borninchaosCorpseFishEffectRefresh = v);
        gate(builder
                .comment("Bail out of Born in Chaos' held item animation handler before it copies your hands.")
                .define("skipItemAnimationCopies", true), v -> borninchaosSkipItemAnimationCopies = v);
        gate(builder
                .comment("Skip Born in Chaos' entity animation handler for entities that are not its own.")
                .define("skipForeignEntityAnimations", true), v -> borninchaosSkipForeignEntityAnimations = v);
        gate(builder
                .comment("Hand Born in Chaos' mob models the same resource location every time they ask for their model, animation or texture file instead of building and validating a new one on every frame for every mob. Client.")
                .define("reuseModelLocations", true), v -> borninchaosReuseModelLocations = v);
        gate(builder
                .comment("Stop 83 Born in Chaos mobs from resizing themselves once per tick for no reason.")
                .define("skipRedundantDimensionRefresh", true), v -> borninchaosSkipRedundantDimensionRefresh = v);
        gate(builder
                .comment("Narrow the four Born in Chaos minion claim scans to the mod's own entities.")
                .define("narrowMinionScans", true), v -> borninchaosNarrowMinionScans = v);
        builder.pop();

        builder.comment("Cucumber Library patches.").push("cucumber");
        gate(builder
                .comment("Look for a player within sixty four blocks before serialising a block entity, not after.")
                .define("leanTileDispatch", true), v -> cucumberLeanTileDispatch = v);
        gate(builder
                .comment("Ask whether an item has any tags instead of building the full lists, when you are not holding CTRL.")
                .define("leanTagTooltip", true), v -> cucumberLeanTagTooltip = v);
        gate(builder
                .comment("Remember which item a tag resolved to instead of re-reading config/cucumber-tags.json off disk.")
                .define("cacheTagLookup", true), v -> cucumberCacheTagLookup = v);
        builder.pop();

        builder.comment("Patchouli patches.").push("patchouli");
        gate(builder
                .comment("Answer 'is this item one of the guide books' from a per item cache.")
                .define("cacheBookItemLookup", true), v -> patchouliCacheBookItemLookup = v);
        builder.pop();

        builder.comment("FTB Chunks patches.").push("ftbchunks");
        gate(builder
                .comment("Stop building the minimap texture when the minimap is not being shown.")
                .define("skipHiddenMinimapWork", true), v -> ftbchunksSkipHiddenMinimapWork = v);
        gate(builder
                .comment("Copy a map region's five images straight into their pixel arrays instead of making 1.3 million per pixel setRGB calls on the calling thread.")
                .define("fastRegionWrite", true), v -> ftbchunksFastRegionWrite = v);
        gate(builder
                .comment("Reuse the region and its image across the 225 chunk tiles of one minimap rebuild instead of taking the shared map lock for every tile.")
                .define("memoMinimapRegions", true), v -> ftbchunksMemoMinimapRegions = v);
        gate(builder
                .comment("Send the minimap to the GPU in at most four pieces instead of 225 tiny ones, and skip tiles whose picture has not changed. Turn it off for stock behaviour.")
                .define("coalesceMinimapUploads", true), v -> ftbchunksCoalesceMinimapUploads = v);
        gate(builder
                .comment("Stop FTB Chunks recording map data entirely. No chunk is scanned when it arrives from the server, no block change is re-rendered, and nothing new is written to disk.")
                .define("disableMapWriting", false), v -> ftbchunksDisableMapWriting = v);
        gate(builder
                .comment("Stop the FTB XMod Compat integration from putting Waystones icons on the FTB minimap and large map.")
                .define("disableWaystoneIcons", false), v -> ftbchunksDisableWaystoneIcons = v);
        builder.pop();

        builder.comment("Regions Unexplored patches.").push("regionsunexplored");
        gate(builder
                .comment("Remember what the furnace fuel handler decided for an item instead of walking its 1100 branch block comparison chain again.")
                .define("cacheFurnaceBurnTimes", true), v -> regionsunexploredCacheFurnaceBurnTimes = v);
        builder.pop();

        builder.comment("Cable Facades patches.").push("cablefacades");
        gate(builder
                .comment("Answer a facade lookup with a single flag read while no facade has been placed in the loaded world. Client.")
                .define("skipEmptyLookup", true), v -> cablefacadesSkipEmptyLookup = v);
        gate(builder
                .comment("Skip Cable Facades' recursion guard when no facade can exist. Cable Facades hooks six of the hottest block state methods, the shape, collision shape, occlusion shape, light block, skylight and solid render checks, and every call first reads and writes a thread local recursion guard before it even looks for a facade.")
                .define("skipGuardWhenEmpty", true), v -> cablefacadesSkipGuardWhenEmpty = v);
        builder.pop();

        builder.comment("AllTheLeaks patches.").push("alltheleaks");
        gate(
         builder.comment("Skip the full garbage collection AllTheLeaks forces every time a world closes.")
            .define("skipServerStopGc", true),
         v -> alltheleaksSkipServerStopGc = v
      );
        gate(
         builder.comment("Only rebuild All The Leaks' leak summary every five seconds while its debug screen summary is turned on, and right before it writes the summary to the log.")
            .define("lazyLeakSummary", true),
         v -> alltheleaksLazyLeakSummary = v
      );
        gate(builder
                .comment("Skip the full garbage collection AllTheLeaks forces on every second crash report.")
                .define("skipCrashReportGc", true), v -> alltheleaksSkipCrashReportGc = v);
        builder.pop();

        builder.comment("L2 Hostility patches.").push("l2hostility");
        gate(builder
                .comment("Stop re-asking entities that cannot have traits for their trait capability.")
                .define("skipTraitlessCapLookup", true), v -> l2hostilitySkipTraitlessCapLookup = v);
        gate(builder
                .comment("Make L2 Hostility's curio item check do only the work its answer needs. Turn it off for stock behaviour.")
                .define("leanCurioItemCheck", true), v -> l2hostilityLeanCurioItemCheck = v);
        gate(builder
                .comment("Ray trace the player's line of sight to a mob once per game tick for L2Hostility's level and trait name plate, instead of once per mob per frame.")
                .define("namePlateSightPerTick", true), v -> l2hostilityNamePlateSightPerTick = v);
        builder.pop();

        builder.comment("Elysium API patches.").push("elysiumapi");
        gate(builder
                .comment("Answer a repeated climate sample for the same position from a one entry cache.")
                .define("memoClimateSample", true), v -> elysiumapiMemoClimateSample = v);
        gate(builder
                .comment("Remember which Elysium sound transformer applies to each block. Elysium searched its whole transformer registry with a fresh stream every time any block was asked for its sound, which happens constantly while chunks are meshed and entities walk.")
                .define("cacheSoundTransformers", true), v -> elysiumapiCacheSoundTransformers = v);
        builder.pop();

        builder.comment("Balm patches.").push("balm");
        gate(builder
                .comment("Stop rebuilding a block state's toString on every quad request.")
                .define("memoDynamicModelKeys", true), v -> balmMemoDynamicModelKeys = v);
        gate(builder
                .comment("Remember which config file belongs to each Balm config class instead of working it out again on every read. Turn it off for stock behaviour.")
                .define("cacheConfigIdentifier", true), v -> balmCacheConfigIdentifier = v);
        builder.pop();

        builder.comment("Zeta patches. Zeta is Quark's module and event framework.").push("zeta");
        gate(builder
                .comment("Stop allocating an iterator for every block every structure places.")
                .define("leanStructureReplacement", true), v -> zetaLeanStructureReplacement = v);
        gate(builder
                .comment("Build one Zeta event wrapper per dispatch instead of one per listener.")
                .define("shareEventWrappers", true), v -> zetaShareEventWrappers = v);
        builder.pop();

        builder.comment("Dungeon Crawl patches.").push("dungeoncrawl");
        gate(builder
                .comment("Stop asking for a block entity after placing a block that cannot have one.")
                .define("skipBlockEntityProbe", true), v -> dungeoncrawlSkipBlockEntityProbe = v);
        builder.pop();

        builder.comment("L_Ender's Cataclysm patches.").push("cataclysm");
        gate(builder
                .comment("Run the camera shake entity scan once per tick instead of once per frame. Client.")
                .define("cacheShakeScan", true), v -> cataclysmCacheShakeScan = v);
        gate(builder
                .comment("Skip the keyframe pass of Ignis, the Leviathan, the Ancient Remnant, the Ender Guardian and the Amethyst Crab while they are not attacking. Turn it off for stock behaviour.")
                .define("skipIdleAnimate", true), v -> cataclysmSkipIdleAnimate = v);
        gate(builder
                .comment("Stop the Ignis and Ignited Revenant shield layers, and the Harbinger's powered shield, working out the whole boss pose a second time each frame. Turn it off for stock behaviour.")
                .define("reuseLayerPose", true), v -> cataclysmReuseLayerPose = v);
        gate(builder
                .comment("Reset the pose of Scylla, the Maledictus, the Netherite Monstrosity, the Aptrgangr, the Draugrs and the other newer Cataclysm models with a plain loop. Turn it off for stock behaviour.")
                .define("leanPoseReset", true), v -> cataclysmLeanPoseReset = v);
        gate(builder
                .comment("Stop the Maledictus' hand circles creating their texture name twice every frame. Turn it off for stock behaviour.")
                .define("cacheCicleTexture", true), v -> cataclysmCacheCicleTexture = v);
        gate(builder
                .comment("Look up the light under the Leviathan's tongue and the Tidal Claws tentacle once per block instead of once per segment. Turn it off for stock behaviour.")
                .define("cacheTentacleLight", true), v -> cataclysmCacheTentacleLight = v);
        gate(builder
                .comment("Fix a memory leak in Cataclysm's lightning effects. The Boltstrike, the death laser beam, the Maledictus hand lightning and Scylla's anchor and eye sparks remember a lightning effect for every entity they ever drew, and that memory holds on to the entity itself, so every bolt and beam from every fight stays in memory, and after you change worlds it keeps the whole old world loaded too. Turn it off for stock behaviour.")
                .define("pruneLightningRenders", true), v -> cataclysmPruneLightningRenders = v);
        gate(builder
                .comment("Only search for victims on the ticks where Cataclysm's area attacks can actually hurt something. Turn it off for stock behaviour.")
                .define("scanOnlyOnDamageTicks", true), v -> cataclysmScanOnlyOnDamageTicks = v);
        gate(builder
                .comment("Stop the Harbinger's and Prowler's death laser and the baby Leviathan's mini abyss blast searching for mobs along the beam on your client. Turn it off for stock behaviour.")
                .define("skipClientBeamEntityScan", true), v -> cataclysmSkipClientBeamEntityScan = v);
        gate(builder
                .comment("Stop the death laser reading 216 blocks around its impact point every tick looking for an EMP block when there is none nearby. Turn it off for stock behaviour.")
                .define("skipEmpScanWithoutEmp", true), v -> cataclysmSkipEmpScanWithoutEmp = v);
        gate(builder
                .comment("Make the Tidal Claws tentacle compare distances before tracing a line of sight when it picks its next target to chain to. Turn it off for stock behaviour.")
                .define("tentacleDistanceBeforeSight", true), v -> cataclysmTentacleDistanceBeforeSight = v);
        gate(builder
                .comment("Stop every Wither Homing Missile sending an update packet to every nearby player every tick. Turn it off for stock behaviour.")
                .define("unsyncedMissileFuse", true), v -> cataclysmUnsyncedMissileFuse = v);
        gate(builder
                .comment("Fix a small memory leak from the Ancient Remnant's sandstorms. Your client keeps each sandstorm's wind sound in a list and only removes it when the storm runs out of time by itself, so a storm that vanishes early (the boss died, or you walked away) stayed in that list along with the storm and the whole world it was in, even after you left that world. Turn it off for stock behaviour.")
                .define("sandstormSoundCleanup", true), v -> cataclysmSandstormSoundCleanup = v);
        gate(builder
                .comment("Stop every living thing in the game paying for Cataclysm's ability checks every tick. Turn it off for stock behaviour.")
                .define("cacheCapabilities", true), v -> cataclysmCacheCapabilities = v);
        gate(builder
                .comment("Stop Cataclysm building a whole new item renderer every time one of its 3D items is drawn. Client.")
                .define("shareItemRenderer", true), v -> cataclysmShareItemRenderer = v);
        gate(builder
                .comment("Stop every Cataclysm boss sending a stop the music packet to everyone near it twenty times a second. Server.")
                .define("bossMusicOnChange", true), v -> cataclysmBossMusicOnChange = v);
        gate(builder
                .comment("Make Cataclysm's no ores, lakes, geodes, lichen, magma or basalt inside my structures check cheap when there is no Cataclysm structure nearby.")
                .define("fastStructureCheck", true), v -> cataclysmFastStructureCheck = v);
        gate(builder
                .comment("Let vanilla reject a basalt column spot before Cataclysm's structure check runs.")
                .define("basaltPrecheck", true), v -> cataclysmBasaltPrecheck = v);
        gate(builder
                .comment("Stop Cataclysm firing an arm pose event twice per frame for every player, zombie, skeleton and other humanoid on screen. Client.")
                .define("skipIdleArmPoseEvent", true), v -> cataclysmSkipIdleArmPoseEvent = v);
        gate(builder
                .comment("Stop an exception being thrown and caught every time any living entity is loaded. Turn it off for stock behaviour.")
                .define("quietTentacleLoad", true), v -> cataclysmQuietTentacleLoad = v);
        gate(builder
                .comment("Only search for nearby mobs when the Monstrous Helm can actually knock them back.")
                .define("lazyMonstrousHelmScan", true), v -> cataclysmLazyMonstrousHelmScan = v);
        gate(builder
                .comment("Stop Deeplings re-checking their swimming size every tick when nothing changed. Turn it off for stock behaviour.")
                .define("leanDeeplingSwimRefresh", true), v -> cataclysmLeanDeeplingSwimRefresh = v);
        gate(builder
                .comment("Let Deeplings skip their search for a Coralssus to ride when they cannot ride anyway. Turn it off for stock behaviour.")
                .define("deeplingRideCheckFirst", true), v -> cataclysmDeeplingRideCheckFirst = v);
        gate(builder
                .comment("Let the Coral Golem and Coralssus skip a collision test whose answer cannot matter. Turn it off for stock behaviour.")
                .define("swimCheckFirst", true), v -> cataclysmSwimCheckFirst = v);
        gate(builder
                .comment("Make the Netherite Monstrosity's walking block breaking cheaper. While it walks, both the current and the old Monstrosity scan every block around their body every tick it is allowed to break things, creating new positions and looking up a block entity at every spot, even air. Turn it off for stock behaviour.")
                .define("leanMonstrosityBlockBreaking", true), v -> cataclysmLeanMonstrosityBlockBreaking = v);
        gate(builder
                .comment("Make the Leviathan's Dimensional Rift block breaking much cheaper. A rift scans a 31 by 31 by 31 cube, almost 30000 blocks, every tick for its whole 15 second life, reading two blocks, a block entity and creating two positions at every spot. Turn it off for stock behaviour.")
                .define("leanRiftBlockBreaking", true), v -> cataclysmLeanRiftBlockBreaking = v);
        gate(builder
                .comment("Stop the Ancient Remnant and the Clawdian working out where their feet should land on the server. Turn it off for stock behaviour.")
                .define("skipServerLegSolver", true), v -> cataclysmSkipServerLegSolver = v);
        gate(builder
                .comment("Remember which dimension a Cataclysm boss calls home. Every tick an idle boss checks whether it should walk home, and every time it re-parses its saved dimension name and looks the dimension key up again. Turn it off for stock behaviour.")
                .define("cacheHomeDimension", true), v -> cataclysmCacheHomeDimension = v);
        builder.pop();

        builder.comment("EEEAB's Mobs patches.").push("eeeabsmobs");
        gate(builder
                .comment("Run the camera shake entity scan once per tick instead of once per frame. Client.")
                .define("cacheShakeScan", true), v -> eeeabsmobsCacheShakeScan = v);
        builder.pop();

        builder.comment("Legendary Monsters patches.").push("legendarymonsters");
        gate(builder
                .comment("Run the camera shake and dynamic zoom entity scans once per tick instead of once per frame. Client.")
                .define("cacheShakeScan", true), v -> legendarymonstersCacheShakeScan = v);
        gate(builder
                .comment("Ticks between boss music state broadcasts. Every loaded boss with music sends a packet to every player on the server on every tick, so 20 packets per second per boss per player even when nothing changed. A state change is still sent immediately; this only limits the repeats that let players who moved in or out of hearing range resync. 1 restores the stock every tick behaviour.")
                .defineInRange("bossMusicInterval", 10, 1, 200), 1, v -> legendarymonstersBossMusicInterval = v);
        gate(builder
                .comment("Skip the dynamic camera zoom listener. It scans for zoom entities every frame and then throws away the only value it computes, so the eight view clip raycasts behind that value change nothing. Client.")
                .define("skipDeadZoomWork", true), v -> legendarymonstersSkipDeadZoomWork = v);
        gate(builder
                .comment("Skip the camera shake listener when there is no client player instead of reading its tick count first, which is a null dereference placed above the mod's own null check. Client.")
                .define("guardCameraNullPlayer", true), v -> legendarymonstersGuardCameraNullPlayer = v);
        gate(builder
                .comment("Fix the Annihilator Leggings shockwave roll. The mod multiplies a full range random int by 100 and compares it to 25, which overflows and fires about half the time instead of the intended quarter.")
                .define("fixAnnihilatorProcChance", true), v -> legendarymonstersFixAnnihilatorProcChance = v);
        builder.pop();

        builder.comment("AmbientSounds patches.").push("ambientsounds");
        gate(builder
                .comment("Work out whether a biome matches a region's biome patterns once instead of running the regex every client tick. Client.")
                .define("memoBiomeMatch", true), v -> ambientsoundsMemoBiomeMatch = v);
        builder.pop();

        builder.comment("Ars Nouveau patches.").push("arsnouveau");
        gate(builder
                .comment("Ticks between refreshes of the offscreen sky texture, which costs a second full sky, cloud and weather pass plus a fog event post every frame. 1 refreshes once a tick, 0 restores the stock every frame behaviour. Client.")
                .defineInRange("skyTextureInterval", 1, 0, 200), 0, v -> arsnouveauSkyTextureInterval = v);
        builder.pop();

        builder.comment("Ars Elemental patches.").push("arselemental");
        gate(builder
                .comment("Only give the 50 percent healing bonus to a player actually holding an earth focus.")
                .define("fixGlobalHealBoost", true), v -> arselementalFixGlobalHealBoost = v);
        gate(builder
                .comment("Skip the per-attack bangle curio walk when the cached curio set already proves neither side is wearing a school bangle.")
                .define("skipBangleScan", true), v -> arselementalSkipBangleScan = v);
        gate(builder
                .comment("Build the throwaway empty curio result only when the curio inventory is actually missing, instead of on every focus and bangle lookup.")
                .define("leanCurioFallback", true), v -> arselementalLeanCurioFallback = v);
        gate(builder
                .comment("Check for sonic boom damage before reading the mirror enchantment level and rolling for a reflect, instead of after.")
                .define("skipNonSonicMirrorRoll", true), v -> arselementalSkipNonSonicMirrorRoll = v);
        gate(builder
                .comment("Make the curio pouch keybind work. Ars Elemental registers the key but its handler is a non static method on the mod event bus, so the game never calls it. Client.")
                .define("fixCurioBagKeybind", true), v -> arselementalFixCurioBagKeybind = v);
        builder.pop();

        builder.comment("Alex's Mobs patches.").push("alexsmobs");
        gate(builder
                .comment("Wild rhinos (that trust no player) skip their village stroll goal before it searches a path.")
                .define("rhinoStrollTrustFirst", true), v -> alexsmobsRhinoStrollTrustFirst = v);
        gate(builder
                .comment("Ticks between an idle raccoon's checks for a nearby player holding food. Stock checks every tick. 1 restores stock behaviour.")
                .defineInRange("raccoonBegInterval", 4, 1, 40), 1, v -> alexsmobsRaccoonBegInterval = v);
        gate(builder
                .comment("Stop attaching the snow leopard and tiger avoidance goals to every creeper.")
                .define("skipCreeperAvoidGoals", true), v -> alexsmobsSkipCreeperAvoidGoals = v);
        gate(builder
                .comment("How often a vanilla spider may scan for Alex's Mobs flies, in goal evaluations.")
                .defineInRange("spiderFlyScanInterval", 10, 1, 200), 1, v -> alexsmobsSpiderFlyScanInterval = v);
        gate(builder
                .comment("Release the level keyed maps Alex's Mobs never clears, when a server stops.")
                .define("releaseLevelMaps", true), v -> alexsmobsReleaseLevelMaps = v);
        gate(builder
                .comment("Skip the crow crop-circling and pumpkin-avoid block scans (up to 67k block reads each) when no chunk section in range can hold a matching block.")
                .define("crowScanPrecheck", true), v -> alexsmobsCrowScanPrecheck = v);
        builder.pop();

        builder.comment("Alex's Caves patches.").push("alexscaves");
        gate(
         builder.comment("Look up the biomes around the camera once per tick for Alex's Caves' sky, fog and light colours. Client.")
            .define("biomeSampleTickCache", true),
         v -> alexscavesBiomeSampleTickCache = v
      );
        gate(
         builder.comment("Alex's Caves replaces the whole entity movement collision step to add magnet block collisions, which also throws away Radium's faster entity collision lookup.")
            .define("radiumEntityCollisions", true),
         v -> alexscavesRadiumEntityCollisions = v
      );
        gate(builder.comment("Alex's Caves searches for moving blocks (magnet blocks, falling trees) around every entity on every move. Keep a count per level and skip the search when there are none. Same results.")
                .define("skipMovingBlockSearch", true), v -> alexscavesSkipMovingBlockSearch = v);
        gate(builder.comment("Skip the per-frame search for screen shaking mobs around the camera when the client level has none. Client.")
                .define("skipCameraShakeScan", true), v -> alexscavesSkipCameraShakeScan = v);
        gate(
         builder.comment("When every cave biome is set to disabled_completely in alexscaves_biome_generation, skip Alex's Caves' cave biome placement check on every biome lookup in every dimension.")
            .define("skipDisabledBiomeHook", true),
         v -> alexscavesSkipDisabledBiomeHook = v
      );
        gate(
         builder.comment("End a cave map search right away when its biome is disabled_completely and the map is used outside the Alex's Caves dimensions, instead of sampling up to cave_map_search_attempts spots that can never match. Server.")
            .define("skipDeadCaveMaps", true),
         v -> alexscavesSkipDeadCaveMaps = v
      );
        gate(builder
                .comment("Stop recomputing Alex's Caves' cave biome placement 96 times per column.")
                .define("memoRareBiomeQuads", true), v -> alexscavesMemoRareBiomeQuads = v);
        gate(builder
                .comment("Answer Alex's Caves' duplicate climate sample from a one entry cache.")
                .define("memoClimateSample", true), v -> alexscavesMemoClimateSample = v);
        gate(builder
                .comment("Look for screen shaking mobs once per tick instead of once per frame.")
                .define("cacheShakeScan", true), v -> alexscavesCacheShakeScan = v);
        gate(builder
                .comment("Find nearby attracting and repelling magnets with one point of interest search instead of two for every magnetic entity on every tick. Server.")
                .define("singleMagnetQuery", true), v -> alexscavesSingleMagnetQuery = v);
        gate(builder.comment("Skip Alex's Caves' cave biome check in dimensions none of its cave biomes are allowed in (Alex's Caves samples the climate there and then throws the result away). Same world.")
                .define("skipUnlistedDimensionHook", true), v -> alexscavesSkipUnlistedDimensionHook = v);
        builder.pop();

        builder.comment("Architectury API patches.").push("architectury");
        gate(builder
                .comment("Call Architectury event listeners through reflection directly instead of building a new MethodHandle for every listener on every event.")
                .define("directEventDispatch", true), v -> architecturyDirectEventDispatch = v);
        builder.pop();

        builder.comment("Ad Astra patches.").push("adastra");
        gate(builder
                .comment("Memoise Ad Astra's per-dimension gravity and temperature constants.")
                .define("memoPlanetDefaults", true), v -> adastraMemoPlanetDefaults = v);
        builder.pop();

        builder.comment("Create: Copycats+ patches.").push("copycats");
        gate(builder
                .comment("Remember each block state's occlusion answer instead of re-running Copycats+' holder and instanceof checks on every canOcclude call.")
                .define("memoStateOcclusion", true), v -> copycatsMemoStateOcclusion = v);
        gate(builder
                .comment("Skip the config lookup, registry lookup and string building Copycats+ runs for every block entity and structure block that is not a copycat.")
                .define("fastMigrationChecks", true), v -> copycatsFastMigrationChecks = v);
        gate(builder
                .comment("Read the two Copycats+ client model settings at most once per second instead of twice per copycat model query.")
                .define("cachedModelConfig", true), v -> copycatsCachedModelConfig = v);
        gate(builder
                .comment("Replace the lambda and platform lookups Copycats+ runs on every Create block entity update with one cached class check.")
                .define("leanVirtualWorldCheck", true), v -> copycatsLeanVirtualWorldCheck = v);
        builder.pop();

        builder.comment("Vanilla patches. These are the only patches here that are not aimed at a specific mod.").push("vanilla");
        gate(builder.comment("Target and flee goals (\"attack the nearest villager\", \"flee from wolves\") skip their search when the whole level holds none of that kind of mob. Same results. Server.")
                .define("classPresenceGoals", true), v -> vanillaClassPresenceGoals = v);
        gate(builder.comment("Removing an effect a mob doesn't have returns right away instead of posting NeoForge's effect removal event first (many mods do this every tick). The event is no longer posted for effects that weren't there.")
                .define("skipAbsentEffectRemoval", true), v -> vanillaSkipAbsentEffectRemoval = v);
        gate(builder.comment("Reuse one rotation object when model parts are posed on the render thread instead of making a new one for every part. Client.")
                .define("reuseModelPartRotation", true), v -> vanillaReuseModelPartRotation = v);
        gate(builder.comment("A stuck mob that fails to find a path to the same target three times in a row without moving waits a little before searching again (10 to 80 ticks), instead of running a full path search every few ticks. Moving, a new target or a reachable path clears it. Server.")
                .define("pathfindingBackoff", true), v -> vanillaPathfindingBackoff = v);
        gate(builder.comment("Villagers keep the weighted list of their gossip between talks until it changes, instead of rebuilding it every time they share gossip. Same picks. Server.")
                .define("gossipTransferCache", true), v -> vanillaGossipTransferCache = v);
        gate(
         builder.comment("Build the biome lookup trees TerraBlender and vanilla make on every world load with each node's sort keys worked out once instead of on every comparison.")
            .define("fastBiomeTreeSort", true),
         v -> vanillaFastBiomeTreeSort = v
      );
        gate(
         builder.comment("Search the biome lookup trees from flat number arrays instead of walking linked node objects.")
            .define("flatBiomeSearch", true),
         v -> vanillaFlatBiomeSearch = v
      );
        gate(
         builder.comment("Reuse one random number generator per thread for the surface rules' gradient bands (the bedrock, deepslate and similar fades).")
            .define("reuseGradientRandom", true),
         v -> vanillaReuseGradientRandom = v
      );
        gate(
         builder.comment("Let a closed world's biome data go. Every biome lookup tree remembers, for each thread, the last biome it found, and that memory holds the biome, which reaches the whole world generation registry of its world.")
            .define("weakBiomeSearchSlot", true),
         v -> vanillaWeakBiomeSearchSlot = v
      );
        gate(
         builder.comment("Packs whose overworld or nether keeps its biome list inside level.dat (thousands of entries in big packs) encode that whole list again on the server thread at every autosave, /save and world close, entry by entry through the game's codecs. Server.")
            .define("reuseBiomeListEncoding", true),
         v -> vanillaReuseBiomeListEncoding = v
      );
        gate(
         builder.comment("Check the faces of glow lichen, sculk veins and other multiface blocks with a plain loop instead of building a stream for every check.")
            .define("multifaceWithoutStreams", true),
         v -> vanillaMultifaceWithoutStreams = v
      );
        gate(
         builder.comment("Give every structure piece the same block position objects for the same spots inside the piece instead of a new one per block.")
            .define("shareTemplatePositions", true),
         v -> vanillaShareTemplatePositions = v
      );
        gate(
         builder.comment("Build the path of a file inside a zipped resource pack by joining three strings instead of running String.format, which every lookup into every zipped pack did.")
            .define("fastZipPackPaths", true),
         v -> vanillaFastZipPackPaths = v
      );
        gate(
         builder.comment("Find nearby players and spellcasting mobs for Iron's Spellbooks' per-tick cast particles by walking the client's loaded entity list instead of every entity section in a 128 block box. Client.")
            .define("ironsspellbooksFlatSpellcasterScan", true),
         v -> ironsspellbooksFlatSpellcasterScan = v
      );
        gate(
         builder.comment("While ticking block entities, ask whether a chunk is block-ticking once per run of block entities in that chunk instead of once per block entity.")
            .define("memoBlockTickChunk", true),
         v -> vanillaMemoBlockTickChunk = v
      );
        gate(
         builder.comment("During each natural spawn attempt, look up the chunks it touches once and reuse them for every biome, structure and spawn-range check in that attempt, and reuse the spawn list the attempt just built instead of building it a second time.")
            .define("spawnChunkScope", true),
         v -> vanillaSpawnChunkScope = v
      );
        gate(
         builder.comment("Vanilla keeps every structure template it loads (villages, dungeons, ruins...) for the whole session, so memory climbs while you explore.")
            .define("releaseStructureTemplates", true),
         v -> vanillaReleaseStructureTemplates = v
      );
      gate(
         builder.comment("How long a structure template must go unused before it is dropped, in seconds.")
            .defineInRange("structureTemplateIdleSeconds", 300, 10, 86400),
         300,
         v -> vanillaStructureTemplateIdleSeconds = v
      );
      gate(
         builder.comment("How often to look for unused structure templates, in ticks.")
            .defineInRange("structureTemplateSweepTicks", 1200, 20, 72000),
         1200,
         v -> vanillaStructureTemplateSweepTicks = v
      );
        gate(
         builder.comment("Terrain height lookups (structure placement, meteorites, spawn checks) each build the noise for one 4x4 block cell from scratch, so asking for the 16 columns of the same cell computes the same corner noise 16 times.")
            .define("reuseNoiseColumnCells", true),
         v -> vanillaReuseNoiseColumnCells = v
      );
        gate(
         builder.comment("Remember the biome picked at each biome cell for the noise biome source.")
            .define("cacheBiomeLookups", true),
         v -> vanillaCacheBiomeLookups = v
      );
        gate(
         builder.comment("Give back the graphics memory of an off-screen picture that a mod threw away without releasing it. Client.")
            .define("freeLeakedRenderTargets", true),
         v -> vanillaFreeLeakedRenderTargets = v
      );
        gate(
         builder.comment("Remember the text form of every resource id after it is built once. Overlays, textures, sounds and many mods turn the same ids into text every frame, and each time that built a new string and hashed it again.")
            .define("cacheResourceLocationString", true),
         v -> vanillaCacheResourceLocationString = v
      );
        gate(
         builder.comment("Remember whether a client entity is fire immune for the rest of the tick. Client.")
            .define("clientFireImmuneMemo", true),
         v -> vanillaClientFireImmuneMemo = v
      );
        gate(
         builder.comment("Remember the last two chunk ticking levels the server looked up. Every entity and block entity asks the chunk ticket tracker each tick whether its chunk is close enough to tick, which is a hash map lookup each time even though most of them sit in the same few chunks. Server.")
            .define("tickingLevelMemo", true),
         v -> vanillaTickingLevelMemo = v
      );
        gate(
         builder.comment("Unload the entities of chunks that left view distance from a copy of the waiting list instead of walking the live list. Server.")
            .define("snapshotEntityUnloads", true),
         v -> vanillaSnapshotEntityUnloads = v
      );
        gate(
         builder.comment("Answer an attribute lookup that already has an instance, or that the entity can never have, without going through the map's compute call.")
            .define("fastAttributeInstanceLookup", true),
         v -> vanillaFastAttributeInstanceLookup = v
      );
        gate(builder
                .comment("When a world is closed, drop the references other mods keep to it (Citadel, Copycats, KubeJS, Opposing Force, Xaero's config library, Simply Swords, Subtle Effects).")
                .define("releaseClosedWorld", true), v -> releaseStoppedServer = v);
        gate(builder
                .comment("Maximum times a dropped item stack's model is drawn.")
                .defineInRange("itemEntityRenderCap", 1, 0, 5), 0, v -> itemEntityRenderCap = v);
        gate(builder
                .comment("Resolve a rendered string's font set once instead of once per glyph.")
                .define("memoGlyphFontSet", true), v -> vanillaMemoGlyphFontSet = v);
        gate(builder
                .comment("Reuse the recoloured text style while drawing outlined text instead of building a new one for every glyph of every outline pass.")
                .define("memoOutlineStyle", true), v -> vanillaMemoOutlineStyle = v);
        gate(builder
                .comment("Skip the back to front quad sort for render types whose result cannot depend on draw order: additive, lightning or glint blending that writes colour but not depth, like vanilla's eyes layer. Client.")
                .define("skipOrderIndependentSort", true), v -> vanillaSkipOrderIndependentSort = v);
        gate(builder
                .comment("Makes /locate a lot faster, especially for rare structures.")
                .define("fasterStructureLocation", true), v -> vanillaFasterStructureLocation = v);
        gate(builder
                .comment("Throw away the empty rows above a structure template when it is read out of a mod or datapack. Turn it off for stock behaviour.")
                .define("trimTemplateTopAir", true), v -> vanillaTrimTemplateTopAir = v);
        gate(builder
                .comment("Stop the entity tracker allocating a SectionPos for every tracked entity every tick.")
                .define("leanTrackerSectionPos", true), v -> vanillaLeanTrackerSectionPos = v);
        gate(builder
                .comment("Do the suffocation check with a loop instead of a Java stream.")
                .define("leanSuffocationScan", true), v -> vanillaLeanSuffocationScan = v);
        gate(builder
                .comment("Stop the container sync allocating a memoizing supplier for every slot every tick.")
                .define("leanMenuBroadcast", true), v -> vanillaLeanMenuBroadcast = v);
        gate(builder
                .comment("Stop the entity tracker allocating a movement vector for entities that did not move.")
                .define("leanTrackerDelta", true), v -> vanillaLeanTrackerDelta = v);
        gate(builder
                .comment("Answer repeated biome lookups on the render thread from a small per tick cache. Fog and sky colour sample 27 biomes per call, several times a frame.")
                .define("cacheBiomeQuartLookups", true), v -> vanillaCacheBiomeQuartLookups = v);
        gate(builder
                .comment("Work out what fluid the camera is in once per camera position instead of once per caller.")
                .define("memoCameraFluid", true), v -> vanillaMemoCameraFluid = v);
        gate(builder
                .comment("Index each mod jar's assets and data once so a lookup for a file the jar does not have is answered without touching the jar.")
                .define("indexModFiles", true), v -> vanillaIndexModFiles = v);
        gate(builder
                .comment("Build a mod jar's file index on a background thread and keep answering from the jar until it is ready, instead of making whoever asks first wait for the whole walk while every other thread asking about the same jar waits on its lock. Turn it off to build the index in place.")
                .define("indexModFilesInBackground", true), v -> vanillaIndexModFilesInBackground = v);
        gate(builder
                .comment("Answer folder listings of a mod jar (every tag, recipe, loot table and model folder, on every data pack load and resource reload) from its file index instead of walking the jar again.")
                .define("indexModFileListing", true), v -> vanillaIndexModFileListing = v);
        gate(builder
                .comment("Remember which namespaces a mod jar's assets and data folders hold instead of walking the jar again each time somebody asks.")
                .define("cachePackNamespaces", true), v -> vanillaCachePackNamespaces = v);
        gate(builder
                .comment("Skip listing a mod jar for a namespace it does not have. Loading models, textures, lang files and recipes asks every mod pack to list a namespace, and a pack that has no folder for it answers by searching a path that is not there and throwing a file not found exception that is caught and ignored, which is the biggest single source of exceptions at launch.")
                .define("skipAbsentPackNamespaces", true), v -> vanillaSkipAbsentPackNamespaces = v);
        gate(builder
                .comment("Place features with plain loops instead of a stream pipeline. Vanilla builds a stream with a lambda and a flat map stage for every placement modifier of every feature placement, which makes up a large part of the garbage world generation produces.")
                .define("placeFeaturesWithoutStreams", true), v -> vanillaPlaceFeaturesWithoutStreams = v);
        gate(builder
                .comment("Skip parsing an empty owner name as a UUID when a tameable animal is loaded.")
                .define("skipEmptyOwnerUuidParse", true), v -> vanillaSkipEmptyOwnerUuidParse = v);
        gate(builder
                .comment("Reuse the processor, graphics card and memory module lines of a crash report after the first one has been built.")
                .define("cacheStaticHardwareReport", true), v -> vanillaCacheStaticHardwareReport = v);
        gate(builder
                .comment("Index each zipped resource pack or data pack once so listing a folder inside it only walks the files under that folder.")
                .define("indexZipPacks", true), v -> vanillaIndexZipPacks = v);
        gate(builder
                .comment("Work out the sky colour once per camera position per frame. Fog setup, the sky renderer and shader uniform packs each ask for it separately and every call samples 27 biomes.")
                .define("memoSkyColour", true), v -> vanillaMemoSkyColour = v);
        gate(builder
                .comment("Keep the sky colour for a whole client tick instead of recomputing it whenever the camera position or partial tick changes, which is every frame while moving. Client.")
                .define("memoSkyColourPerTick", true), v -> vanillaMemoSkyColourPerTick = v);
        gate(builder
                .comment("Sample the blended biome fog colour once per client tick instead of once per frame. Client.")
                .define("memoBiomeFogColour", true), v -> vanillaMemoBiomeFogColour = v);
        gate(builder
                .comment("Give NoiseChunk the empty beardifier marker when the chunk has no structure pieces or junctions to adapt terrain to, including the enhanced lists YUNG's API, Moog's Structure Lib and Integrated API keep. Server.")
                .define("skipEmptyBeardifier", true), v -> vanillaSkipEmptyBeardifier = v);
        gate(builder
                .comment("Drop dead and departed players from static player maps in Celestisynth, Brutality, More Artifacts and Tons of Enchants.")
                .define("purgeStalePlayerMaps", true), v -> vanillaPurgeStalePlayerMaps = v);
        gate(builder
                .comment("Map each shared piece of the terrain density graph once per NoiseChunk instead of once per reference, and reuse the final density graph instead of rebuilding and rehashing it a second time. Server.")
                .define("reuseNoiseChunkDensityGraph", true), v -> vanillaReuseNoiseChunkDensityGraph = v);
        gate(builder
                .comment("Share the preliminary surface height of a column between NoiseChunks of the same world generator instead of rescanning it in every NoiseChunk. Server.")
                .define("shareSurfaceEstimates", true), v -> vanillaShareSurfaceEstimates = v);
        fastBiomeBlendValue = gate(builder
                .comment("Blend biome colours from a cached, incrementally summed grid instead of resampling the biome under every block in the blend square.")
                .define("fastBiomeBlend", true), v -> vanillaFastBiomeBlend = v);
        gate(builder
                .comment("Every five seconds, drop dead player copies that another mod left registered as chunk loaders.")
                .define("purgeGhostPlayers", true), v -> vanillaPurgeGhostPlayers = v);
        gate(builder
                .comment("Find animated bones by walking the model tree directly instead of through a stream.")
                .define("cacheModelPartLookups", true), v -> vanillaCacheModelPartLookups = v);
        gate(builder
                .comment("Run keyframe animations with plain loops. Vanilla allocates two capturing lambdas per animated bone and one more per animation channel, every entity every frame, which is a large part of the garbage the render thread produces.")
                .define("leanKeyframeAnimation", true), v -> vanillaLeanKeyframeAnimation = v);
        gate(builder.comment("Skip keyframe animations whose weight has faded to nothing. Keyframe mobs run their walk animation every frame scaled by how fast they move, so a standing mob still runs it at zero weight, and mods that blend idle or sleep animations do the same. Only animations that just move, turn or scale bones are skipped, since those change nothing at zero weight. Client. Ported from Collections of Optimizations 6.0.19.")
                .define("skipFadedKeyframeAnimations", true), v -> vanillaSkipFadedKeyframeAnimations = v);
        gate(builder.comment("Before every draw, vanilla hands all 12 bound textures to the shader by name, though a shader uses one to three. Skip the ones the shader doesn't have or that already hold the same texture. Client.")
                .define("skipUnusedShaderSamplers", true), v -> vanillaSkipUnusedShaderSamplers = v);
        gate(builder.comment("Remember on each entity which renderer draws it, instead of looking it up in a map several times per entity per frame. A resource reload clears it. Players are left out. Client.")
                .define("cacheEntityRenderers", true), v -> vanillaCacheEntityRenderers = v);
        plain(builder.comment("Mesh reuse for entities: when the game runs faster than meshReuseHz, a mob's model is drawn by its renderer once per 1/meshReuseHz of a second and copied (moved with the mob) in between. Only vanilla mobs drawn entirely by vanilla code (plus meshReuseAllow); never players, hurt, dying, leashed, riding or glowing mobs, never with an Iris shader pack, and not at all with Entity Model Features installed. Client.")
                .define("reuseEntityMeshes", false), v -> vanillaReuseEntityMeshes = v);
        plain(builder.comment("Mesh reuse for block entities (chests, signs, beds, banners, skulls...): a block entity whose renderer gave the same result twice in a row is copied instead of drawn again until the next check, which happens blockEntityMeshReuseHz times a second. Anything that moves (a chest opening, a banner in the wind) keeps being drawn every frame. Only vanilla block entities with vanilla renderers (plus meshReuseAllow), never with an Iris shader pack. Client.")
                .define("reuseBlockEntityMeshes", false), v -> vanillaReuseBlockEntityMeshes = v);
        plain(builder.comment("How many times a second reused entity meshes are drawn for real. 0 = the monitor's refresh rate (no visible difference, only helps above it). Client.")
                .defineInRange("meshReuseHz", 0, 0, 1000), v -> vanillaMeshReuseHz = v);
        plain(builder.comment("How many times a second a reused block entity is checked again. A change shows up at most this long late. Client.")
                .defineInRange("blockEntityMeshReuseHz", 60, 1, 1000), v -> vanillaBlockEntityMeshReuseHz = v);
        {
            ModConfigSpec.ConfigValue<String> allowValue = builder.comment("Extra entity or block entity ids for mesh reuse, comma separated (e.g. \"mymod:my_mob, mymod:my_chest\"). Only add renderers that draw nothing but their model each frame. Client.")
                    .define("meshReuseAllow", "");
            BAKERS.add(() -> vanillaMeshReuseAllow = allowValue.get());
        }
        gate(builder.comment("Chunk saving encodes every palette block state through the block state codec. Keep the tag of each state and save copies of it. Same files. Server.")
                .define("cacheStateTags", true), v -> vanillaCacheStateTags = v);
        plain(builder.comment("zlib level for saving chunks (vanilla and Bye Pregen). -1 keeps the default (6). 1 saves about twice as fast with region files about 12% bigger; same format, any tool still opens them. Applies to new saves. Server.")
                .defineInRange("chunkSaveCompressionLevel", -1, -1, 9), v -> vanillaChunkSaveCompressionLevel = v);
        gate(builder.comment("Reading a chunk from disk set up and tore down a zlib inflater every time; keep a few per thread and reuse them. Same data. Server.")
                .define("poolChunkInflaters", true), v -> vanillaPoolChunkInflaters = v);
        gate(builder.comment("Surface rule sequences with one branch per biome answer each biome branch once per biome in the chunk instead of on every block. Same surfaces. Server, world generation.")
                .define("surfaceBiomeDispatch", true), v -> vanillaSurfaceBiomeDispatch = v);
        gate(builder
                .comment("Answer block and biome lookups in a chunk section that holds a single value with one type check and a field read instead of two interface calls through the palette and the bit storage.")
                .define("uniformSectionLookup", true), v -> vanillaUniformSectionLookup = v);
        gate(builder
                .comment("When the server sends the client one half of a door, set the other half to match. Client.")
                .define("clientDoorHalfSync", true), v -> vanillaClientDoorHalfSync = v);
        gate(builder
                .comment("A few ticks after a door opens or closes, send both of its halves to nearby players again. Server.")
                .define("serverDoorResync", true), v -> vanillaServerDoorResync = v);
        gate(builder
                .comment("Gameplay tweak, off by default. Lets players eat food and cake even when their hunger bar is full.")
                .define("eatWhenFull", false), v -> vanillaEatWhenFull = v);
        gate(builder
                .comment("Gameplay tweak, off by default. Armorers, toolsmiths and weaponsmiths walk up to damaged iron golems they can see during work hours and repair them, like a player with an iron ingot. Server.")
                .define("villagersRepairGolems", false), v -> villagersRepairGolems = v);
        gate(builder
                .comment("Rotate a pose stack around a single axis with the short form of the multiplication instead of the general quaternion product. Client.")
                .define("axisAlignedRotation", true), v -> vanillaAxisAlignedRotation = v);
        gate(builder
                .comment("Walk BlockPos.betweenClosed and Cursor3D with three counters instead of two integer divisions per position.")
                .define("leanBlockPosRange", true), v -> vanillaLeanBlockPosRange = v);
        gate(builder
                .comment("Skip the fire and lava check that runs at the end of every entity movement when its answer cannot change anything. Turn it off for stock behaviour.")
                .define("skipIrrelevantFireScan", true), v -> vanillaSkipIrrelevantFireScan = v);
        gate(builder
                .comment("Raycasts that ignore fluids, such as mob line of sight, arrows and explosion exposure, no longer read the fluid in every block they cross. Turn it off for stock behaviour.")
                .define("dryRaycast", true), v -> vanillaDryRaycast = v);
        gate(builder
                .comment("Trees whose canopy is wider than the leaf range, such as the acacia from Bigger Vanilla Trees, leave leaves more than 6 blocks from any log. Server.")
                .define("trimUnreachableLeaves", true), v -> vanillaTrimUnreachableLeaves = v);
        gate(builder
                .comment("Build the mipmaps of the block, item and other atlas sprites on several threads. Client.")
                .define("parallelMipmaps", true), v -> vanillaParallelMipmaps = v);
        gate(builder
                .comment("Milliseconds between refreshes of the text on the F3 debug screen. Vanilla rebuilds every line on every frame drawn, which means looking up chunks, entities and the integrated server and formatting dozens of strings. The text is rebuilt at most this often instead and the last copy is shown in between; lines other mods add through the debug text event still update every frame. The FPS line only changes once a second anyway. 0 rebuilds on every frame. Client.")
                .defineInRange("debugScreenRefreshMs", 100, 0, 1000), 0, v -> vanillaDebugScreenRefreshMs = v);
        gate(builder
                .comment("Villager and zombie villager outfits are drawn as up to three extra passes of the whole villager model (biome, profession, level badge), each walking every bone and transforming every vertex again with the exact same pose. Client.")
                .define("replayVillagerLayers", true), v -> vanillaReplayVillagerLayers = v);
        gate(builder
                .comment("Strongholds and the mod copies of them make the first chunk that is asked whether it holds one wait for the whole ring list, which on a new world is several seconds of a world generation thread (or the spawn preparation) doing nothing. Server.")
                .define("ringEarlyAnswer", true), v -> vanillaRingEarlyAnswer = v);
        gate(builder
                .comment("On the server, stop visiting block entities whose chunk is not ticking blocks. Server.")
                .define("parkServerBlockEntities", true), v -> vanillaParkServerBlockEntities = v);
        gate(builder
                .comment("Parked block entities only look at their chunks again when some chunk starts or stops ticking (and once a second anyway), instead of every tick.")
                .define("unparkOnTickingChange", true), v -> vanillaUnparkOnTickingChange = v);
        gate(builder
                .comment("Dropped items that lie still on the ground stop running their whole tick. Server.")
                .define("sleepIdleItems", true), v -> vanillaSleepIdleItems = v);
        gate(builder
                .comment("When a lying item falls asleep, merge it once with identical sleeping items within a block of it, by the game's own merge rules (stack size, owner, pickup delay, items that never despawn are left alone). Server.")
                .define("mergeSettledItems", true), v -> vanillaMergeSettledItems = v);
        gate(builder
                .comment("Experience orbs that lie still on the ground stop running their whole tick. Server.")
                .define("sleepIdleOrbs", true), v -> vanillaSleepIdleOrbs = v);
        gate(builder
                .comment("Arrows and spectral arrows stuck in a block stop running their whole tick. Server.")
                .define("sleepIdleArrows", true), v -> vanillaSleepIdleArrows = v);
        gate(builder
                .comment("Armor stands that stand still and have nothing wrong with them (no damage, effects, stuck arrows or missing air) stop running their whole living entity tick. Server.")
                .define("sleepIdleArmorStands", true), v -> vanillaSleepIdleArmorStands = v);
        gate(builder
                .comment("Game events such as steps, landings and block changes skip chunk sections that have no listeners, instead of creating an empty listener list in each of them and keeping it until the chunk unloads. Turn it off for stock behaviour.")
                .define("leanGameEventLookup", true), v -> vanillaLeanGameEventLookup = v);
        gate(builder
                .comment("Zombies, husks, drowned and other mobs that hunt turtle eggs scan about 15,000 blocks around them every few seconds. Turn it off for stock behaviour.")
                .define("precheckBlockRemovalScan", true), v -> vanillaPrecheckBlockRemovalScan = v);
        gate(builder
                .comment("Piglins and hoglins look for soul fire, warped fungus and other repellents in a 17 by 9 by 17 area every second. Turn it off for stock behaviour.")
                .define("precheckRepellentScan", true), v -> vanillaPrecheckRepellentScan = v);
        gate(builder
                .comment("Undead mobs in daylight ask whether they stand in water, rain or a bubble column only after the light level and the random roll have already allowed them to burn, instead of every tick. Turn it off for stock behaviour.")
                .define("deferSunBurnWetCheck", true), v -> vanillaDeferSunBurnWetCheck = v);
        gate(builder
                .comment("Mob goal selectors skip the per goal check for disabled control flags while no flag is disabled, which is nearly always: flags are only disabled while a rider steers the mob. Turn it off for stock behaviour.")
                .define("skipEmptyDisabledFlags", true), v -> vanillaSkipEmptyDisabledFlags = v);
        gate(builder
                .comment("When a chunk is generated next to villages, ruins or other structures that blend into the terrain, every block adds up a term for every structure piece and every jigsaw connection nearby, even though a piece only reaches 5 to 12 blocks past its box. Turn it off for stock behaviour.")
                .define("boundBeardifierReach", true), v -> vanillaBoundBeardifierReach = v);
        gate(builder
                .comment("Every tag test the game makes, such as is this block climbable or is this item a sword, looks the tag up in the block's or item's tag set by hashing the tag name and comparing it with the stored names. Turn it off for stock behaviour.")
                .define("numberTagChecks", true), v -> vanillaNumberTagChecks = v);
        gate(builder
                .comment("Every tick the game walks every chunk that has an overdue block or fluid tick and asks whether that chunk is close enough to a player to run it. Turn it off for stock behaviour.")
                .define("deferBlockedTickContainers", true), v -> vanillaDeferBlockedTickContainers = v);
        gate(builder
                .comment("Structure placement keeps asking the world generator how high the ground is at a column, and every answer builds a small slice of terrain over the full world height, which costs one to four milliseconds. Turn it off for stock behaviour.")
                .define("shareColumnHeights", true), v -> vanillaShareColumnHeights = v);
        gate(builder.comment("A chunk arriving from the server asked for the same sections around it to be redrawn about 1600 times, once for every section of sky light, block light and blocks. Client.")
                .define("markLoadedChunkOnce", true), v -> vanillaMarkLoadedChunkOnce = v);
        gate(builder.comment("Vanilla turns on the light of a tenth of the waiting chunks every frame, and of all of them at once when a thousand are waiting, which at a high render distance is the biggest stall while chunks stream in. Client.")
                .define("budgetLightPolls", true), v -> vanillaBudgetLightPolls = v);
        gate(builder.comment("Move a chunk section to a bigger palette by translating each palette entry once instead of looking up all 4096 values one by one.")
                .define("copyPalettesByEntry", true), v -> vanillaCopyPalettesByEntry = v);
        gate(builder.comment("List the distinct values of a chunk section with a bit mask instead of filling a growing set for every entry.")
                .define("listPaletteWithMask", true), v -> vanillaListPaletteWithMask = v);
        gate(builder.comment("Don't copy the glowing outline layer onto the screen when nothing was drawn into it since it was cleared. Never skips while an Iris shader pack is on. Client.")
                .define("skipEmptyOutlineOverlay", true), v -> vanillaSkipEmptyOutlineOverlay = v);
        plain(builder.comment("Remove the thick fog that boss bars like the Ender Dragon's add to the world (the purple fog in the dragon fight). A look change, not an optimization, so it is off by default and stays as set even with the master switch off. Client.")
                .define("noBossFog", false), v -> vanillaNoBossFog = v);
        gate(builder.comment("Read the language files on a background thread as soon as a resource reload starts, instead of on the main thread at the end of it. Faster startup and F3+T. Client.")
                .define("prepareLanguage", true), v -> vanillaPrepareLanguage = v);
        gate(builder.comment("Skip the geode noise lookup for blocks that cannot reach the geode's outer layer even with the highest possible noise. Same geodes.")
                .define("geodeNoiseBound", true), v -> vanillaGeodeNoiseBound = v);
        gate(builder.comment("Skip a firework spark when a particle mod declines it, instead of crashing. Client.")
                .define("skipDeclinedFireworkSpark", true), v -> vanillaSkipDeclinedFireworkSpark = v);
        gate(builder.comment("Don't save options.txt when mod loading failed, so the key binds of mods that did not load are not lost. Client.")
                .define("keepOptionsOnLoadError", true), v -> vanillaKeepOptionsOnLoadError = v);
        builder.pop();

        builder.comment("Easy Villagers patches.").push("easyvillagers");
        gate(builder
                .comment("Ticks between the idle dirty marks the Easy Villagers blocks make. The trader, auto trader, farmer, iron farm and breeder block entities all call setChanged unconditionally on every single tick while a villager is inside them, and setChanged is not a flag write: it marks the chunk unsaved and then runs the comparator update, which allocates a position and reads the block state for all four horizontal neighbours and can walk a second ring on top of that. A trading hall or an iron farm wall is dozens of those blocks doing it twenty times a second for a villager whose only change is one tick of age. The blocks still mark themselves dirty on the ticks that actually do something, since those paths call setChanged themselves, so nothing is lost on save, and a comparator reading one of these blocks updates within this many ticks instead of instantly. 1 restores the stock every tick behaviour.")
                .defineInRange("dirtyMarkInterval", 20, 1, 200), 1, v -> easyvillagersDirtyMarkInterval = v);
        builder.pop();

        builder.comment("Entity Texture Features patches.").push("etf");
        gate(builder
                .comment("Stop the missing property error from copying a call stack. When a texture or model rule file leaves out a property, Entity Texture Features builds that property by reading it from the file and throwing its own error if the key is not there, and the code that asked catches it, discards it and moves on, which happens for every property type of every rule in every file. Client.")
                .define("stacklessPropertyExceptions", true), v -> etfStacklessPropertyExceptions = v);
        builder.pop();

        builder.comment("NotEnoughAnimations patches.").push("notenoughanimations");
        gate(builder
                .comment("Work the pet petting check's entity raytrace out once per tick instead of once per frame.")
                .define("cachePetScan", true), v -> notenoughanimationsCachePetScan = v);
        gate(builder
                .comment("Stop the sheathed sword tracker running on the logical server. NotEnoughAnimations is a client only mod, but the mixin that carries its animation data sits on Player rather than on the client player class, so in single player and on a listen server the integrated server's own copy of every player runs it too, and every one of those player ticks calls the render layer's tracker: two held item reads and two lookups into a static HashSet, writing the answer into a field that only the renderer ever reads and that only exists on the client copy of the player.")
                .define("skipServerSwordTracking", true), v -> notenoughanimationsSkipServerSwordTracking = v);
        builder.pop();

        builder.comment("Bosses of Mass Destruction patches.").push("bmd");
        gate(builder
                .comment("Skip the mob ward proximity scan while no mob ward is loaded. Bosses of Mass Destruction hooks the natural spawner so a mob ward blocks spawning around it, and the check it runs there is the most expensive thing in the mod: for every spawn position the game accepts, anywhere in the world, it builds a chunk position, resolves a capability off the level into an Optional, allocates a closure, and then walks a nine by nine block of chunks around that position, allocating a fresh chunk position and a fresh result list for each one of the eighty one, just to learn that not one of them holds a ward.")
                .define("leanWardSpawnScan", true), v -> bmdLeanWardSpawnScan = v);
        gate(builder
                .comment("Skip the monolith explosion scan while no monolith is loaded. Every explosion in the world, from any mod or any creeper, goes through the mod's hook that asks whether a monolith is standing within sixty four blocks so it can boost the blast, and that question is answered by the same nine by nine chunk walk the mob ward uses, with a fresh chunk position and a fresh result list for each of the eighty one chunks.")
                .define("leanMonolithExplosionScan", true), v -> bmdLeanMonolithExplosionScan = v);
        gate(builder
                .comment("Skip the levitation block flight check while no levitation block is loaded.")
                .define("leanLevitationFlightScan", true), v -> bmdLeanLevitationFlightScan = v);
        gate(builder
                .comment("Run the mod's player tick handler once a tick instead of twice. Forge fires the player tick event twice per tick, once before the player ticks and once after, and this handler never checks which of the two it is in, so everything behind it runs double: the capability lookup and the closure it allocates for every player every tick, the levitation block flight check, and the movement history the Lich reads to lead its shots. Turn it off if you want the stock double firing back.")
                .define("singlePlayerTickPhase", true), v -> bmdSinglePlayerTickPhase = v);
        builder.pop();

        builder.comment("Deeper and Darker patches.").push("deeperdarker");
        gate(builder
                .comment("Look at which block was broken before reading the enchantments off the tool. Turn it off for stock behaviour.")
                .define("leanBreakEvent", true), v -> deeperdarkerLeanBreakEvent = v);
        gate(builder
                .comment("Let the sculk jaw skip the same things when you stand in it that it already skips when you step on it. Turn it off for stock behaviour.")
                .define("fixSculkJawGuards", true), v -> deeperdarkerFixSculkJawGuards = v);
        gate(builder
                .comment("Bite once per sculk jaw instead of once per tick. When the jaw bites it sets itself to biting, which removes its collision box so the victim drops into the block, and it schedules itself to reopen thirty five ticks later. Turn it off for stock behaviour.")
                .define("fixSculkJawRepeatBite", true), v -> deeperdarkerFixSculkJawRepeatBite = v);
        gate(builder
                .comment("Only write the sonorous staff's charged flag when it changes. The staff rewrites that flag into its own NBT on every tick for every slot it sits in on both logical sides, and it uses the get or create form, so a staff that has never been charged still gets a tag permanently attached and then written to twenty times a second for as long as it is in anyone's inventory, on both sides, forever. Turn it off for stock behaviour.")
                .define("leanStaffChargeTag", true), v -> deeperdarkerLeanStaffChargeTag = v);
        gate(builder
                .comment("Reuse one random number generator for the warden heart's heartbeat instead of building a new one every tick. Turn it off for stock behaviour.")
                .define("reuseHeartRandom", true), v -> deeperdarkerReuseHeartRandom = v);
        builder.pop();

        builder.comment("Iron's Spells 'n Spellbooks patches.").push("ironsspellbooks");
        gate(builder.comment("Hand out one shared empty spell data for mobs that can't cast, instead of building a new one every time a render layer asks (every mob in view, every frame).")
                .define("shareEmptySyncedData", true), v -> ironsspellbooksShareEmptySyncedData = v);
        gate(builder.comment("Affinity rings (Ring of Fire Affinity and so on) look about half as bright as they should in slots and tooltips.")
                .define("affinityRingGuiLight", true), v -> isbAffinityRingGuiLight = v);
        gate(builder
                .comment("Answer \"is this curio worn\" out of the shared per tick curio contents cache instead of walking the whole curio inventory every time. Turn it off for stock behaviour.")
                .define("leanCurioEquipCheck", true), v -> ironsspellbooksLeanCurioEquipCheck = v);
        gate(builder
                .comment("Throw away the client's copy of other players' spell state when you leave a world. Turn it off for stock behaviour.")
                .define("clearStaleSyncedData", true), v -> ironsspellbooksClearStaleSyncedData = v);
        gate(builder
                .comment("Hand the armour models the same resource location every time they ask for their model, texture or animation file instead of building and validating a new one on every draw. Client.")
                .define("reuseArmorModelLocations", true), v -> ironsspellbooksReuseArmorModelLocations = v);
        builder.pop();

        builder.comment("L2 Archery patches.").push("l2archery");
        gate(builder
                .comment("Remember the upgrade list a bow's NBT spells out instead of parsing it back from scratch on every question, and stop the lookup attaching an empty NBT compound to every bow it is handed. Turn it off for stock behaviour.")
                .define("cacheBowUpgrades", true), v -> l2archeryCacheBowUpgrades = v);
        gate(builder
                .comment("Reuse the arrow texture path instead of building a new one for every arrow on every frame. Turn it off for stock behaviour.")
                .define("cacheArrowTexture", true), v -> l2archeryCacheArrowTexture = v);
        gate(builder
                .comment("Skip rebuilding the whole bow stat model every frame just to find out the field of view should not change. Turn it off for stock behaviour.")
                .define("skipIdleBowFov", true), v -> l2archerySkipIdleBowFov = v);
        gate(builder
                .comment("Rebuild the bow info sidebar text only when the bow or the arrow actually changes. Turn it off for stock behaviour.")
                .define("cacheBowInfoText", true), v -> l2archeryCacheBowInfoText = v);
        builder.pop();

        builder.comment("L2 Backpack patches.").push("l2backpack");
        gate(builder
                .comment("Count what is inside a bag by reading its stored item list instead of rebuilding every stack in it. Turn it off for stock behaviour.")
                .define("leanBagCount", true), v -> l2backpackLeanBagCount = v);
        gate(builder
                .comment("Read a bag's upgrade level and its stored item list without gluing an empty NBT compound onto it. Turn it off for stock behaviour.")
                .define("leanBagTagRead", true), v -> l2backpackLeanBagTagRead = v);
        gate(builder
                .comment("Look up which curio slot holds a wearable backpack once per tick per entity instead of twice per frame. Turn it off for stock behaviour.")
                .define("cacheBackLayerScan", true), v -> l2backpackCacheBackLayerScan = v);
        builder.pop();

        builder.comment("L2 Library patches.").push("l2library");
        gate(builder
                .comment("Stop the effect icon overlay walking every entity on screen on every frame when it has nothing to draw. Turn it off for stock behaviour.")
                .define("leanEffectIconScan", true), v -> l2libraryLeanEffectIconScan = v);
        gate(builder
                .comment("Stop one player walking away from a mob wiping that mob's effect icons off everybody else's screen. Turn it off for stock behaviour.")
                .define("fixStopTrackingSync", true), v -> l2libraryFixStopTrackingSync = v);
        gate(builder
                .comment("Remember whether an effect is one of the ones L2 Library syncs instead of asking the tag system every single time. Turn it off for stock behaviour.")
                .define("cacheTrackedEffects", true), v -> l2libraryCacheTrackedEffects = v);
        gate(builder
                .comment("Resolve an L2 capability once per lookup instead of two or three times. Turn it off for stock behaviour.")
                .define("leanCapabilityResolve", true), v -> l2libraryLeanCapabilityResolve = v);
        gate(builder
                .comment("Skip the conditional token bookkeeping for players who have no tokens. Turn it off for stock behaviour.")
                .define("skipEmptyConditionalTick", true), v -> l2librarySkipEmptyConditionalTick = v);
        builder.pop();

        builder.comment("L2 Complements patches.").push("l2complements");
        gate(builder
                .comment("Ask the cheap question first when something takes damage. This mod listens to every single damage event in the game and runs up to seven \"is the victim immune to this\" checks through one shared helper, and that helper is not cheap: for each check it walks all six of the victim's equipment slots, and for every enchantment written on every one of those stacks it pulls the id string back out of the NBT and builds a fresh ResourceLocation out of it, namespace and path character validation included, just to compare it against one enchantment. Turn it off for stock behaviour.")
                .define("leanAttackChecks", true), v -> l2complementsLeanAttackChecks = v);
        gate(builder
                .comment("Compare the enchantment id as a string instead of rebuilding it into a ResourceLocation for every entry. Turn it off for stock behaviour.")
                .define("leanEnchantmentLookup", true), v -> l2complementsLeanEnchantmentLookup = v);
        gate(builder
                .comment("Do not rebuild a tooltip that has nothing from this mod in it. This mod's tooltip handler replaces its own enchantment description lines with longer ones, and to do that it copies every line of the tooltip into a new wrapper object in a new list and parses the item's whole enchantment tag into a new map before it looks at whether any of those lines are even its own. Turn it off for stock behaviour.")
                .define("skipUnrelatedTooltips", true), v -> l2complementsSkipUnrelatedTooltips = v);
        gate(builder
                .comment("Make the chain digging guard set safe to read from two threads. This mod keeps a plain HashSet of the players currently in the middle of a chain break so that the blocks it breaks itself do not recurse, and it takes a lock around adding and removing but not around reading.")
                .define("fixBreakerSetRace", true), v -> l2complementsFixBreakerSetRace = v);
        builder.pop();

        builder.comment("Ars Additions patches.").push("arsadditions");
        gate(builder
                .comment("Only run a charm's per tick work for the charm you are actually holding. Turn it off for stock behaviour.")
                .define("skipStowedCharmTick", true), v -> arsadditionsSkipStowedCharmTick = v);
        gate(builder
                .comment("Remember that there was no ruined portal under your feet instead of asking the world again every second. Turn it off for stock behaviour.")
                .define("cacheRuinedPortalScan", true), v -> arsadditionsCacheRuinedPortalScan = v);
        gate(builder
                .comment("How far away a magelight lantern still bothers to make its glow particles, in blocks. Every lit magelight lantern spawns ten glow particles every single tick, which is two hundred a second each, and it does that for every lantern loaded on your client no matter how far away it is, building a fresh colour object and a fresh particle definition for each one. A decorated base with twenty of them is four thousand particle spawns a second, almost all of them for lanterns you cannot even make out. With this at thirty two a lantern further away than that skips the burst entirely, which is beyond the range the glow reads as anything but a faint dot. Raise it if you want the glow visible from further out, lower it if you want it cheaper still, or set it to zero to leave the mod alone entirely. Nothing on the server is affected, this code already only runs on the client.")
                .defineInRange("magelightParticleDistance", 32, 0, 256), 0, v -> arsadditionsMagelightParticleDistance = v);
        builder.pop();

        builder.comment("Duplicationless patches.").push("duplicationless");
        gate(builder
                .comment("Only keep the Duplicationless entity tracker up to date once something has actually asked it a question. Turn this off if a mod that reads the tracker is misbehaving.")
                .define("lazyEntityTracker", true), v -> duplicationlessLazyEntityTracker = v);
        builder.pop();

        builder.comment("Corpse patches.").push("corpse");
        gate(builder
                .comment("Ticks between the idle bookkeeping passes a corpse entity does while it just lies there. Every corpse asks isEmpty() on every single server tick, and that question is four Java stream pipelines over the whole stored death inventory: the thirty six main slots, the four armour slots, the offhand slot and then the additional items list, which in a modded pack holds every curio, trinket and backpack the player was carrying. The streams short circuit on the first stack they find, so a corpse nobody has looted yet is cheap, but a corpse that has already been emptied has to walk every one of those lists to the very end before it can answer, and an emptied corpse is exactly what sits in the world for the whole despawn window, or forever if despawning is turned off. The same tick also writes the skeleton flag into the corpse's synced data every tick whether or not it changed. With this at twenty both of those happen once a second instead of twenty times a second, so a corpse despawns and turns into a skeleton up to this many ticks later than it would have, which is nothing against timers measured in minutes or hours. 1 restores the stock every tick behaviour.")
                .defineInRange("idleScanInterval", 20, 1, 200), 1, v -> corpseIdleScanInterval = v);
        gate(builder
                .comment("Seconds between sweeps of the old death file folder. Corpse remembers every death on disk and deletes the files older than maxDeathAge, and it kicks that sweep off from the death event itself, by starting a brand new bare java thread every single time any player dies. That thread lists the death folder of every player and stats and deletes files, so on a busy server several of those threads end up walking and deleting inside the same folders at the same time with nothing coordinating them, and they are not daemon threads so a stuck one keeps the process alive. maxDeathAge is measured in days, so there is no reason at all to do this after every death. With this at three hundred the sweep still runs, just at most once every five minutes across the whole server, and the deaths that would have been cleaned are cleaned by the next one. 0 restores the stock sweep after every death.")
                .defineInRange("deathSweepInterval", 300, 0, 86400), 0, v -> corpseDeathSweepInterval = v);
        builder.pop();

        builder.comment("Fluidium patches.").push("fluidium");
        gate(builder
                .comment("Answer Fluidium's land claim question once per chunk per tick instead of once per flowing block. Turn it off for stock behaviour.")
                .define("cacheClaimLookups", true), v -> fluidiumCacheClaimLookups = v);
        gate(builder
                .comment("Let Fluidium forget about the dimension you just walked out of. Fluidium keeps a list, per dimension, of the chunks that still have a player close enough to matter, and fluids outside that list are the ones allowed to skip updates. Turn it off for stock behaviour.")
                .define("refreshDepartedDimension", true), v -> fluidiumRefreshDepartedDimension = v);
        builder.pop();

        builder.comment("Cognition patches.").push("cognition");
        gate(builder.comment("Skip Cognition's tooltip work for items from other mods (it built and resolved a translated description and polled the shift keys for every item).")
                .define("skipForeignTooltipScan", true), v -> cognitionSkipForeignTooltipScan = v);
        gate(builder.comment("Remember which block each block becomes when bibliophage infects it, instead of testing every infecting recipe each time it spreads. Thrown away when recipes reload.")
                .define("cacheInfectingRecipes", true), v -> cognitionCacheInfectingRecipes = v);
        gate(builder.comment("Don't spread bibliophage on the client; the server sends the result anyway.")
                .define("skipClientInfection", true), v -> cognitionSkipClientInfection = v);
        gate(builder.comment("Experience fountains and obelisks find nearby players from the player list instead of the entity sections. Same players.")
                .define("leanPlayerScan", true), v -> cognitionLeanPlayerScan = v);
        builder.pop();

        builder.comment("Snuffles patches.").push("snuffles");
        gate(builder.comment("A sheared Snuffle only regrows its fluff on the server. The client never gets the regrow timer, so it showed the fluff back right away.")
                .define("serverSideFluffRegrow", true), v -> snufflesServerSideFluffRegrow = v);
        gate(builder.comment("Frosty fluff carpets test the entity walking on them directly instead of collecting every entity in their touch box.")
                .define("leanCarpetTouchCheck", true), v -> snufflesLeanCarpetTouchCheck = v);
        gate(builder.comment("Reuse the Snuffle model's list of body parts instead of building it for every Snuffle drawn.")
                .define("cacheModelParts", true), v -> snufflesCacheModelParts = v);
        builder.pop();

        builder.comment("Farmer's Delight patches.").push("farmersdelight");
        gate(builder
                .comment("Look for items around a basket without rebuilding the search boxes and streaming the results every tick. Turn it off for stock behaviour.")
                .define("leanBasketScan", true), v -> farmersdelightLeanBasketScan = v);
        gate(builder
                .comment("Stop a basket resending an item entity to every nearby client when it absorbed nothing from it. Turn it off for stock behaviour.")
                .define("skipNoopItemSync", true), v -> farmersdelightSkipNoopItemSync = v);
        gate(builder
                .comment("Skip the blocked check on a stove that has no food on it. Every stove block entity ticks whether or not anything is cooking, and the first thing it does is ask whether something is sitting on top of it, which reads the block above out of the world and runs a shape intersection against the grilling area. Turn it off for stock behaviour.")
                .define("skipEmptyStoveWork", true), v -> farmersdelightSkipEmptyStoveWork = v);
        gate(builder
                .comment("Stop handing out tempt goals to mobs on the client. Farmer's Delight listens for entities joining a level and gives horse feed and cabbage tempt goals to the mobs that care about them, and that listener runs on the client as well as the server. Turn it off for stock behaviour.")
                .define("skipClientTemptGoals", true), v -> farmersdelightSkipClientTemptGoals = v);
        gate(builder
                .comment("Find the priority of a mob's existing tempt goal with a plain loop instead of a stream. Turn it off for stock behaviour.")
                .define("leanTemptGoalPriority", true), v -> farmersdelightLeanTemptGoalPriority = v);
        gate(builder
                .comment("Remember which HUD element the nourishment and comfort overlays are waiting for instead of searching the overlay list every time. Turn it off for stock behaviour.")
                .define("cacheOverlayLookup", true), v -> farmersdelightCacheOverlayLookup = v);
        gate(builder
                .comment("Scan the item registry once per tool action when recipes load, instead of once per cutting board ingredient. Turn it off for stock behaviour.")
                .define("shareToolActionScan", true), v -> farmersdelightShareToolActionScan = v);
        builder.pop();

        builder.comment("Sophisticated Backpacks patches.").push("sophisticatedbackpacks");
        gate(
         builder.comment("Work out each backpack block's outline shape the first time it is needed instead of all of them on the main thread at every resource reload.")
            .define("lazyShapes", true),
         v -> sophisticatedbackpacksLazyShapes = v
      );
        gate(builder
                .comment("Let Sophisticated Backpacks leave alone every mob that is not carrying one of its backpacks. Turn it off for stock behaviour.")
                .define("skipEntityDataChecks", true), v -> sophisticatedbackpacksSkipEntityDataChecks = v);
        builder.pop();

        builder.comment("Lionfish API patches.").push("lionfishapi");
        gate(builder
                .comment("Make the fluid walking check that Lionfish API bolts onto every living thing's movement cheaper, with the exact same result. Turn it off for stock behaviour.")
                .define("leanFluidCollision", true), v -> lionfishapiLeanFluidCollision = v);
        gate(builder
                .comment("Stop Lionfish API firing an event every time the game asks which render layer a fluid block belongs in, when nothing is listening for it. Turn it off for stock behaviour.")
                .define("skipIdleFluidRenderEvent", true), v -> lionfishapiSkipIdleFluidRenderEvent = v);
        gate(builder
                .comment("Remember which model part has which name instead of searching for it over and over. Turn it off for stock behaviour if an addon model ever swaps its parts out after it is built.")
                .define("cacheModelDescendants", true), v -> lionfishapiCacheModelDescendants = v);
        gate(builder
                .comment("Draw Lionfish API model boxes (L_Ender's Cataclysm bosses, mobs and 3D items) through Embeddium's bulk vertex writer, the same path the Citadel option uses. Turn it off for stock behaviour.")
                .define("fastModelRender", true), v -> lionfishapiFastModelRender = v);
        gate(builder
                .comment("Reuse one rotation object when Lionfish API turns a model box, instead of creating up to three new ones per box per frame. Turn it off for stock behaviour.")
                .define("reuseBoxRotations", true), v -> lionfishapiReuseBoxRotations = v);
        gate(builder
                .comment("Remember the list of parts of each Cataclysm model instead of building a new list every frame to reset the model's pose. Turn it off for stock behaviour.")
                .define("cacheModelParts", true), v -> lionfishapiCacheModelParts = v);
        gate(builder
                .comment("Make Lionfish API's attack animation steps reuse their bookkeeping. Every step of an attack animation copied one table of part movements into another and threw away and recreated a movement object for every animated part, every frame, for every boss mid attack. Turn it off for stock behaviour.")
                .define("leanModelAnimator", true), v -> lionfishapiLeanModelAnimator = v);
        gate(builder
                .comment("Play Lionfish API keyframe animations (Coralssus, Wadjet and other newer Cataclysm models) with plain loops instead of building a pair of throwaway functions per animated bone per frame. Turn it off for stock behaviour.")
                .define("leanKeyframeAnimation", true), v -> lionfishapiLeanKeyframeAnimation = v);
        builder.pop();

        builder.comment("Create Crafts & Additions patches.").push("createaddition");
        gate(builder
                .comment("Fix the electric motor, alternator, tesla coil and accumulator hum restarting every quarter second. Turn it off for stock behaviour.")
                .define("fixAmbientSoundToggle", true), v -> createadditionFixAmbientSoundToggle = v);
        gate(builder
                .comment("Tick the Crafts & Additions sound scapes once per client tick instead of twice. Turn it off for stock behaviour.")
                .define("soundscapeTickOnce", true), v -> createadditionSoundscapeTickOnce = v);
        gate(builder
                .comment("Run the held wire spool check once per client tick instead of twice, and clear the held wire flag when your hand is empty. Turn it off for stock behaviour.")
                .define("leanHeldWireCheck", true), v -> createadditionLeanHeldWireCheck = v);
        builder.pop();

        builder.comment("Dungeons Delight patches.").push("dungeonsdelight");
        gate(builder
                .comment("Give every player their own Tenacity heal timer. Stock keeps the timer in one field on the shared effect object, so every player with Tenacity overwrites it for everyone else and a well fed player slows down the healing of a starving one. Turn it off for stock behaviour.")
                .define("perPlayerTenacityInterval", true), v -> dungeonsdelightPerPlayerTenacityInterval = v);
        gate(builder
                .comment("Swap a normal effect for its monster version with one lookup instead of walking every active effect every tick. Turn it off for stock behaviour.")
                .define("leanMonsterEffectSwap", true), v -> dungeonsdelightLeanMonsterEffectSwap = v);
        gate(builder
                .comment("Only refresh the Monster Yam's Strength and Speed aura on nearby undead when it is half used up. Turn it off for stock behaviour.")
                .define("leanYamAura", true), v -> dungeonsdelightLeanYamAura = v);
        gate(builder
                .comment("Stop the Monster Yam adding the same rotten zombie to the world twice on Hard. Turn it off for stock behaviour.")
                .define("noDuplicateZombieAdd", true), v -> dungeonsdelightNoDuplicateZombieAdd = v);
        gate(builder
                .comment("Roll the Feral Bite chance with the thread's shared random instead of building a new java.util.Random for every hurt event of every mob in the world. Turn it off for stock behaviour.")
                .define("sharedFeralBiteRandom", true), v -> dungeonsdelightSharedFeralBiteRandom = v);
        gate(builder
                .comment("Skip drawing the Ravenous Rush screen overlay when it is fully transparent. Turn it off for stock behaviour.")
                .define("skipInvisibleRushOverlay", true), v -> dungeonsdelightSkipInvisibleRushOverlay = v);
        builder.pop();

        builder.comment("Chimes patches.").push("chimes");
        gate(builder
                .comment("Stop wind chimes and wind bells looking for phantoms on the client. Every chime and bell ticks on both logical sides and each tick asks the level for every phantom in a box 51 blocks wide for chimes and 9 for bells, then clears their target and plays the phantom hurt sound. Turn it off for stock behaviour.")
                .define("skipClientPhantomScan", true), v -> chimesSkipClientPhantomScan = v);
        gate(builder
                .comment("How often, in ticks, each wind chime and wind bell scans for phantoms on the server. Stock scans every tick, and a chime's box is 51 blocks wide, so it walks roughly 64 entity sections per chime per tick just to find the phantoms it should calm, which adds up fast with a porch full of chimes. Each chime keeps its own offset so they do not all scan on the same tick. A phantom that picks a target near a chime can keep it for up to this many ticks minus one before the chime clears it; a phantom takes seconds to line up a swoop so this is not noticeable at small values. 1 scans every tick like stock.")
                .defineInRange("phantomScanInterval", 4, 1, 40), 1, v -> chimesPhantomScanInterval = v);
        builder.pop();

    
        builder.comment("Supplementaries patches.").push("supplementaries");
        gate(
         builder.comment("Skip the enderman skull's 64 block look ray when no player is aiming anywhere near it.").define("leanEndermanSkullWatch", true),
         v -> supplementariesLeanEndermanSkullWatch = v
      );
        gate(
         builder.comment("Only run Supplementaries' antique ink chunk sync for signs instead of every block entity in every chunk sent.")
            .define("skipNonSignCapSync", true),
         v -> supplementariesSkipNonSignCapSync = v
      );
        gate(
         builder.comment("Cache the tinted map block lookup instead of walking five tags per map pixel per tick.").define("memoMapTintLookup", true),
         v -> supplementariesMemoMapTintLookup = v
      );
        builder.pop();

        builder.comment("Amendments patches.").push("amendments");
        gate(
         builder.comment("Stop wall lanterns broadcasting a sway packet every tick for entities that are not moving.").define("skipIdleSwaySync", true),
         v -> amendmentsSkipIdleSwaySync = v
      );
        builder.pop();

        builder.comment("Moonlight Lib patches.").push("moonlight");
        gate(
         builder.comment("Skip Moonlight's custom map marker refresh on maps that have no markers.").define("skipEmptyMapMarkerScan", true),
         v -> moonlightSkipEmptyMapMarkerScan = v
      );
        builder.pop();

        builder.comment("Shoulder Surfing Reloaded patches.").push("shouldersurfing");
        gate(
         builder.comment("Skip the two crosshair raytraces on frames where their result cannot be shown: a static crosshair with the obstruction indicator off, or set to only show while aiming, while you are not aiming. Client.")
            .define("skipIdleCrosshairPick", true),
         v -> shouldersurfingSkipIdleCrosshairPick = v
      );
        gate(
         builder.comment(
               "Distance in blocks between the raytraces the dynamic camera offset sweeps along the camera arm every frame. The mod hardcodes 0.03125, which is 96 raytraces per frame for the default arm length. 0.125 is 24. Client."
            )
            .defineInRange("cameraSweepStep", 0.125, 0.03125, 1.0),
         0.03125,
         v -> shouldersurfingCameraSweepStep = v
      );
        gate(
         builder.comment("Compile the adaptive crosshair item patterns once instead of on every frame the aim state is checked. Client.")
            .define("memoAdaptiveItemPatterns", true),
         v -> shouldersurfingMemoAdaptiveItemPatterns = v
      );
        builder.pop();

        builder.comment("MmmMmmMmmMmm patches.").push("dummmmmmy");
        gate(
         builder.comment("Stop MmmMmmMmmMmm building a damage number packet that nobody is ever going to be sent. Turn it off for stock behaviour.")
            .define("skipUnusedDamageNumbers", true),
         v -> dummmmmmySkipUnusedDamageNumbers = v
      );
        gate(
         builder.comment(
               "How many ticks MmmMmmMmmMmm must wait before it lets a mob look around for a scarecrow again. When a dummy is wearing a pumpkin it scares animals, and the way the mod arranges that is to hang a flee goal on every single animal in the world the moment it loads in, whether or not a dummy exists anywhere. That goal is asked ten times a second, for every animal, whether it should start, and answering that question means sweeping a box twenty four blocks wide and six blocks tall around the animal and type checking everything inside it. In a pack with a few hundred animals loaded that is a couple of thousand entity sweeps a second spent almost entirely on proving that the dummy somebody built in their base an hour ago is still not nearby. The decoy goal that gets added to monsters when dummy_decoy is switched on is handled the same way. With this at ten the goal is asked once, and if the answer is no it is left alone for the next ten asks, which works out at roughly one sweep a second per animal instead of ten, and a panicking animal keeps fleeing exactly as it did because only the question of whether to start is delayed, never the fleeing itself. The worst case is an animal wandering into range taking up to about a second longer to bolt. Raise it if you have a lot of animals and no scarecrows, lower it if you want snappier scaring. 0 restores the stock every tick behaviour."
            )
            .defineInRange("scarecrowScanInterval", 10, 0, 200),
         0,
         v -> dummmmmmyScarecrowScanInterval = v
      );
        gate(
         builder.comment("Stop MmmMmmMmmMmm throwing an error when another mod hands it a damage type it cannot look up. Turn it off for stock behaviour.")
            .define("tolerateUnregisteredDamageTypes", true),
         v -> dummmmmmyTolerateUnregisteredDamageTypes = v
      );
        gate(
         builder.comment("Draw every floating damage number on screen in one go instead of one number at a time. Turn it off for stock behaviour.")
            .define("batchDamageNumberFlush", true),
         v -> dummmmmmyBatchDamageNumberFlush = v
      );
        builder.pop();

        builder.comment("Lithostitched patches.").push("lithostitched");
        gate(
         builder.comment("Build a template pool's weighted shuffle from primitive arrays instead of rebuilding a boxed entry list three times per jigsaw connector.")
            .define("fastTemplateShuffle", true),
         v -> lithostitchedFastTemplateShuffle = v
      );
        gate(
         builder.comment("Merge Lithostitched's biome modifiers into Forge's list once per world load instead of once per biome.")
            .define("cacheBiomeModifierList", true),
         v -> lithostitchedCacheBiomeModifierList = v
      );
        gate(
         builder.comment("Resolve a block swap processor's id to id table to a block to block table once instead of three registry lookups per placed block.")
            .define("cacheBlockSwapMap", true),
         v -> lithostitchedCacheBlockSwapMap = v
      );
        gate(builder.comment("The sample_density placement condition rebuilds its density function, new noises included, for every position it tests. Build it once per world and sample that. Server, world generation.")
                .define("reuseSampledDensity", true), v -> lithostitchedReuseSampledDensity = v);
        gate(builder.comment("Biome injectors share density values within one biome lookup through a map keyed by the density function, and hashing one walks its whole tree. Key them by instance instead. Server, world generation.")
                .define("identityDensityValues", true), v -> lithostitchedIdentityDensityValues = v);
        gate(builder
                .comment("Check a biome injector's climate conditions before its density function conditions. Every condition has to hold, so a failing climate condition already decides the answer, and the density functions behind it are not computed for nothing.")
                .define("climateFirst", true), v -> lithostitchedClimateFirst = v);
        gate(builder.comment("Biome injectors sample the region of every biome cell, but only injectors with a region filter look at it. With none loaded, skip the sample. Server, world generation.")
                .define("skipUnusedRegions", true), v -> lithostitchedSkipUnusedRegions = v);
        gate(builder.comment("The all_of surface condition walks an array, and when all its parts are vanilla lazy conditions it keeps its answer until the column or block changes. Same surfaces. Server, world generation.")
                .define("fastAllOf", true), v -> lithostitchedFastAllOf = v);
        gate(builder.comment("When some biome injectors do have a region filter, work the region out only when one of them asks, once per biome cell. Same biomes. Server, world generation.")
                .define("lazyRegions", true), v -> lithostitchedLazyRegions = v);
        gate(builder.comment("Partial biome replacements: try only the ones that target the biome at hand (the others always say no), in the same order. Same biomes. Server, world generation.")
                .define("replaceByBiome", true), v -> lithostitchedReplaceByBiome = v);
        builder.pop();
    
        builder.comment("Chunk Sending patches.").push("chunksending");
        gate(
         builder.comment("Only keep a copy of each chunk's network packet while more than one player is online. Server.")
            .define("cacheOnlyWhenShared", true),
         v -> chunksendingCacheOnlyWhenShared = v
      );
        gate(builder
                .comment("Ticks between sweeps of Chunk Sending's expired chunk packet caches. Stock walks every cached chunk packet every server tick looking for ones older than five minutes. Sweeping once a second finds the same entries a moment later. 1 restores stock behaviour.")
                .defineInRange("cacheSweepInterval", 20, 1, 1200), 1, v -> chunksendingCacheSweepInterval = v);
        builder.pop();
        builder.comment("The Illusioner patches.").push("illusioner");
        gate(builder
                .comment("Skip the encounter manager tick while no Illusioner fight is running and nobody is waiting to be returned.")
                .define("skipIdleEncounterTick", true), v -> illusionerSkipIdleEncounterTick = v);
        builder.pop();
        builder.comment("Iceberg patches.").push("iceberg");
        gate(builder
                .comment("Remember the result of Iceberg's AzureLib class lookups in its armor layer hook. Client.")
                .define("cacheArmorClassLookup", true), v -> icebergCacheArmorClassLookup = v);
        builder.pop();
        builder.comment("Lodestone patches.").push("lodestone");
        gate(builder
                .comment("Only copy the depth buffer for Lodestone's deferred effects on frames where one of them was actually queued. Client.")
                .define("skipIdleDepthCopy", true), v -> lodestoneSkipIdleDepthCopy = v);
        builder.pop();
        builder.comment("KubeJS patches.").push("kubejs");
        gate(builder
                .comment("Skip KubeJS' world highlight pass (buffer clear, depth copy and outline shader) while nothing in the world is highlighted. Client.")
                .define("skipIdleHighlightPass", true), v -> kubejsSkipIdleHighlightPass = v);
        builder.pop();
    
        builder.comment("Does Potato Tick? patches.").push("doespotatotick");
        gate(
         builder.comment("Remember that an entity already has the mod's one-time update fix instead of reading the marker from its saved data on every tick.")
            .define("rememberUpdateFix", true),
         v -> doespotatotickRememberUpdateFix = v
      );
        builder.pop();

        builder.comment("Structure Essentials patches.").push("structureessentials");
        gate(
         builder.comment("Structure Essentials checks the final block of every jigsaw connector each time a structure piece is copied, by parsing the same block text again, which happens thousands of times while structures are laid out.")
            .define("checkFinalStateOnce", true),
         v -> structureessentialsCheckFinalStateOnce = v
      );
        builder.pop();

        builder.comment("Gnetum patches.").push("gnetum");
        gate(
         builder.comment("Resolve an event handler's mod id with one map lookup instead of a containsKey followed by a get.").define("singleModIdLookup", true),
         v -> gnetumSingleModIdLookup = v
      );
        builder.pop();
        builder.push("gnetum");
        gate(
         builder.comment("Answer gnetum's per element caching question once per tick instead of once per element per frame.")
            .define("memoCacheSettings", true),
         v -> gnetumMemoCacheSettings = v
      );
        builder.pop();
        
        builder.comment("Flywheel patches (Create's renderer).").push("flywheel");
        gate(
         builder.comment("Wake Flywheel's worker threads by parking and unparking them instead of a shared lock.")
            .define("parkWorkers", true),
         v -> flywheelParkWorkers = v
      );
        gate(
         builder.comment("Remember which Flywheel shader programs the game had to build (chests, bells, Create machines and so on) and build them again right after start-up, one per tick, starting on the title screen. Client.")
            .define("warmPrograms", true),
         v -> flywheelWarmPrograms = v
      );
        builder.pop();
    
        builder.comment("Guard Villagers patches.").push("guardvillagers");
        gate(builder
                .comment("Guards spawned with new villages read their biome from the chunk being generated instead of asking the server for it from a world generation thread.")
                .define("guardWorldgenVariant", true), v -> guardVillagersWorldgenVariant = v);
        gate(builder
                .comment("Ticks between a guard's searches for a shield guard to follow. Stock searches the area every tick. 1 restores stock behaviour.")
                .defineInRange("shieldFollowInterval", 10, 1, 100), 1, v -> guardvillagersShieldFollowInterval = v);
        builder.pop();

        builder.comment("Ars Elemental fixes.").push("arselemental");
        gate(builder.comment("Dripstone spikes and water jets do not save their spell, so after a world reload (or /summon) they crash the server on their next tick.")
                .define("spellEntityReloadGuard", true), v -> arselementalSpellEntityReloadGuard = v);
        builder.pop();

        builder.comment("Citadel patches (2).").push("citadel_tickrate");
        gate(builder.comment("Citadel resets the server tick rate at the start of every tick even when nothing changed, which recomputes tick timing and sends a ticking-state packet to every player 20 times a second.")
                .define("skipSameTickRate", true), v -> citadelSkipSameTickRate = v);
        builder.pop();

        builder.comment("Elysium API patches (2).").push("elysiumapi_transformers");
        gate(builder.comment("Keep each block's Elysium property transformer on the block itself instead of looking it up in a concurrent map on every block state check (is it air, does it random tick...).")
                .define("fastTransformerLookup", true), v -> elysiumapiFastTransformerLookup = v);
        builder.pop();

        builder.comment("More Quest Types patches.").push("morequesttypes");
        gate(builder.comment("Find quest-summoned entities for their floating texture from the client's flat entity list instead of collecting every entity within 128 blocks every frame. Client.")
                .define("flatSummonScan", true), v -> morequesttypesFlatSummonScan = v);
        builder.pop();

        builder.comment("Not Enough Animations patches (2).").push("notenoughanimations_freeze");
        gate(builder.comment("Check whether a player stands in powder snow once per player per tick instead of every frame. Client.")
                .define("freezeCheckPerTick", true), v -> notenoughanimationsFreezeCheckPerTick = v);
        builder.pop();

        builder.comment("Dungeon Now Loading leak fixes.").push("dungeonnowloading");
        gate(builder.comment("Forget Vertex Transmission links when the effect runs out or is cured (not only when the mob is removed), empty them when the server stops, and drop finished looping sounds that DNL never forgets, which held on to old worlds.")
                .define("leakGuard", true), v -> dungeonnowloadingLeakGuard = v);
        builder.pop();

        builder.comment("Memory leak fixes for other mods.").push("leaks");
        gate(builder.comment("Alex's Mobs keeps every server world in two static maps (whale spawner, world data) after the world is closed, so in singleplayer each world you leave stays in memory.")
                .define("alexsMobsWorldMaps", true), v -> alexsmobsLeakGuard = v);
        gate(builder.comment("Citadel keeps old client worlds alive in two ways: its guide books (Alex's Mobs animal dictionary...) keep the mobs they draw, and every Citadel model (all Alex's Mobs and Alex's Caves mobs) keeps the last mob it animated. Client.")
                .define("citadelBookEntities", true), v -> citadelLeakGuard = v);
        gate(builder.comment("Alex's Caves makes a new cave map renderer and 128x128 texture for every cave map item object it draws and never frees them. Client.")
                .define("alexsCavesCaveMaps", true), v -> alexscavesCaveMapRelease = v);
        gate(builder.comment("Xaero's Minimap remembers every world-map tile it drew the slime chunk overlay on and never forgets one, keeping unloaded map tiles in memory. Client.")
                .define("xaeroSlimeChunkTiles", true), v -> xaeroSlimeSeedsLeakGuard = v);
        gate(builder.comment("More Quest Types keeps each player's last few hits, casts and interactions forever, with the mobs, items and old player objects they mention.")
                .define("moreQuestTypesEventBuffers", true), v -> morequesttypesBufferSweep = v);
        gate(builder.comment("Models and renderers that remember the last mob they drew (every Citadel model for Alex's Mobs and Alex's Caves, Bosses of Mass Destruction's boss lights, Corpse's renderer) keep that mob's old client world alive after you leave or change dimension. Client.")
                .define("forgetOldWorldMobs", true), v -> clientUnloadRelease = v);
        gate(builder.comment("Majrusz's Difficulty keeps the last player its phantom check looked at, after they leave or respawn.")
                .define("majruszPhantomPlayer", true), v -> majruszsdifficultyForgetPhantomPlayer = v);
        gate(builder.comment("EEEAB's Immortal boss keeps players who logged out or respawned in its target list while it lives. Drop them when a player leaves or respawns.")
                .define("eeeabImmortalTargets", true), v -> eeeabsmobsBossTargetRelease = v);
        gate(builder.comment("EMI Loot keeps the last world's loot tables and registries in memory after it closes. Drop them when the server stops (they are rebuilt on the next load).")
                .define("emiLootServerData", true), v -> emiLootServerData = v);
        gate(builder.comment("Enderscape: forget players who died or left the End from the structure music maps instead of keeping them until the server stops.")
                .define("enderscapeMusicPlayers", true), v -> enderscapeMusicPlayerLeak = v);
        builder.pop();

        builder.comment("Iron's Spells 'n Spellbooks recipe viewer memory (client).").push("ironsspellbooks_recipes");
        gate(builder.comment("The Arcane Anvil recipe pages build separate spell data for every spell, level and weapon.")
                .define("sharedScrollData", true), v -> isbSharedRecipeScrolls = v);
        builder.pop();

        builder.comment("Too Many Recipe Viewers (client).").push("toomanyrecipeviewers");
        gate(builder.comment("Build each JEI-plugin recipe slot's item list once instead of several times per slot every frame; rebuilt when the slot's contents change.")
                .define("slotStackMemo", true), v -> tmrvSlotStackMemo = v);
        gate(builder.comment("After EMI's recipe bake, TMRV keeps a rebuilt copy of every JEI recipe's inputs and outputs behind soft references, which with a large heap are never cleared (over 100 MB in big packs). Keep only this many recently used copies and rebuild the rest when they are needed again. 0 keeps TMRV's own cache.")
                .defineInRange("rebuiltRecipeCache", 256, 0, 65536), 0, v -> tmrvRebuiltRecipeCache = v);
        builder.pop();

        builder.comment("ImmediatelyFast patches (client).").push("immediatelyfast");
        gate(builder.comment("Work out each render layer's draw order once instead of on every comparison while sorting a batch. Same order.")
                .define("layerOrderCache", true), v -> immediatelyfastLayerOrderCache = v);
        builder.pop();

        builder.comment("Placebo patches.").push("placebo");
        gate(builder.comment("Hash item components for Placebo's item caches (used by Apotheosis affixes and others) without a stream and array per lookup.")
                .define("hashComponents", true), v -> placeboHashComponents = v);
        builder.pop();

        builder.comment("Konkrete patches (client).").push("konkrete");
        gate(builder.comment("Don't start Konkrete's volume watcher thread (wakes every 100 ms forever) until something actually registers a Konkrete sound.")
                .define("deferVolumeThread", true), v -> konkreteDeferVolumeThread = v);
        builder.pop();

        builder.comment("Sound Physics Remastered patches (client).").push("soundphysics");
        gate(builder.comment("Sound rays skip straight through air blocks and look each block up once instead of twice. Same results.")
                .define("fastRaycast", true), v -> soundphysicsFastRaycast = v);
        gate(builder.comment("Remember the last chunk a sound ray was in instead of building a key and hashing it for every block.")
                .define("lastChunk", true), v -> soundphysicsLastChunk = v);
        builder.pop();

        builder.comment("Malum patches.").push("malum");
        gate(builder.comment("Don't create, tick and save Malum's soul, curio, touch of darkness and geas data on every mob until it's actually used.")
                .define("idleLivingTick", true), v -> malumIdleLivingTick = v);
        builder.pop();

        builder.comment("Eidolon: Repraised patches.").push("eidolon");
        gate(builder.comment("Check whether a mob is a thrall without creating an empty data tag on every mob that gets targeted.")
                .define("thrallCheck", true), v -> eidolonThrallCheck = v);
        gate(builder.comment("Only scan armor for Bonelord armor on the ticks where Eidolon uses the result (every 120 ticks).")
                .define("boneArmorScan", true), v -> eidolonBoneArmorScan = v);
        builder.pop();

        builder.comment("Enderscape patches.").push("enderscape");
        gate(builder.comment("Look up Enderscape's block sound overrides in one cached step instead of scanning an ever-growing list on every footstep, place and break. Same sounds.")
                .define("soundTypeCache", true), v -> enderscapeSoundTypeCache = v);
        gate(builder.comment("For structure music, only check the structures that actually have a piece in the player's chunk instead of every structure in the game. Same music.")
                .define("structureMusicScan", true), v -> enderscapeStructureMusicScan = v);
        builder.pop();

        builder.comment("Blur+ patches (client).").push("blur");
        gate(builder.comment("Stop Blur+ from writing several debug log lines on every frame.")
                .define("frameLogging", true), v -> blurFrameLogging = v);
        builder.pop();

        builder.comment("Structurify patches.").push("structurify");
        gate(builder.comment("Entries in Structurify's terrain height cache per world generation thread. Structurify keeps 16384 on every thread, which with C2ME's many workers adds up to tens of megabytes. 0 keeps Structurify's size.")
                .defineInRange("heightCacheSize", 4096, 0, 65536), 0, v -> structurifyHeightCacheSize = v);
        gate(builder.comment("Empty each thread's Structurify height cache after leaving a world, instead of keeping the old world's generator alive through it until that thread generates again.")
                .define("heightCacheWorldReset", true), v -> structurifyHeightCacheWorldReset = v);
        builder.pop();

        builder.comment("Aquamirae patches.").push("aquamirae");
        gate(builder.comment("Fixes empty chunks in world generation (for example in the middle of Alex's Caves' Primordial Caves) when Aquamirae is installed.")
                .define("lakeIceWorldgenFix", true), v -> aquamiraeLakeIceRegionFix = v);
        builder.pop();

        builder.comment("Obscure Tooltips patches (client).").push("obscure_tooltips");
        gate(builder.comment("With Lodestone mods (like Malum), glowing items leave their purple sparkles stuck far away from an Obscure tooltip, usually at the bottom right of the screen.")
                .define("noMisplacedIconParticles", true), v -> obscureTooltipsNoIconParticles = v);
        builder.pop();

        builder.comment("Mowzie's Mobs patches.").push("mowziesmobs");
        gate(builder.comment("Don't create, tick and save Mowzie's three data objects on every living entity until something Mowzie-related actually needs them (frozen, a Mowzie mob, a player).")
                .define("idleEntityData", true), v -> mowziesmobsIdleEntityData = v);
        gate(builder.comment("Mowzie gives every animal five and every villager four goals to flee from its mobs, each searching the area on its own. Share one search per mob and tick, and stop when no Mowzie mob is near. Same results. Server.")
                .define("sharedThreatScan", true), v -> mowziesmobsSharedThreatScan = v);
        gate(builder.comment("Tamed animals don't flee from Mowzie mobs; check that before searching for one. Server.")
                .define("tamedAvoidFirst", true), v -> mowziesmobsTamedAvoidFirst = v);
        gate(builder.comment("Umvuthana and Elokosa followers without their leader look it up by id instead of listing every entity within 32 blocks every tick. Same rules. Server.")
                .define("leaderById", true), v -> mowziesmobsLeaderById = v);
        gate(builder.comment("Mowzie's path shortcut check keeps each block's path type for the length of one check instead of working it out again for every node. Server.")
                .define("shortcutPathTypes", true), v -> mowziesmobsShortcutPathTypes = v);
        gate(builder.comment("Don't draw the Elokosa's transformation layer while it is fully transparent. Client.")
                .define("skipBlankElokosaTransform", true), v -> mowziesmobsSkipBlankElokosaTransform = v);
        gate(builder.comment("Skip the Elokosa's walk and run cycles that have weight zero (they move nothing). Client.")
                .define("skipWeightlessElokosaCycles", true), v -> mowziesmobsSkipWeightlessCycles = v);
        gate(builder.comment("Keep one glow and solar flare render type per texture instead of building a new one every frame. Client.")
                .define("cacheEffectRenderTypes", true), v -> mowziesmobsCacheEffectRenderTypes = v);
        gate(builder.comment("Skip the per-frame search for camera shake entities when the client level has none. Client.")
                .define("cacheCameraShakeScan", true), v -> mowziesmobsCacheCameraShakeScan = v);
        gate(builder.comment("Look bones and animation controllers up without GeckoLib's Optional. Same bones. Client.")
                .define("leanBoneLookup", true), v -> mowziesmobsLeanBoneLookup = v);
        gate(builder.comment("Build Mowzie's glow and solar flare render types once per texture instead of every frame, so drawing can stay batched.")
                .define("renderTypeCache", true), v -> mowziesmobsRenderTypeCache = v);
        gate(builder.comment("Read each terrain column once while looking for a Wroughtnaut chamber spot instead of rebuilding about 2000 of them. Same chambers.")
                .define("shareChamberColumns", true), v -> mowzieShareChamberColumns = v);
        builder.pop();

        builder.comment("GeckoLib patches. These leave alone the parts GeckoLib Better FPS already changes.").push("geckolib");
        gate(builder.comment("Build GeckoLib's built-in easing curves once instead of for every bone, axis and frame, and run them without boxed numbers. Same results.")
                .define("easingCurves", true), v -> geckolibEasing = v);
        gate(builder.comment("Find the current keyframe without an iterator or a throwaway wrapper object. Same results.")
                .define("keyframeLookup", true), v -> geckolibKeyframeLookup = v);
        gate(builder.comment("With Sodium, write each model cube into the buffer in one batch instead of one call per corner.")
                .define("fastCubeWrite", true), v -> geckolibFastCubeWrite = v);
        gate(builder.comment("Remember which bone each name points to per model instead of searching the whole bone tree every time a mod asks for one. Same bones.")
                .define("cacheBoneLookup", true), v -> geckolibCacheBoneLookup = v);
        gate(builder.comment("GeckoLib reads every keyframe of every animation file into three keyframe objects, each with its own empty easing list, even when they repeat ones already loaded. Client.")
                .define("shareAnimationData", true), v -> geckolibShareAnimationData = v);
        builder.pop();

        builder.comment("The Undergarden patches.").push("undergarden");
        gate(builder.comment("Rotspawn scan ~10,000 blocks every 2 seconds for repellents. Skip the scan when no chunk section nearby can contain one (checked from each section's block list).")
                .define("rotspawnRepelCheck", true), v -> undergardenRepelPaletteCheck = v);
        gate(builder.comment("Scintlings fire a mob griefing event every tick. Only fire it when there is room to leave goo. Same goo.")
                .define("scintlingGooCheck", true), v -> undergardenScintlingGooCheck = v);
        gate(builder.comment("Fix: Munchers ignore the mobGriefing rule when bumping into blocks sideways. Make them respect it.")
                .define("muncherRespectsMobGriefing", true), v -> undergardenMuncherGriefing = v);
        gate(builder.comment("Every living entity sends its Utheric infection to nearby players once a second, even at zero.")
                .define("skipCleanInfectionSync", true), v -> undergardenSkipCleanInfectionSync = v);
        builder.pop();

        builder.comment("Swinging Lanterns patches. Need Sodium.").push("swinginglanterns");
        gate(builder.comment("Blocks (measured flat, ignoring height) beyond which hanging lanterns stop swinging and are drawn as plain blocks in the chunk mesh. Swinging Lanterns draws every hanging lantern one by one each frame up to the edge of the render distance, where the swing can't be seen. Lanterns crossing this distance rebuild their chunk section once. 0 keeps every lantern swinging.")
                .defineInRange("staticBeyond", 48, 0, 512), 0, v -> swinginglanternsStaticBeyond = v);
        gate(builder.comment("Its debug overlay check on every render stage uses reflection; on NeoForge 1.21.1 the answer is always no, so it is worked out once. Works without Sodium too.")
                .define("cheapDebugStageCheck", true), v -> swinginglanternsCheapDebugStageCheck = v);
        builder.pop();

        builder.comment("Bye Pregen patches.").push("byepregen");
        gate(builder.comment("Read the chunk section a feature check needs through the generation region class instead of through the interface Bye Pregen adds to it.")
                .define("directSectionLookup", true), v -> byepregenDirectSectionLookup = v);
        builder.pop();

        builder.comment("Spelunkery patches.").push("spelunkery");
        gate(builder.comment("Stone stripes read two cellular noises at the same point for every underground stone block, and both run the same cell search.")
                .define("sharedCellularSearch", true), v -> spelunkerySharedCellularSearch = v);
        gate(builder.comment("Stone stripes ask for the biome list and block tags of every block from the bottom of the world to the surface.")
                .define("stripeLookupMemo", true), v -> spelunkeryStripeLookupMemo = v);
        gate(builder.comment("Stone stripes read the biome of every block they walk; read it once per 4x4x4 biome cell. Same stripes. Server, world generation.")
                .define("stripeQuartBiome", true), v -> spelunkeryStripeQuartBiome = v);
        gate(builder.comment("Stone stripes: every stripe feature reads the same warped cellular noise, so compute it once per block per chunk and share it, and check a feature's height filter before its noise. Same stripes.")
                .define("shareStripeNoise", true), v -> spelunkeryShareStripeNoise = v);
        builder.pop();

        builder.comment("Perception patches (client).").push("perception");
        gate(builder.comment("Remember parsed trail colors and skip the nearest-player search when the trail's backward shift is 0.")
                .define("trailWork", true), v -> perceptionTrailColors = v);
        builder.pop();

        builder.comment("Shoulder Surfing adaptive crosshair (client).").push("shouldersurfing_patterns");
        gate(builder.comment("Compile each adaptive crosshair item pattern and parse each item property id once, instead of on every check.")
                .define("patternMemo", true), v -> shouldersurfingPatternMemo = v);
        builder.pop();

        builder.comment("More Culling patches (client).").push("moreculling");
        gate(builder.comment("Keep each block state's \"can't cull against\" answer per side instead of checking the \"don't cull\" block tag for every face meshed. Answers are thrown away when tags or the world renderer reload. Same culling.")
                .define("cacheCantCull", true), v -> morecullingCacheCantCull = v);
        gate(builder.comment("Keep More Culling's face test answers (two block states and a side) in a small per-thread table instead of its shared map, which builds a key and reorders itself on every face meshed. Same culling.")
                .define("cacheFaces", true), v -> morecullingCacheFaces = v);
        builder.pop();

        builder.comment("Continuity patches (client).").push("continuity");
        gate(builder.comment("Continuity's connected and emissive texture passes make a thread-safe random for every block they mesh. Give them vanilla's single-threaded one, which runs the same generator. Same models.")
                .define("plainRandom", true), v -> continuityPlainRandom = v);
        gate(builder.comment("Emissive textures: check a block model's textures for an emissive one before copying all its quads, and skip the work for models without any (almost all of them). Same models.")
                .define("skipPlainEmissive", true), v -> continuitySkipPlainEmissive = v);
        builder.pop();

        builder.comment("Iris patches (client).").push("iris");
        gate(builder.comment("Reuse last frame's order of translucent entity layers while the layers drawn and their order of use are the same. Same order.")
                .define("cacheTranslucencyOrder", true), v -> irisCacheTranslucencyOrder = v);
        gate(builder.comment("Add up the memory of the entity batch buffers every 32nd batch instead of every batch; it only picks how soon unused buffers are freed.")
                .define("sparseClearTimeSize", true), v -> irisSparseClearTimeSize = v);
        builder.pop();

        builder.comment("fzzy_config patches (client).").push("fzzyconfig");
        gate(builder.comment("Conditional settings (Subtle Effects uses many) run all their conditions on every read. On the render thread keep the answer for the rest of the frame.")
                .define("frameConditionMemo", true), v -> fzzyconfigFrameConditionMemo = v);
        builder.pop();

        builder.comment("Eternal Starlight patches.").push("eternalstarlight");
        gate(builder.comment("Its accessory layers ask every humanoid mob's armor for accessories each frame. Armor without the accessories component gets its empty answer without building a stream.")
                .define("skipPlainAccessoryStacks", true), v -> eternalstarlightSkipPlainAccessoryStacks = v);
        builder.pop();

        builder.comment("Subtle Effects patches (client).").push("subtleeffects");
        gate(builder.comment("Remove finished effect tickers in one pass instead of searching the whole list for each one.")
                .define("tickerRemoval", true), v -> subtleeffectsTickerRemoval = v);
        gate(builder.comment("The inner range check right after the outer one only measures distance (the chunk was just checked).")
                .define("rangeOnce", true), v -> subtleeffectsRangeOnce = v);
        gate(builder.comment("Reuse one random generator for the Nether geyser roll instead of making several per animated block. Same geysers.")
                .define("geyserRandom", true), v -> subtleeffectsGeyserRandom = v);
        gate(builder.comment("Only look for a chest block entity at blocks that can have a block entity.")
                .define("chestLookup", true), v -> subtleeffectsChestLookup = v);
        gate(builder.comment("Skip the steaming/boiling water checks when both are turned off in Subtle Effects (the default).")
                .define("idleWater", true), v -> subtleeffectsIdleWater = v);
        gate(builder.comment("Skip lava spark neighbour checks for lava covered from above, where Subtle Effects spawns nothing anyway.")
                .define("coveredLava", true), v -> subtleeffectsCoveredLava = v);
        gate(builder.comment("Look up the biome of each animated block once and share it between vanilla, biome particles and fireflies.")
                .define("sharedBiome", true), v -> subtleeffectsSharedBiome = v);
        builder.pop();

        builder.comment("Redomesticate patches.").push("redomesticate");
        gate(builder.comment("Redomesticate checks whether a mob is tamed several times per tick for every mob.")
                .define("fastTamedCheck", true), v -> redomesticateFastTamedCheck = v);
        builder.pop();

        builder.comment("Majrusz's Difficulty patches.").push("majruszsdifficulty");
        gate(builder.comment("The mob cap per category is asked for every chunk while spawning, and Majrusz's Difficulty answers each ask by dispatching an event.")
                .define("spawnLimitMemo", true), v -> majruszsdifficultySpawnLimitMemo = v);
        gate(builder.comment("Majrusz's Difficulty builds a spawn-rate event per chunk and mob category every tick, and each one searches for the nearest player, which none of its listeners use.")
                .define("skipSpawnRatePlayerScan", true), v -> majruszsdifficultySkipSpawnRatePlayerScan = v);
        builder.pop();
    }

    public static void onLoad(ModConfigEvent.Loading event) {
        bake();
    }

    public static void onReload(ModConfigEvent.Reloading event) {
        bake();
    }

    public static void setFastBiomeBlend(boolean value) {
        vanillaFastBiomeBlend = masterEnabled && value;
        if (SPEC.isLoaded()) {
            fastBiomeBlendValue.set(value);
        }
    }

    public static void save() {
        if (SPEC.isLoaded()) {
            SPEC.save();
        }
    }

    private static void bake() {
        if (!SPEC.isLoaded()) {
            return;
        }
        for (Runnable baker : BAKERS) {
            baker.run();
        }
    }
}
