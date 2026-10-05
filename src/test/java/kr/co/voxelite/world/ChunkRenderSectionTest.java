package kr.co.voxelite.world;

import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ChunkRenderSectionTest {

    @Test
    void sectionOccupancyTracksReplacementAndLastRemoval() {
        Chunk chunk = new Chunk(new ChunkCoord(0, 0));
        chunk.addBlockLocal(0, 15, 0, 1);
        chunk.addBlockLocal(0, 15, 0, 2);
        chunk.addBlockLocal(1, 16, 0, 1);
        chunk.addBlockLocal(2, 16, 0, 1);
        chunk.addBlockLocal(0, -1, 0, 1);
        chunk.addBlockLocal(0, 256, 0, 1);
        assertTrue(chunk.hasBlocksInRenderSection(0));
        assertTrue(chunk.hasBlocksInRenderSection(1));
        assertFalse(chunk.hasBlocksInRenderSection(-1));
        assertFalse(chunk.hasBlocksInRenderSection(16));
        chunk.removeBlock(0, 15, 0);
        assertFalse(chunk.hasBlocksInRenderSection(0));
        chunk.removeBlock(1, 16, 0);
        assertTrue(chunk.hasBlocksInRenderSection(1));
        chunk.removeBlock(2, 16, 0);
        chunk.removeBlock(2, 16, 0);
        assertFalse(chunk.hasBlocksInRenderSection(1));
        chunk.addBlockLocal(2, 16, 0, 1);
        assertTrue(chunk.hasBlocksInRenderSection(1));
    }

    @Test
    void getRenderSectionIndex_ShouldGroupHeightsIntoSixteenBlockBands() {
        assertEquals(0, Chunk.getRenderSectionIndex(0));
        assertEquals(0, Chunk.getRenderSectionIndex(15));
        assertEquals(1, Chunk.getRenderSectionIndex(16));
        assertEquals(15, Chunk.getRenderSectionIndex(255));
    }

    @Test
    void getRenderSectionBounds_ShouldMatchChunkColumnSlice() {
        Chunk chunk = new Chunk(new ChunkCoord(2, 3));

        BoundingBox sectionBounds = chunk.getRenderSectionBounds(2);

        assertEquals(new Vector3(31.5f, 31.5f, 47.5f), sectionBounds.min);
        assertEquals(new Vector3(47.5f, 47.5f, 63.5f), sectionBounds.max);
    }

    @Test
    void getRenderSectionBounds_ShouldRejectOutOfRangeSection() {
        Chunk chunk = new Chunk(new ChunkCoord(0, 0));

        assertThrows(IllegalArgumentException.class, () -> chunk.getRenderSectionBounds(-1));
        assertThrows(IllegalArgumentException.class, () -> chunk.getRenderSectionBounds(Chunk.getRenderSectionCount()));
    }
}
