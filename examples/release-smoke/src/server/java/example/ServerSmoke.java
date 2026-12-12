package example;

import io.netty.buffer.ByteBuf;
import io.netty.channel.embedded.EmbeddedChannel;
import java.nio.file.Path;
import kr.co.voxelite.engine.VoxeliteEngine;
import kr.co.voxeliver.network.codec.PacketDecoder;
import kr.co.voxeliver.network.codec.PacketEncoder;
import kr.co.voxeliver.network.protocol.impl.ChatPacket;
import kr.co.voxeliver.server.ServerConfig;
import kr.co.voxeliver.server.ServerRuntime;

public class ServerSmoke {
    public static void main(String[] args) {
        ServerConfig config = ServerConfig.builder()
            .worldPath(Path.of(args[0]).toString())
            .initialChunkRadius(0)
            .chunkPreloadRadius(0)
            .visibleChunkRadius(0)
            .keepLoadedChunkRadius(0)
            .build();
        ServerRuntime server = new ServerRuntime(config);
        try {
            server.start();
            VoxeliteEngine engine = server.getEngine();
            if (!server.isRunning() || engine == null || engine.getWorld() == null) {
                throw new IllegalStateException("Server did not initialize a voxel world");
            }
            verifyProtocol();
            System.out.println("Voxeliver: started a world and round-tripped a Netty chat packet.");
        } finally {
            server.stop();
        }
    }

    private static void verifyProtocol() {
        EmbeddedChannel encoder = new EmbeddedChannel(new PacketEncoder());
        EmbeddedChannel decoder = new EmbeddedChannel(new PacketDecoder());
        try {
            encoder.writeOutbound(new ChatPacket("hello"));
            ByteBuf frame = encoder.readOutbound();
            if (frame == null) {
                throw new IllegalStateException("Failed to encode chat packet");
            }
            decoder.writeInbound(frame);
            ChatPacket received = decoder.readInbound();
            if (received == null || !"hello".equals(received.getMessage())) {
                throw new IllegalStateException("Failed to decode chat packet");
            }
        } finally {
            encoder.finishAndReleaseAll();
            decoder.finishAndReleaseAll();
        }
    }
}
