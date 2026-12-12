package kr.co.voxelite.world;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SimplexNoiseTest {
    @Test
    void preservesNoiseFromBeforeTheProvenanceReplacement() throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        ByteBuffer values = ByteBuffer.allocate(2 * Long.BYTES);
        long[] seeds = {0, 1, -1, 12345, Long.MIN_VALUE, Long.MAX_VALUE, 0x123456789ABCDEF0L};
        for (long seed : seeds) {
            SimplexNoise noise = new SimplexNoise(seed);
            Random positions = new Random(~seed);
            for (int i = 0; i < 4096; i++) {
                double x = (positions.nextInt(2_000_001) - 1_000_000) / 128.0;
                double y = (positions.nextInt(2_000_001) - 1_000_000) / 128.0;
                double z = (positions.nextInt(2_000_001) - 1_000_000) / 128.0;
                if (i % 16 == 0) {
                    z = y = x;
                }
                values.clear();
                values.putLong(Double.doubleToRawLongBits(noise.noise(x, y)));
                values.putLong(Double.doubleToRawLongBits(noise.noise(x, y, z)));
                digest.update(values.array());
            }
        }

        // Recorded by executing the binary from release candidate 011a480.
        assertEquals(
            "b46ed81bff2cb32baae0ffc65efcac77044dcaffe65789ffefd6667b9f7f55c5",
            HexFormat.of().formatHex(digest.digest())
        );
    }
}
