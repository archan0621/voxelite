# Stream chunk-based terrain in Java

Voxelite divides the horizontal grid into chunks 16 blocks wide. Generate terrain in the supplied chunk using local X/Z and world Y. Derive global X/Z from the chunk coordinate before sampling noise so adjacent chunks agree at their borders.

Pair your `IChunkGenerator` with an `IChunkLoadPolicy` in `VoxeliteEngine.builder()`. Set the keep-loaded radius above the load radius so moving along the boundary does not repeatedly unload and reload the same chunks. Set a maximum loaded-chunk count and choose how far to pregenerate. Use mathematical floor when mapping negative world coordinates to chunks.

Test generation at positive and negative coordinates and across boundaries. Keep edits in their saved chunks so revisiting an area can restore player changes. [OpenCraft generator adapter](https://github.com/archan0621/Opencraft/blob/main/src/main/java/kr/co/opencraft/world/TerrainGeneratorAdapter.java) · [Load policy](https://github.com/archan0621/Opencraft/blob/main/src/main/java/kr/co/opencraft/world/ChunkLoadPolicy.java)
