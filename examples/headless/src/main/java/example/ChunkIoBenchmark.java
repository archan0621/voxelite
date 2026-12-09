package example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import kr.co.voxelite.world.Chunk;
import kr.co.voxelite.world.ChunkCoord;
import kr.co.voxelite.world.ChunkSerializer;

public class ChunkIoBenchmark {
    private static final int WARMUP = 30;
    private static final int ITERATIONS = 100;

    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("voxelite-benchmark-", ".chunk");
        try {
            measure(file, 1);
            measure(file, 16);
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void measure(Path file, int layers) throws IOException {
        ChunkCoord coordinate = new ChunkCoord(-1, 2);
        Chunk fixture = new Chunk(coordinate);
        for (int x = 0; x < Chunk.CHUNK_SIZE; x++) {
            for (int z = 0; z < Chunk.CHUNK_SIZE; z++) {
                for (int y = 0; y < layers; y++) {
                    fixture.addBlockLocal(x, y, z, y % 3 + 1);
                }
            }
        }

        long[] writes = new long[ITERATIONS];
        long[] reads = new long[ITERATIONS];
        for (int step = -WARMUP; step < ITERATIONS; step++) {
            long start = System.nanoTime();
            ChunkSerializer.saveChunk(fixture, file.toFile());
            long written = System.nanoTime();
            Chunk loaded = ChunkSerializer.loadChunk(file.toFile());
            long read = System.nanoTime();
            if (!coordinate.equals(loaded.getCoord()) || loaded.getBlocks().size() != fixture.getBlocks().size()
                || loaded.getBlock(0, 0, 0).blockType != 1) {
                throw new IllegalStateException("Chunk round trip failed");
            }
            if (step >= 0) {
                writes[step] = written - start;
                reads[step] = read - written;
            }
        }
        System.out.printf("%d blocks, %d bytes%n", fixture.getBlocks().size(), Files.size(file));
        report("save", writes);
        report("load", reads);
    }

    private static void report(String operation, long[] samples) {
        Arrays.sort(samples);
        int p95 = (int) Math.ceil(samples.length * 0.95) - 1;
        double median = (samples[(samples.length - 1) / 2] + samples[samples.length / 2]) / 2.0;
        System.out.printf("  %s median %.3f ms, p95 %.3f ms%n", operation, median / 1e6, samples[p95] / 1e6);
    }
}
