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

The `0.1.0` packages are release candidates available through the local staging steps above. They are pending publication to Maven Central. Add only the modules your project needs.

```kotlin
dependencies {
    implementation("io.github.archan0621:voxelite:0.1.0")
    implementation("io.github.archan0621:voxelient:0.1.0")
    implementation("io.github.archan0621:voxeliver:0.1.0")
}
```

Voxelient and Voxeliver each bring in the matching Voxelite core transitively. The library bytecode and APIs target Java 17. The source and release build commands use JDK 21. See the [release instructions](release-and-discovery.md) for staging all three packages and checking them from an independent Gradle project.

For a graphical game and multiplayer, start with [OpenCraft's four-checkout setup](https://github.com/archan0621/Opencraft#build-from-source).
