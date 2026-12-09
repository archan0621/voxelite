# Getting started with Voxelite

Use JDK 21 and Git. A fresh Voxelite checkout includes a Gradle 8.10 Wrapper.

```bash
git clone https://github.com/archan0621/voxelite.git
cd voxelite
./gradlew build
./gradlew -p examples/headless run
```

Look for `Voxelite starter: placed, read and removed a block.` The [starter](https://github.com/archan0621/voxelite/tree/main/examples/headless) uses a bare world and keeps its edits in memory. Add a chunk generator and a load policy when you need streamed, saved terrain.

## Consume a staged Maven package

From the Voxelite root, use an absolute output path to keep the artifact location the same for both builds.

```bash
staged_repo="$PWD/build/maven-staging"
./gradlew publishMavenJavaPublicationToStagingRepository -PpublicationRepository="$staged_repo"
./gradlew -p examples/headless run -PvoxeliteRepository="$staged_repo"
```

With the local Maven repository configured, add `implementation("kr.co.archan:voxelite:1.0-SNAPSHOT")` to a standalone Gradle consumer. [Release instructions](release-and-discovery.md) cover choosing a version and preparing for public publication.

For a graphical game and multiplayer, start with [OpenCraft's four-checkout setup](https://github.com/archan0621/Opencraft#build-from-source).
