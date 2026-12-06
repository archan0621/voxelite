package kr.co.voxelite.world;

import java.util.Arrays;

/**
 * Block IDs in one render section and the six adjacent planes, captured by the world owner
 * before handing the snapshot to a mesh worker. Edge and corner padding is unused by face meshing.
 */
public final class SectionBlockSnapshot {
    static final int WIDTH = Chunk.CHUNK_SIZE + 2;
    static final int PLANE = WIDTH * WIDTH;

    private final RenderSectionKey key;
    private final int[] types;

    private SectionBlockSnapshot(RenderSectionKey key, int[] types) {
        this.key = key;
        this.types = types;
    }

    public static SectionBlockSnapshot capture(Chunk center, ChunkManager world, int sectionY) {
        ChunkCoord coord = center.getCoord();
        RenderSectionKey key = new RenderSectionKey(coord, sectionY);
        if (!center.hasBlocksInRenderSection(sectionY)) {
            return new SectionBlockSnapshot(key, null);
        }

        int size = Chunk.CHUNK_SIZE;
        int height = Chunk.RENDER_SECTION_HEIGHT;
        int minY = sectionY * height;
        int[] types = new int[PLANE * (height + 2)];
        Arrays.fill(types, -1);
        center.copyBlockTypes(0, minY - 1, 0, size, height + 2, size, types, index(0, -1, 0));
        copyNeighbor(world.getChunk(coord.left()), size - 1, minY, 0, 1, size, types, index(-1, 0, 0));
        copyNeighbor(world.getChunk(coord.right()), 0, minY, 0, 1, size, types, index(size, 0, 0));
        copyNeighbor(world.getChunk(coord.back()), 0, minY, size - 1, size, 1, types, index(0, 0, -1));
        copyNeighbor(world.getChunk(coord.front()), 0, minY, 0, size, 1, types, index(0, 0, size));
        return new SectionBlockSnapshot(key, types);
    }

    private static void copyNeighbor(
        Chunk chunk, int x, int y, int z, int width, int depth, int[] target, int offset
    ) {
        if (chunk != null && chunk.isGenerated()) {
            chunk.copyBlockTypes(x, y, z, width, Chunk.RENDER_SECTION_HEIGHT, depth, target, offset);
        }
    }

    public RenderSectionKey key() {
        return key;
    }

    public boolean isEmpty() {
        return types == null;
    }

    public int blockType(int x, int y, int z) {
        return types == null ? -1 : types[index(x, y, z)];
    }

    private static int index(int x, int y, int z) {
        return (y + 1) * PLANE + (z + 1) * WIDTH + x + 1;
    }
}
