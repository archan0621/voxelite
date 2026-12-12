# Voxelite | Headless Java voxel game engine

[![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue.svg)](LICENSE)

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

## Maven package

`io.github.archan0621:voxelite:0.1.0` is the first release candidate and is pending Maven Central publication. The package targets Java 17. See [Getting Started](docs/getting-started.md) for local staging and installation.

## License

Voxelite's project-authored source code is licensed under the [Apache License, Version 2.0 (Apache-2.0)](LICENSE). See the notes on the provenance of `SimplexNoise.java` before reusing that file separately.

See [NOTICE](NOTICE) for project attribution and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for third-party terms.
