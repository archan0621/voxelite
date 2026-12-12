# Voxelite | Headless Java voxel game engine

[![Maven Central](https://img.shields.io/maven-central/v/io.github.archan0621/voxelite)](https://central.sonatype.com/artifact/io.github.archan0621/voxelite/0.1.0)
[![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue.svg)](LICENSE)

Voxelite supplies chunked worlds, world persistence, block collision and ray casting for Minecraft-style voxel games on the JVM. Games supply terrain generation, chunk loading policy and block properties. The core uses LibGDX math types and runs without a graphical context.

| Project | Use it for |
| --- | --- |
| **Voxelite** | Chunk storage and generation hooks, loading policy, block queries, physics and ray casting |
| [Voxelient](https://github.com/archan0621/voxelient) | LibGDX rendering, mesh scheduling, first-person camera and input |
| [Voxeliver](https://github.com/archan0621/voxeliver) | Dedicated Netty server, player sessions, chunk streaming and block updates |
| [OpenCraft](https://github.com/archan0621/Opencraft) | Reference desktop game and dedicated server integration |

## Install from Maven Central

Use Java 17 or later. Add this dependency to your Gradle project.

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.archan0621:voxelite:0.1.0")
}
```

[Official documentation](https://archan0621.github.io/voxelite/) · [Getting Started, including Gradle Groovy and Maven examples](https://archan0621.github.io/voxelite/getting-started/)

## Start a game

Use the [independent Voxelite Starter](https://github.com/archan0621/voxelite-starter) to run a small desktop voxel sandbox or start your own game from the GitHub template. It includes headless tests and uses the published 0.1.0 packages.

## Run the headless starter from source

Use Git and JDK 21. This example edits a voxel in memory and checks that the engine reports the new state.

```bash
git clone https://github.com/archan0621/voxelite.git
cd voxelite
./gradlew build
./gradlew -p examples/headless run
```

The [starter source](examples/headless) works without the other three repositories. See the [getting-started guide](docs/getting-started.md) for published package usage or the [API guide](docs/api.md) for terrain, persistence and physics entry points.

## Multiplayer and desktop games

Start with the [OpenCraft source setup](https://github.com/archan0621/Opencraft#build-from-source) for a full game. Keep the four sibling repositories on compatible revisions. The [technical guides](docs/index.md) explain how the engine pieces fit together.

## License

Voxelite's project-authored source code is licensed under the [Apache License, Version 2.0 (Apache-2.0)](LICENSE). The bundled simplex sampler includes material from Gustavson’s public-domain reference.

See [NOTICE](NOTICE) for project attribution and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for third-party terms.
