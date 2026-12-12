# Voxelite API map

This map covers the published 0.1.0 APIs. Links point to the source at each module’s release tag.

| Task | Public entry point |
| --- | --- |
| Initialize a world | [VoxeliteEngine.builder() and initialize()](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/engine/VoxeliteEngine.java) |
| Generate chunks | [IChunkGenerator](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/world/IChunkGenerator.java) |
| Select chunks to load or retain | [IChunkLoadPolicy](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/world/IChunkLoadPolicy.java) |
| Define solid and transparent block types | [BlockManager.IBlockPropertiesProvider](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/world/BlockManager.java) |
| Provide a game-specific player | [PlayerView](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/entity/PlayerView.java), [PhysicsBody](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/physics/PhysicsBody.java) |
| Move bodies or query footing | [PhysicsSystem](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/physics/PhysicsSystem.java) |
| Select a block and face | [RayCaster](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/physics/RayCaster.java) |
| Customize rendering | [VoxelientEngine and its builder](https://github.com/archan0621/voxelient/blob/v0.1.0/src/main/java/kr/co/voxelient/engine/VoxelientEngine.java) |
| Configure a server | [ServerConfig and its builder](https://github.com/archan0621/voxeliver/blob/v0.1.0/src/main/java/kr/co/voxeliver/server/ServerConfig.java) |

Run `./gradlew javadoc` from Voxelite for browsable API output under `build/docs/javadoc/`. Maven Central publishes a Javadoc JAR for each 0.1.0 library.
