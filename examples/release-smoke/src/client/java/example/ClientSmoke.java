package example;

import java.util.Set;
import kr.co.voxelient.render.BlockMeshBuilder;
import kr.co.voxelite.world.Chunk;
import kr.co.voxelite.world.ChunkCoord;
import kr.co.voxelite.world.RenderSectionKey;
import kr.co.voxelite.world.World;

public class ClientSmoke {
    public static void main(String[] args) {
        World world = new World(null);
        BlockMeshBuilder builder = new BlockMeshBuilder(null, null);
        try {
            ChunkCoord coord = new ChunkCoord(0, 0);
            Chunk chunk = new Chunk(coord);
            chunk.addBlockLocal(1, 1, 1, 1);
            chunk.markAsGenerated();
            world.applyChunk(chunk);

            var inputs = builder.prepareSectionBuildInputs(chunk, world.getChunkManager(), Set.of(0));
            var mesh = builder.compileSectionMeshes(inputs).get(new RenderSectionKey(coord, 0));
            if (mesh == null || mesh.mergedQuads().size() != 6) {
                throw new IllegalStateException("Expected six visible terrain faces");
            }
            System.out.println("Voxelient: compiled six terrain faces without an OpenGL context.");
        } finally {
            builder.dispose();
            world.dispose();
        }
    }
}
