# Save and load voxel chunks

Use the engine's `worldSavePath` with a generator and load policy for a chunked world. Preserving the world seed keeps freshly generated terrain consistent around already saved regions. Give separate worlds and tests their own directories.

For file-level tests, create a `Chunk` with a known `ChunkCoord`, add blocks with distinct IDs, and write it using `ChunkSerializer.saveChunk`. Use `loadChunk` and compare the chunk coordinate and each block's position and type. A useful fixture includes negative chunk coordinates and blocks in distinct vertical sections. [ChunkSerializer](https://github.com/archan0621/voxelite/blob/v0.1.0/src/main/java/kr/co/voxelite/world/ChunkSerializer.java)
