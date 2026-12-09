package example;

import com.badlogic.gdx.math.Vector3;
import kr.co.voxelite.engine.VoxeliteEngine;

public class Main {
    public static void main(String[] args) {
        VoxeliteEngine engine = VoxeliteEngine.builder()
            .autoCreateGround(false)
            .playerStart(0f, 4f, 0f)
            .build();

        try {
            engine.initialize();
            Vector3 block = new Vector3(2f, 1f, 3f);
            int stone = 4;
            engine.addBlock(block, stone);
            if (engine.getWorld().getBlockType(block) != stone) {
                throw new IllegalStateException("The placed block could not be read back");
            }
            if (!engine.removeBlock(block) || engine.getWorld().getBlockType(block) != -1) {
                throw new IllegalStateException("The removed block was still present");
            }
            System.out.println("Voxelite starter: placed, read and removed a block.");
        } finally {
            engine.dispose();
        }
    }
}
