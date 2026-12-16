package com.misanthropy.collections_of_optimizations.core;

import net.minecraft.core.HolderSet;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** Last answers of one Spelunkery stone stripe placement (see MixinSpelunkeryStripeLookups). */
public final class SpelunkeryStripeMemo {
    public Object biome;
    public boolean biomeIn;
    public HolderSet<Block> setA;
    public BlockState stateA;
    public boolean inA;
    public HolderSet<Block> setB;
    public BlockState stateB;
    public boolean inB;
    public Object quartChunk;
    public int quartX;
    public int quartY;
    public int quartZ;
    public Object quartBiome;
}
