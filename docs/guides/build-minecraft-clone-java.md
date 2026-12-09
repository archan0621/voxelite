# Build a Minecraft-style voxel sandbox in Java

Start with the [runnable headless example](../getting-started.md) to verify block reads and writes. Define your game's integer block IDs and material rules next. With those stable, switch to a chunk generator and attach a desktop client.

1. Implement a block properties provider so physics and transparency queries agree about water, foliage and solid terrain.
2. Supply a generator and streaming policy to the core. Use the same world seed and generation rules when reopening a save.
3. Start the LibGDX client after the world and player spawn are ready. Place or remove a voxel through the engine, and let the renderer rebuild affected sections.
4. Add input, inventory and game rules in your application.

OpenCraft shows these boundaries with its block registry, loading screen and terrain adapter. Use original content or assets you have permission to redistribute. [OpenCraft world code](https://github.com/archan0621/Opencraft/tree/main/src/main/java/kr/co/opencraft/world)
