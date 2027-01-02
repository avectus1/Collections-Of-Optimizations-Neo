# Changelog

By avectus1

## 1.2.8
- Biolith: the biome lookup cache works again with Biolith installed. Biolith answers every overworld lookup from its own early return, so the cache never saw a lookup; it now sits outside Biolith's hook.
- Biolith: its best and second-best biome search runs over CoO's flat copy of the biome tree, in Biolith's exact order with its exact rules, about 30% cheaper. Each tree is checked against Biolith's own search before it is used, and 3.6 million lookups in a test world gave the same answers.
- Lithostitched: biome injector checks look at climate conditions before density function conditions, so a failing climate condition skips the density functions behind it. Same answers.
- Lithostitched: CoO's own hooks in the biome injector no longer create a throwaway object on every biome cell.
- YUNG's API: its terrain adaptation rebuilt every structure piece's padded box (up to four new objects per piece) for every density sample, about a hundred thousand samples per chunk. CoO works the boxes out once per chunk and skips the work in chunks with no YUNG pieces nearby. Checked against YUNG's own code on 21 million samples around a Better Strongholds stronghold: bit-identical. New option: `yungsapi.cacheBeardifierBoxes`
- Citadel: the surface rules mods register with Citadel (Alex's Caves' cave biomes) are each a biome test that every block of every chunk ran through. CoO looks the block's biome up once and runs only that biome's rules, then the overworld's. 12 million blocks checked against Citadel's own rules: identical. New option: `citadel.biomeDispatchSurfaceRules`
- Alex's Caves: every entity looked for moving blocks (magnet blocks, falling trees) around itself on every move. CoO keeps a count per level and skips the search when there are none. New option: `alexscaves.skipMovingBlockSearch`
- Mowzie's Mobs: the five "flee from Mowzie mobs" goals on every animal (four on villagers) share one search per mob and tick; tamed animals don't search at all; followers find their lost leader by id instead of listing every entity within 32 blocks every tick; the path shortcut keeps path types for one check; the Elokosa skips its invisible transformation layer and its weightless walk cycles. New options in `mowziesmobs`
- Soulslike Weaponry: the Chungus timer check on every entity every tick no longer creates and saves a data tag on every entity; the posture, target posture and frost bars are sent only when they change (and every 5 seconds) instead of every tick; the posture/bleed/frost tick skips mobs that have none of them. New section: `soulsweapons`
- Mobs: target and flee goals ("attack the nearest villager", "flee from wolves") skip their search when the whole level holds none of that kind of mob. About 30 thousand skipped searches checked in a test: all would have found nothing. New option: `vanilla.classPresenceGoals`
- Mobs: a stuck mob that can't find a path to the same place three times in a row without moving waits a little (10 to 80 ticks) before searching again. New option: `vanilla.pathfindingBackoff`
- Villagers keep the weighted list of their gossip between talks until it changes. Same picks. New option: `vanilla.gossipTransferCache`
- Removing an effect a mob doesn't have returns right away instead of posting NeoForge's effect removal event first. New option: `vanilla.skipAbsentEffectRemoval`
- Deeper and Darker: the block break handler returns at once for blocks it doesn't handle.
- Fixed: reused chunk inflaters never came back with C2ME (it opens chunk reads on its storage threads and closes them on its workers), so every chunk read still made and destroyed one. The pool is now shared between threads.
- Chunk meshing: More Culling's face cache (and Spelunkery's stripe noise in worldgen) no longer go through ThreadLocal on every lookup. Sodium's chunk builder threads carry so many thread locals that each lookup walked a long chain of collisions; in a profile that was about 15% of chunk meshing.
- Enderscape: the sound type cache also works with the 1.21.1 Enderscape backport, and the patches for the official Enderscape no longer log missing-class warnings when the backport is installed.
- Soulslike Weaponry: finds its entity data field reliably (it was not found in some modpacks, which turned those patches off).
- Fixed: CoO's counts of Aquamirae Shellbacks, Withers (Wither Reincarnated) and Qliphoth Awakening boss spawners could drop to zero while one was still there, after its chunk went out of range and came back (NeoForge calls "removed from level" then but not "added" again). Those patches could then skip a check they needed, like hitting a Shellback's parts. They now count from the level's own tracking, which always comes in pairs.
- Cataclysm: Deeplings ran a collision check every tick on the client only to set the same swim state and size again. CoO skips it when both are already right. New option: `cataclysm.leanDeeplingSwimRefresh`
- Mowzie's Mobs: glow and solar flare render types are kept per texture instead of being built every frame. New option: `mowziesmobs.cacheEffectRenderTypes`
- Mowzie's Mobs: the per-frame search for camera shake entities is skipped when there are none in the level. New option: `mowziesmobs.cacheCameraShakeScan`
- Mowzie's Mobs: bone and animation controller lookups skip GeckoLib's Optional. Same bones. New option: `mowziesmobs.leanBoneLookup`
- Vanilla: model parts reuse one rotation object on the render thread instead of making one per part. Turns itself off with Sodium or Embeddium, which already do this. New option: `vanilla.reuseModelPartRotation`
- Alex's Caves: every frame it listed every mob within 64 blocks of the camera to look for ones that shake the screen. CoO skips that when there are none in the level (needs MixinSquared). New option: `alexscaves.skipCameraShakeScan`
- Iris: every entity batch (several per frame) added up the memory of every buffer just to pick how soon unused buffers get freed. Now it adds it up every 32nd batch. New option: `iris.sparseClearTimeSize`
- Curios: searching curios by item (relics and More Relics ask several times every frame for their HUD) printed the item's whole default stack into a text key on every call, even when the answer was already cached for that tick. The key is now made once per item, and a wearer who surely has no such curio gets the empty answer right away. New option: `curios.cacheItemKeys`
- Celestisynth: its invisibility check (asked many times per entity per frame) no longer goes through an Optional, an AtomicBoolean and a lambda, and no longer creates its data on every living entity it is asked about. Same answers. Needs MixinSquared. New option: `celestisynth.leanInvisibility`
- Dynamic Crosshair: the crosshair is drawn in two halves, and each half clears a screen-sized framebuffer and draws it over the screen every frame. The second half is skipped when the crosshair has nothing in it, which is most crosshairs; the screen looks the same. New option: `dynamiccrosshair.skipEmptyHalf`
- Swinging Lanterns: on every render stage it used reflection to check for a debug stage that never comes on NeoForge 1.21.1. That check is now worked out once. New option: `swinginglanterns.cheapDebugStageCheck`
- Xaero's minimap and world map: the per-frame config memory now keeps answers for each profile separately (asking about a second profile used to wipe it) and also remembers the current profile for the frame.

Some of the ideas above come from Mowzie's Mobs Optimization, Alex's Caves Optimization and Citadel Optimization (HP), Overlooked Optimizations and Bons and Furious. The code is CoO's own.

Ported from Collections of Optimizations 6.0.20 for Forge:
- Simply Swords: every server tick, in every dimension, it looked for an active Hivemind swarm by walking every entity in the level. CoO skips that walk when the level has none of Simply Swords' bees (counted from the level's entity tracking). New option: `simplyswords.skipSwarmScanWithoutBees`
- FDLib: finished music sources were checked through OpenAL on the render thread every frame, while the sound thread used OpenAL too. The check now runs on the sound thread a few times a second, and only when there is something to check. New option: `fdlib.sweepSourcesOnSoundThread`
- Parked block entities (in loaded chunks that do not tick) only look at their chunks again when a chunk starts or stops ticking, and once a second anyway, instead of every tick. They still start again on the very next tick. New option: `vanilla.unparkOnTickingChange`
- Hedge's Bestiary: eggs no longer resend themselves to every nearby player (and rebuild their chunk on the client) every tick while hatching; the Dawn Dove and Zappet stop rebuilding their navigation every tick before their first flight; the tempt goal checks taming before searching for players; the Zappet beam render type is built once; Tearacudas and the mod's predators scan for threats and prey less often (configurable). New section: `hedgesbestiary`
- Luminous Beasts: mobs skip the size refresh at the end of every tick when nothing changed; model locations and finished animations are reused instead of rebuilt every frame; the animation sync handler turns away every other entity with one check; the Tree Ent and boat handlers build their tags once. New section: `luminousbeasts`
- Lootr: loot chests in chunks the server still holds but has not finished loading (generated ahead by C2ME or ByePregen, or passed during a fast flight) are no longer forgotten after a few seconds; Lootr keeps waiting for them. And when a chunk becomes a full chunk after it loaded, Lootr now counts it as loaded; before, every loot chest within two chunks of it waited until a player opened it (Lootr's "emergency conversion").

## 1.2.7
- Continuity: fixed the game failing to start with the official Continuity build for NeoForge (the one that runs through Sinytra Connector). The emissive skip from 1.2.6 is made for the ContinuityNeoForge port, and is now left out when that port is not installed.

## 1.2.6
- Twilight Forest: fixed a crash when rendering the Naga (and other multipart bosses). The entity renderer cache remembered the renderer from the dispatcher's map by entity type, but mods can answer differently for some entities (the Naga's segments share its type and get their own renderer), so a segment got the body's renderer. It now remembers the renderer the game actually returned, and leaves parts of multipart entities alone
- More Culling: its face test between two block states keeps its answers in a small per-thread table instead of a shared map that built a key object and reordered itself on every face meshed. The face test costs about 80% less and More Culling's whole side check about 30% less while building chunk meshes. Same culling, checked on 960,000 face decisions over every block state. New option: `moreculling.cacheFaces`
- Lithostitched: partial biome replacements remember the last biome they were asked about, and a single replacement now also goes through the per-biome list, so most biome cells skip its biome check. Same biomes, checked with one and several partial replacements
- Continuity: emissive textures cost about 80% less while building chunk meshes. For every block, Continuity copied all the quads of its model into a collector just to find out whether one of them had an emissive texture, which almost none do. CoO now looks at the quads' textures first and skips the copying when none is emissive. Same models: compared quad by quad on 3,360 blocks, emissive ones included. New option: `continuity.skipPlainEmissive`
- Spelunkery: stone stripes cost about a quarter less to generate. Its nine or so stripe features each computed the same warped cellular noise and read the same biome for every block of the chunk; both are now worked out once per chunk and shared between them. Features with a height filter also check it before computing any noise, instead of after. Same stripes: checked in game against fresh noise and biome reads (over 72 million biome reads and 229,000 noise reads, no differences). New option: `spelunkery.shareStripeNoise`

## 1.2.5
- Create: Aeronautics (and anything drawn through a Veil shader program): fixed Levitite and other Veil-rendered blocks turning black (issue #3). The shader sampler patch skipped textures a shader didn't list, but Veil's shader wrapper keeps its textures itself and lists none, so it never got the block texture. The patch now only touches vanilla's own shader class
- AsyncParticles 21.1.5 alphas: fixed a crash on startup. Those versions moved the class CoO's block entity patch called and keep block entity reads safe on their own, so the patch is now only used with older AsyncParticles versions that still have it
- Generator Accelerator 2: CoO now leaves the world generation hooks Generator Accelerator 2 reported conflicts on to it (noise surface levels, beardifier, geodes, ores, sculk, trees, biome lookups, climate sampling, palette copies, chunk saving, column heights, structure ring placement and tag checks), so its own optimizations stay on (issue #4). Checked with Regions Unexplored, TerraBlender, Alex's Caves and Lithostitched: no conflicts left in its log and identical surfaces over 1024 chunks

## 1.2.1
- Works with Unium 2.1. Unium rewrites some of the same code as CoO; with Unium installed CoO now leaves these to it: surface rule biome dispatch (both replaced the same method, so Mixin dropped Unium's), the entity fire scan (Unium needs it for its flight chunk handling) and the single value palette lookup. Checked with Unium, Regions Unexplored, TerraBlender, Alex's Caves and Lithostitched: identical surfaces over 1024 chunks with and without CoO, and no mixin conflicts left in the log

### Ported from Collections of Optimizations
- Cognition: its tooltip listener skips items from other mods (it built and resolved a translated description for every item you hovered). Bibliophage remembers which block each block becomes instead of testing every infecting recipe each time it spreads (thrown away when recipes reload; same results for every block), and no longer spreads on the client, which only guessed what the server sends anyway. Experience fountains and obelisks find nearby players from the player list
- Snuffles: frosty fluff carpets test the entity on them directly instead of collecting every entity around, the Snuffle model stops building its list of body parts for every Snuffle drawn, and only the server counts down a sheared Snuffle's fluff regrowth
- Iron's Spells 'n Spellbooks: mobs that can't cast share one empty spell data instead of getting a new one each time a render layer asks (every mob in view, every frame). Same data
- The other patches from the original for mods in this range (Farmer's Delight, JEI, Regions Unexplored, Bosses of Mass Destruction, Entity Texture Features) target code those mods have since changed or fixed themselves on 1.21.1, so they are not needed

## 1.2.0

### Fixes
- Scorched Guns (and any GeckoLib mod): fixed wrong first-person arm poses, such as huge boxes or floating arms with the Marlin and Combat Shotgun (issue #2). GeckoLib's keyframes count as equal when only their hash codes match, so CoO's animation data sharing (`geckolib.shareAnimationData`) could hand out a different keyframe whose hash happened to collide. Keyframes are now matched by comparing every value
- GeckoLib bone lookup cache (`geckolib.cacheBoneLookup`): a bone name that is not found is no longer remembered, so a bone a mod adds to a model later is still found
- Works with the unofficial ports of Alex's Mobs, Alex's Caves and Citadel by Raguto. Before, the game crashed on startup with Alex's Mobs (Unofficial Port), because it adds its mob goals when a mob joins the level instead of when it spawns, and with Citadel (Unofficial Port), which leaves most of its own mixins out of its config. Patches that hook into another mod's mixin are now only applied when that mod registers it
- Alex's Caves: the unlisted dimension skip turns itself off when a cave biome has an empty dimension list, which the unofficial port reads as every dimension. Also checked against Dimensions of Alex's Caves (Unofficial Port): its dimensions are not in Alex's Caves' lists, so Alex's Caves changes nothing there either way
- Works with Alex's Mobs Continued. Before, the world crashed as soon as a mob spawned ("Exception ticking world", `ci` is null), because Continued turned Alex's Mobs' event handlers from static methods into instance methods. CoO now checks which kind the installed Alex's Mobs uses and applies the matching patch
- Works with Alex's Caves Continued. Before, the world crashed on the first tick of any item or mob near magnets (`NoSuchFieldError: ATTRACTING_MAGNETS`), because Continued stores its magnet POI types differently. The magnet patch now looks them up by id
- With Unium installed, the tag check patch (`vanilla.numberTagChecks`) is no longer applied. Both patch the same line, so Mixin skipped CoO's with a warning in the log; Unium already does the same job
- With Born in Chaos Optimizer installed, CoO leaves its Born in Chaos model location cache to it (both did the same thing, and the log got a mixin conflict warning for every model)
- Works with Lomka 1.0. Before, the game crashed on startup, or hung while loading a world, because Lomka rewrites some of the methods CoO patches (zip pack paths, goal selector ticks, camera fluid check, Cursor3D, entity movement deltas). With Lomka installed CoO leaves those to Lomka, which does the same job there

### New option
- `vanilla.noBossFog` (off by default): removes the thick purple fog that the Ender Dragon's boss bar adds during the fight. Client side. A look change, so the master switch doesn't turn it off

### Swinging Lanterns (with Sodium)
- Hanging lanterns farther than `swinginglanterns.staticBeyond` blocks (48 by default, measured flat) stop swinging and go back into the chunk mesh as plain blocks. Swinging Lanterns draws every hanging lantern one by one each frame out to the edge of the render distance; with 400 lanterns in view the time spent drawing them went from about 45 to 8 ms per second. A lantern crossing the line rebuilds its chunk section once. 0 keeps every lantern swinging

### Performance
- More Culling: each block state keeps its "can't cull against" answer per side instead of checking the "don't cull" block tag for every face meshed (about a tenth of chunk meshing in a real profile). Answers are thrown away when tags or the world renderer reload. Checked on 960,000 face decisions over every block state: identical (`moreculling.cacheCantCull`)
- Faster checks for big tags: a tag with more than 8 entries is checked with one bit lookup instead of a binary search. Same answers, checked against millions of lookups
- Swinging Lanterns far lantern LOD with Sodium: the chunk mesher no longer sets and clears a thread-local for every block it draws, and the per-block hooks make no wrapper objects. Same lanterns end up in the mesh
- Entity renderers: each mob keeps the renderer it got last time instead of looking it up in the renderer map every frame. Players are left alone (their skin can change), and the cache is dropped when resource packs reload. New option: `vanilla.cacheEntityRenderers`
- Shaders: the default textures are no longer set on samplers a shader doesn't have, or set again when they are already there. New option: `vanilla.skipUnusedShaderSamplers`
- Lithostitched: the `sample_density` placement condition built its density function again for every feature it checked; it now builds it once per world. The biome injector also looks up its density values by object instead of hashing the whole density function each time. Same features and biomes, checked against a world generated without the patch. New options: `lithostitched.reuseSampledDensity`, `lithostitched.identityDensityValues`
- Iris: with a shader pack on, the order of translucent entity layers was worked out again every frame (a graph search). It's now reused while the layers drawn are the same as last frame. Same order, checked against the stock path on 3000 frames. New option: `iris.cacheTranslucencyOrder`
- fzzy_config: conditional settings (Subtle Effects reads many of them per effect and per particle) ran all their conditions on every read. On the render thread the answer is kept for the rest of the frame. New option: `fzzyconfig.frameConditionMemo`
- Chunk saving: each block state in a section's palette is turned into NBT once and then copied, instead of going through the block state codec every time. Lighter autosaves (it showed up under Bye Pregen in profiles). Same saved sections, checked chunk by chunk. New option: `vanilla.cacheStateTags`
- Spelunkery: stone stripes read the biome once per 4x4x4 biome cell instead of once per block they walk (the biome can only change between cells). Same stripes. New option: `spelunkery.stripeQuartBiome`
- Lithostitched: biome injectors sampled a region density function for every biome cell, and Lithostitched's own data puts every biome in a region, but the answer is only used by injectors with a region filter. With none loaded the sample is skipped; with any loaded nothing changes. Same biomes, checked with and without region filters. New option: `lithostitched.skipUnusedRegions`
- Surface rules: modded overworlds (Regions Unexplored, TerraBlender, Alex's Caves through Citadel...) build rule sequences with one branch per biome, and every block of every column tested biome after biome. A sequence now answers each biome branch once per biome it sees in the chunk and goes straight to the ones that apply, in the same order. About 20% less time building surfaces with Regions Unexplored, TerraBlender, Alex's Caves and Lithostitched; identical surfaces over 1024 chunks compared with a world generated without CoO. New option: `vanilla.surfaceBiomeDispatch`
- Lithostitched: the `all_of` surface condition walks an array instead of an iterator, and when every part of it is one of vanilla's lazy conditions it keeps its answer until the column or block changes, the same way those conditions do. Same surfaces, checked chunk by chunk. New option: `lithostitched.fastAllOf`
- Citadel: merging its surface rules into the overworld's, once per chunk, looked up its cache by hashing the whole rule tree under a lock shared by every generation thread. It's now answered by identity first. New option: `citadel.identityMergedRules`
- Continuity: its connected and emissive texture passes made a new thread-safe random for every block they mesh (a shared seed counter and an atomic update per number), which was the single biggest cost in Sodium's meshing threads. They now get vanilla's single-threaded random, which runs the same generator, so the same model variants come out; checked model by model with connected, random and emissive textures. New option: `continuity.plainRandom`
- Lithostitched: when some biome injectors do have a region filter, the region is worked out only when one of them asks, once per biome cell, instead of for every cell. Partial biome replacements only try the ones that target the biome at hand, in the same order. Same biomes, checked with region-filtered and plain injectors. New options: `lithostitched.lazyRegions`, `lithostitched.replaceByBiome`
- Chunk reads reuse their zlib inflaters (a few per thread) instead of setting one up and tearing it down for every chunk, for vanilla and C2ME. Same data, checked chunk by chunk. New option: `vanilla.poolChunkInflaters`
- New `vanilla.chunkSaveCompressionLevel` (-1 by default, which keeps the stock level): the zlib level used to save chunks, for vanilla and Bye Pregen. 1 saves about twice as fast and region files are about 12% bigger. Same format, any tool still opens the files
- Eternal Starlight: armor without accessories skips building a stream each time its accessory layers check a mob, which happens for every humanoid mob in view each frame. New option: `eternalstarlight.skipPlainAccessoryStacks`

### Mesh reuse (off by default)
- New `vanilla.reuseBlockEntityMeshes`: a block entity (chest, sign, bed, banner, skull, shulker box...) whose renderer gave the same result twice in a row is copied, moved with the camera, instead of drawn again, until it is checked again (`vanilla.blockEntityMeshReuseHz` times a second, 60 by default). Anything that moves, like a chest opening or a banner in the wind, keeps being drawn every frame
- New `vanilla.reuseEntityMeshes`: when the game runs faster than `vanilla.meshReuseHz` (0 = the monitor's refresh rate), a mob is drawn by its renderer that many times a second and copied in between
- Safer than the version in Collections of Optimizations for Forge, which tried every renderer and backed out of the ones it caught misbehaving (that broke models like modded dragons). Here only vanilla mobs drawn entirely by vanilla code (renderer, model and every layer) and vanilla block entities with vanilla renderers are taken, plus ids listed in `vanilla.meshReuseAllow`. Never players, hurt, dying, leashed, riding, ridden or glowing mobs, never with an Iris shader pack, and no mobs at all with Entity Model Features installed. A renderer that draws by itself, flushes a batch, writes to anything but a plain buffer or leaves the pose stack changed is not reused
- Checked vertex by vertex against normal rendering for every vanilla mob and 25 block entity types over 16 frames with the camera moving and turning, with and without Sodium: no differences

### From Collections of Optimizations 6.0.19
- Villager outfit replay: a villager whose hat is shown or hidden between outfit passes no longer gets a copied pass with the wrong hat (the mob flickering fixed upstream)
- Villager outfit replay leaves passes with Entity Texture Features emissive or enchanted textures alone, so their glow isn't lost
- New `vanilla.skipFadedKeyframeAnimations` (on): keyframe animations at zero weight, like the walk animation of a mob standing still, are skipped; they change nothing

## 1.1.4

### Fixes
- A firework spark that a particle mod declines is skipped instead of crashing the game. New option: `vanilla.skipDeclinedFireworkSpark`
- options.txt is not saved when mod loading failed, so the key binds of the mods that did not load are kept. New option: `vanilla.keepOptionsOnLoadError`

### Performance
- Alex's Caves: its cave biome check is skipped in dimensions none of its cave biomes are allowed in (it sampled the climate there and then threw the result away). New option: `alexscaves.skipUnlistedDimensionHook`
- The glowing outline layer is no longer copied over the whole screen every frame when nothing glows. Never skipped while an Iris shader pack is on. New option: `vanilla.skipEmptyOutlineOverlay`
- Language files are read on a background thread while the rest of a resource reload runs. Faster startup and F3+T. New option: `vanilla.prepareLanguage`
- Geodes skip the noise lookup for blocks that cannot reach the outer layer anyway. Same geodes. New option: `vanilla.geodeNoiseBound`
- Mowzie's Mobs: looking for a Wroughtnaut chamber spot reads each terrain column once instead of rebuilding about 2000 of them. New option: `mowziesmobs.shareChamberColumns`

## 1.1.3

### Fixes
- Dropped items, orbs, arrows and armor stands whose class could not be inspected (a missing optional class, for example) are never put to sleep now; before, they were treated as plain vanilla ones (from Collections of Optimizations for Forge)
- TerraBlender: the area cache now goes through TerraBlender's own lookup on a miss instead of calling its transformer directly, so anything else hooked into it still runs (from Collections of Optimizations for Forge)

### Performance
- Lighter jar (about 950 KB instead of 1.07 MB): shorter descriptions for the on/off options in the config file, unused classes removed, and local variable names left out of the compiled classes (line numbers stay, so crash reports still point at the right line)
- The Undergarden: every living entity in every dimension sent its Utheric infection to nearby players once a second, even when it had never been infected. Once a "no infection" update has gone out for a mob, the repeats are skipped; any infection is still sent every second like before. New option: `undergarden.skipCleanInfectionSync`
- Majrusz's Difficulty: the per-tick mob cap memo now covers every caller, not only vanilla's (ServerCore's spawn check still dispatched a Majrusz's event per chunk and category)
- Spelunkery: stone stripes (the biggest world generation cost in its profile) read two cellular noises at the same point for every underground stone block, and both ran the same cell search. The search now runs once and the second noise reuses it; the biome list and block tag checks also reuse their last answer while the biome or block stays the same. Same stripes, checked block by block against a world generated without the patch. New options: `spelunkery.sharedCellularSearch`, `spelunkery.stripeLookupMemo`
- Xaero's World Map: a changed chunk redraws only itself instead of itself and the eight around it; a map square that keeps changing is redrawn at most every 1.5 s; the writer only walks so many already mapped chunks per millisecond instead of its whole share of every frame; and outside the map screen only chunks inside your render distance are written (matters with CheapRD). New options: `xaeroworldmap.markOnlyChangedChunk`, `xaeroworldmap.tileRefreshMillis`, `xaeroworldmap.skippedChunksPerMilli`, `xaeroworldmap.writeWithinRenderDistance`
- Chunks arriving from the server ask for each section to be redrawn once instead of about 1600 times, and the light of new chunks is turned on within a small time budget per frame instead of all at once when a thousand are waiting, which removes the big stalls while chunks stream in at high render distance. New options: `vanilla.markLoadedChunkOnce`, `vanilla.budgetLightPolls`
- Chunk palettes are copied entry by entry instead of value by value when they grow, and their distinct values are listed with a bit mask. Same values. With Bye Pregen only biome palettes use this. New options: `vanilla.copyPalettesByEntry`, `vanilla.listPaletteWithMask`
- Bye Pregen: feature checks read their chunk section through the generation region class instead of an interface check. New option: `byepregen.directSectionLookup`
- Citadel: its fluid render layer event is no longer posted for every water block the chunk builder meshes. With no listener it is skipped, and with only Alex's Mobs listening it is posted for lava only (the only fluid it changes). Any other listener keeps the stock behaviour. LighterCitadel does not touch this event. New option: `citadel.skipNonLavaFluidRenderEvent`
- GeckoLib: equal keyframes of the loaded animations share one object instead of three new ones each (GeckoLib already shares the numbers in them). Less memory. New option: `geckolib.shareAnimationData`

## 1.1.2

### Fixes
- Leaves that end up more than 6 blocks from any log when a tree generates are removed right away instead of decaying on trees that are still standing (seen with the bigger acacia from Bigger Vanilla Trees). New option: `vanilla.trimUnreachableLeaves`

## 1.1.1

### Fixes
- Fixed a crash when creating or leaving a world with Citadel (Unofficial Port), the Citadel used by Rats and the Alex's ports. Its guide book cache field is spelled differently from official Citadel; both are handled now
- C2ME OpenCL Acceleration module: CoO's noise and biome patches turn themselves off next to it, so worlds load again
- Create Aeronautics / Sable: the dry raycast patch turns itself off with Sable, so the Creative Wand (and other raycasts) can grab sub-level structures again

- Fixed a crash on start with Alex's Mobs (Unofficial Port): the leak fix looked for a map that port does not have. Missing maps are now skipped
- Fixed a crash drawing Citadel models (Alex's Mobs, lionfish from Alex's Caves and others) with the Citadel fast render on Sodium 0.8: it called a Sodium method that 0.8 renamed

### New compatibility
- Citadel UP: the Citadel model rendering, model animator leak fix and guide book leak fix now also work with Citadel UP (it moves Citadel to a different package)

### Performance (ported from Collections of Optimizations 6.0.12 for Forge)
- Dropped items, experience orbs, arrows stuck in blocks and armor stands that lie still stop running their whole tick on the server. Their timers keep counting and they wake up as soon as anything changes. Settled items next to each other also merge
- Block entities in chunks that are loaded but not ticking are set aside instead of being checked every tick, and come back as soon as their chunk ticks again
- Strongholds (and mod structures placed in rings) answer most chunks right away instead of making world generation wait for the whole ring list. Same strongholds as before
- Citadel (and Citadel UP): mob animation updates go only to players who can see the mob, and the pathfinding queue is capped at 256 jobs so paths do not arrive minutes late
- Wither Reincarnated: while no Wither is loaded, mobs stop searching for one to flee from, and the client stops scanning every entity for the Wither music and glow
- Atlas mipmaps are built on several threads while loading
- The F3 screen text is rebuilt every 100 ms instead of every frame (`vanilla.debugScreenRefreshMs`, 0 = every frame)
- Villager outfit layers are drawn from one recorded pass instead of walking the whole model up to three more times (needs Sodium)
- Qliphoth Awakening: while no boss spawner is loaded, block breaking and explosions skip the arena protection search; while no kinetic field is loaded, entity collision skips its kinetic field search; the client skips the Hellscape sky search when no spawner is loaded, and the phase sphere item only ticks for your own player
- GeckoLib: with Sodium, each model cube is written in one batch instead of one call per corner (same image, renderers that draw their own quads are left alone), and bone lookups by name are remembered per model
- Flerovium 1.2.1 does not need the frustum fix from 6.0.12 (it has no FastSimpleFrustum), so nothing was ported for it

### Config
- New options: `vanilla.parallelMipmaps`, `vanilla.debugScreenRefreshMs`, `vanilla.replayVillagerLayers`, `vanilla.ringEarlyAnswer`, `vanilla.parkServerBlockEntities`, `vanilla.sleepIdleItems`, `vanilla.mergeSettledItems`, `vanilla.sleepIdleOrbs`, `vanilla.sleepIdleArrows`, `vanilla.sleepIdleArmorStands`, `citadel.trackingOnlyBroadcast`, `citadel.boundedPathQueue`, `witherreincarnated.skipIdleWitherScans`, `fdbosses.skipArenaProtectionScan`, `fdbosses.skipKineticFieldCollision`, `fdbosses.skipHellscapeSkyScan`, `fdbosses.localOnlyPhaseSphereTick`, `geckolib.fastCubeWrite`, `geckolib.cacheBoneLookup`

## 1.1.0

Changes since 1.0.5.

### Performance
- Alex's Mobs: wild rhinos no longer search a full path near villages every time they think about strolling (they could never use it). In a village this was the biggest single cost on the server thread
- Lootr: the conversion pass is no longer capped or delayed; it is only skipped when nothing is waiting

### Fixes
- Fixed block changes getting lost with ServerCore and C2ME. ServerCore could drop a chunk's changes when that chunk was not ticking, and every later change in that part of the chunk never reached players until they relogged: doors stuck half open or snapping back after a click, Lootr chests that still looked like normal chests (mostly in villages)
- Fixed Lootr chests in new structures staying as normal chests until opened, and double chests in villages (CTOV) ending up half Lootr, half normal. Both halves now convert together, and freshly generated chunks are no longer dropped by Lootr before they finish loading
- Fixed doors snapping back closed, or staying half open, after clicking them. Doors are also sent to nearby players again a few ticks after they change, so a missed update fixes itself
- EEEAB's Mobs now works on dedicated servers (it crashed on startup because client-only code ran on the server)
- Guard Villagers: guards spawned with new villages no longer ask the server for a chunk from a world generation thread, which could stall or freeze chunk generation around villages with C2ME

### New compatibility
- Snow! Real Magic! + Better Combat: swing through snow-covered grass and plants like through normal ones (port of Fyoncle's Snow Real Magic - Better Combat Compat, MIT)
- Better FPS Dist + Sodium: Video Settings opens Sodium's screen (or Reese's Sodium Options) instead of the vanilla one
- Snow! Real Magic! + Regions Unexplored: snow can now cover grass sprouts and the other small Regions Unexplored grasses, like vanilla grass

### Tweaks
- Optional "eat when full": eat food and cake even with a full hunger bar. Off by default; turn on `vanilla.eatWhenFull` on both the server and the client
- Optional "villagers repair golems": armorers, toolsmiths and weaponsmiths walk up to damaged iron golems during work hours and repair them like an iron ingot would. Off by default; turn on `vanilla.villagersRepairGolems` (server). Own take on the idea from Golems Are Friends Not Fodder by jdkdigital

### Config
- New options: `servercore.broadcastRetry`, `lootr.keepFreshChunks`, `vanilla.serverDoorResync`, `vanilla.eatWhenFull` and `vanilla.villagersRepairGolems` (both off by default), `alexsmobs.rhinoStrollTrustFirst`, `guardvillagers.guardWorldgenVariant`, `snowrealmagic.betterCombatSwingThrough`, `betterfpsdist.sodiumVideoScreen`
- Removed the Lootr `tileTickerBudget` and `tileTickerInterval` options (the interval one never did anything)

## 1.0.5

Changes since 1.0.0.

### Performance
- Too Many Recipe Viewers no longer keeps a rebuilt copy of every JEI recipe in memory (over 100 MB in big packs)
- Structurify: smaller terrain height cache per world generation thread, and it's emptied after leaving a world
- Structure template position tables are built per height layer only when needed, instead of one large table

### Fixes
- Fixed a startup crash when MixinSquared is not installed (Moonlight, Alex's Caves, Cataclysm and others)
- Fixed Lootr chests in new structures staying as normal chests until opened (double chests turned half Lootr, half normal)
- Fixed doors where only the top or bottom half opened until you relogged, without making doors flicker while clicking them
- Fixed some mobs (like the Netherite Monstrosity) disappearing or animating wrong when another mod changes their model
- Aquamirae: lakes placed during world generation no longer fail with "Requested chunk unavailable" because of Aquamirae's ice check (empty chunks in Alex's Caves' Primordial Caves)
- EMI Loot now shows loot table changes made with LootJS (built in from EMI Loot + LootJS Fix by momo)
- Obscure Tooltips + Lodestone mods (like Malum): glowing items no longer leave their purple sparkles stuck far away from the tooltip
- Iron's Spells 'n Spellbooks: affinity rings (Ring of Fire Affinity and so on) are no longer drawn at half brightness in slots and tooltips

### Config
- The in-game config screen has readable names and only shows sections for mods you have installed

### Removed
- StutterFix thread priority patch, at the request of its author
- ModernFix patches (model location order, creative tab indexing)
- Async Particles sampler name patch

## 1.0.0

### Performance
- Faster natural mob spawning: chunk, biome and spawn rule lookups are reused within each spawn attempt (same spawns as vanilla)
- Majrusz's Difficulty: mob cap limits are cached and the spawn rate check no longer scans every player
- Redomesticate: faster tameable checks
- Citadel: stops resending the tick rate packet every tick
- Elysium API: faster block property lookups
- More Quest Types: lighter summoned mob scan
- Not Enough Animations: freezing animation check is cached per tick
- Subtle Effects: lighter block and entity effect checks (shared biome lookups, fewer block entity lookups, no idle steam/lava checks, faster ticker removal, no per-block random generators in the Nether)
- The Undergarden: Rotspawn skip their big repellent scan when nothing nearby can scare them, Scintlings only check griefing when they can leave goo
- Perception: trail colors are parsed once and trails skip an unneeded player search
- Shoulder Surfing: adaptive crosshair item patterns are compiled once
- Mowzie's Mobs: no longer creates, ticks and saves its data on every living entity until it's actually needed, and glow effects reuse their render types
- Too Many Recipe Viewers: recipe slots from JEI plugins build their item list once instead of several times per frame
- GeckoLib: easing curves are built once instead of per bone and frame, keyframe lookups skip throwaway objects (works alongside GeckoLib Better FPS)
- CERBON's API: the multipart bounding box check is cached per entity instead of running on every bounding box call
- ImmediatelyFast: render layer order is worked out once per layer instead of on every comparison while sorting
- Placebo: item component hashing (used by Apotheosis affixes) no longer builds a stream and array per lookup
- Sound Physics Remastered: sound rays skip through air and look up each block once, with no allocations per block
- Malum: no longer creates, ticks and saves its soul, curio, touch of darkness and geas data on every mob
- Eidolon: Repraised: thrall checks no longer create empty data tags on every mob, and the Bonelord armor scan only runs when it's used
- Konkrete: the volume watcher thread only starts if something actually uses Konkrete sounds
- Aquamirae: entity searches (collisions, pushing, AI, attacks) no longer get wrapped and checked for Shellback parts while no Shellback is loaded
- Enderscape: block sound lookups are instant instead of scanning a list that grows to thousands of entries, and structure music only checks structures in the player's chunk
- Antarchy: its world generation profilers no longer wrap every feature and chunk when they're off
- Iron's Spells: its aquifer check during terrain generation exits right away for chunks without its structures instead of running on every block with a callback object
- Blur+: no longer writes several debug log lines on every frame

### Memory
- Unused structure templates are released after 5 minutes idle
- Fixed old worlds staying in memory after leaving, from Citadel models, Bosses of Mass Destruction and Corpse renderers
- Fixed leaks in Alex's Mobs (world maps), Citadel (book entities), Alex's Caves (cave maps), Xaero's Minimap (slime chunk tiles) and Dungeon Now Loading
- More Quest Types event buffers are now cleared regularly
- Majrusz's Difficulty no longer keeps the last player checked by the phantom spawner
- EEEAB's Mobs Immortal boss no longer keeps players who left or respawned in its target list
- EMI Loot no longer keeps the last world's loot tables and registries after leaving
- Enderscape no longer keeps players who died or left the End in its structure music maps
- Iron's Spellbooks: Arcane Anvil recipe pages share spell data instead of copying it for every weapon, spell and level

### Fixes
- Fixed a crash with Create when ComputerCraft is not installed
- Fixed Ars Elemental spell entities (dripstone spike, water jet, magnet) crashing after a reload
- Fixed Undergarden Munchers breaking blocks with mobGriefing off
- Fixed a server tick crash when every patch is switched off because of an incompatible mod (Tickweave)
- Fixed the game getting stuck on the loading screen with Species and GeckoBetterFPS together

Every change can be turned off in the config.

## 0.0.9
- Xaero's config lookups are cached
- Create and Flywheel patches
- Guard Villagers and raccoon patches
- More small patches for other mods

## 0.0.8.1
- Fixed a crash with null block entity positions
