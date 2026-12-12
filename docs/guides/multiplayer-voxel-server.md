# Build a multiplayer voxel server with Java and Netty

Install `io.github.archan0621:voxeliver:0.1.0` from Maven Central using [Getting Started](../getting-started.md).

Voxeliver connects Netty packet handlers to a headless voxel world. A login establishes a player session. The server uses each player's location and visible chunk radius to decide what chunks to send, and broadcasts accepted block changes to relevant players.

Follow OpenCraft's [source setup](https://github.com/archan0621/Opencraft#build-from-source), then run the dedicated server and connect two local clients. Check that both receive chunk data, can see each other move, and observe the same block edit. Use a separate test save when changing the protocol or simulation. Keep test clients and servers on compatible protocol revisions.

Start at [ServerRuntime](https://github.com/archan0621/voxeliver/blob/v0.1.0/src/main/java/kr/co/voxeliver/server/ServerRuntime.java) for the world and player lifecycle and [PacketCodecTest](https://github.com/archan0621/voxeliver/blob/v0.1.0/src/test/java/kr/co/voxeliver/network/codec/PacketCodecTest.java) for wire-format checks.
