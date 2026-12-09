# Voxelite | Headless Java voxel game engine

Voxelite supplies chunked worlds, world persistence, block collision and ray casting for Minecraft-style voxel games on the JVM. Games supply terrain generation, chunk loading policy and block properties. The core uses LibGDX math types and runs without a graphical context.

| Project | Use it for |
| --- | --- |
| **Voxelite** | Chunk storage and generation hooks, loading policy, block queries, physics and ray casting |
| [Voxelient](https://github.com/archan0621/voxelient) | LibGDX rendering, mesh scheduling, first-person camera and input |
| [Voxeliver](https://github.com/archan0621/voxeliver) | Dedicated Netty server, player sessions, chunk streaming and block updates |
| [OpenCraft](https://github.com/archan0621/Opencraft) | Reference desktop game and dedicated server integration |

## Run the headless starter

Use Git and JDK 21. This example edits a voxel in memory and checks that the engine reports the new state.

```bash
git clone https://github.com/archan0621/voxelite.git
cd voxelite
./gradlew build
./gradlew -p examples/headless run
```

The [starter source](examples/headless) works without the other three repositories. See the [getting-started guide](docs/getting-started.md) for local Maven consumption or the [API guide](docs/api.md) for terrain, persistence and physics entry points.

## Multiplayer and desktop games

Start with the [OpenCraft source setup](https://github.com/archan0621/Opencraft#build-from-source) for a full game. Keep the four sibling repositories on compatible revisions. The [technical guides](docs/index.md) explain how the engine pieces fit together.

## License

Voxelite includes the [Apache License, Version 2.0](LICENSE). Other repositories and game assets have their own licensing terms.
