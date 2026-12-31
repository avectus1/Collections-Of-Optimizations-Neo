package com.misanthropy.collections_of_optimizations.core;

import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.adaptations.EnhancedTerrainAdaptation;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierData;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierRigid;
import com.yungnickyoung.minecraft.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedJigsawJunction;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Direction;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pools.JigsawJunction;

/**
 * YUNG's terrain adaptation for one chunk, with each piece's padded box worked out once. YUNG's API rebuilt every
 * piece's box (up to four new BoundingBox objects) for every density sample, about a hundred thousand samples per
 * chunk, though the box never changes. Boxes are built with the same BoundingBox calls in the same order, so the
 * numbers and therefore the terrain are the same.
 */
public final class YungBeardCache {
    public static final YungBeardCache EMPTY = new YungBeardCache(new int[0], new EnhancedTerrainAdaptation[0], new int[0], new EnhancedTerrainAdaptation[0]);

    /** minX, minY, minZ, maxX, maxY, maxZ per piece. */
    public final int[] boxes;
    public final EnhancedTerrainAdaptation[] pieceAdaptations;
    /** sourceX, groundY (already offset), sourceZ per junction. */
    public final int[] junctions;
    public final EnhancedTerrainAdaptation[] junctionAdaptations;

    private YungBeardCache(int[] boxes, EnhancedTerrainAdaptation[] pieceAdaptations, int[] junctions, EnhancedTerrainAdaptation[] junctionAdaptations) {
        this.boxes = boxes;
        this.pieceAdaptations = pieceAdaptations;
        this.junctions = junctions;
        this.junctionAdaptations = junctionAdaptations;
    }

    public boolean isEmpty() {
        return this.pieceAdaptations.length == 0 && this.junctionAdaptations.length == 0;
    }

    public static YungBeardCache build(EnhancedBeardifierData data) {
        List<EnhancedBeardifierRigid> rigids = new ArrayList<>();
        ObjectListIterator<EnhancedBeardifierRigid> pieces = data.yungsapi_getEnhancedPieceIterator();
        while (pieces != null && pieces.hasNext()) rigids.add(pieces.next());
        List<EnhancedJigsawJunction> joins = new ArrayList<>();
        ObjectListIterator<EnhancedJigsawJunction> junctionIterator = data.yungsapi_getEnhancedJunctionIterator();
        while (junctionIterator != null && junctionIterator.hasNext()) joins.add(junctionIterator.next());
        if (rigids.isEmpty() && joins.isEmpty()) return EMPTY;

        int[] boxes = new int[rigids.size() * 6];
        EnhancedTerrainAdaptation[] pieceAdaptations = new EnhancedTerrainAdaptation[rigids.size()];
        for (int i = 0; i < rigids.size(); i++) {
            EnhancedBeardifierRigid rigid = rigids.get(i);
            EnhancedTerrainAdaptation adaptation = rigid.pieceTerrainAdaptation();
            // exactly YUNG's steps
            BoundingBox box = rigid.pieceBoundingBox().moved(0, (int) adaptation.getBottomOffset(), 0);
            Direction.Axis xPaddingDirection = rigid.rotation().rotate(Direction.EAST).getAxis();
            int xPadding = xPaddingDirection == Direction.Axis.X ? adaptation.getPadding().x() : adaptation.getPadding().z();
            int zPadding = xPaddingDirection == Direction.Axis.X ? adaptation.getPadding().z() : adaptation.getPadding().x();
            box = box.inflatedBy(xPadding, 0, zPadding);
            if (adaptation.getPadding().top() != 0) {
                box = new BoundingBox(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY() + adaptation.getPadding().top(), box.maxZ());
            }
            if (adaptation.getPadding().bottom() != 0) {
                box = new BoundingBox(box.minX(), box.minY() - adaptation.getPadding().bottom(), box.minZ(), box.maxX(), box.maxY(), box.maxZ());
            }
            int o = i * 6;
            boxes[o] = box.minX();
            boxes[o + 1] = box.minY();
            boxes[o + 2] = box.minZ();
            boxes[o + 3] = box.maxX();
            boxes[o + 4] = box.maxY();
            boxes[o + 5] = box.maxZ();
            pieceAdaptations[i] = adaptation;
        }
        int[] junctions = new int[joins.size() * 3];
        EnhancedTerrainAdaptation[] junctionAdaptations = new EnhancedTerrainAdaptation[joins.size()];
        for (int i = 0; i < joins.size(); i++) {
            JigsawJunction junction = joins.get(i).jigsawJunction();
            EnhancedTerrainAdaptation adaptation = joins.get(i).pieceTerrainAdaptation();
            junctions[i * 3] = junction.getSourceX();
            junctions[i * 3 + 1] = junction.getSourceGroundY() + (int) adaptation.getBottomOffset();
            junctions[i * 3 + 2] = junction.getSourceZ();
            junctionAdaptations[i] = adaptation;
        }
        return new YungBeardCache(boxes, pieceAdaptations, junctions, junctionAdaptations);
    }
}
