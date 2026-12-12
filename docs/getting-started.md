# Getting started with Voxelite

Install Voxelite 0.1.0 from Maven Central with **Java 17 or later**. Choose the modules your project needs.

| Module | Maven coordinate | Use it for |
| --- | --- | --- |
| [Voxelite](https://central.sonatype.com/artifact/io.github.archan0621/voxelite/0.1.0) | `io.github.archan0621:voxelite:0.1.0` | Headless chunks, persistence, block collision and ray casting |
| [Voxelient](https://central.sonatype.com/artifact/io.github.archan0621/voxelient/0.1.0) | `io.github.archan0621:voxelient:0.1.0` | LibGDX rendering, terrain meshes, camera and input |
| [Voxeliver](https://central.sonatype.com/artifact/io.github.archan0621/voxeliver/0.1.0) | `io.github.archan0621:voxeliver:0.1.0` | Netty server, player sessions, chunk streaming and block updates |

Voxelient and Voxeliver each bring in Voxelite transitively. For a headless project, start with Voxelite alone.

## Start from a playable template

The [Voxelite Starter](https://github.com/archan0621/voxelite-starter) is a standalone GitHub template with a LibGDX desktop game, procedural terrain, first-person movement, block editing and saving. It includes a separate headless module with tests.

```bash
git clone https://github.com/archan0621/voxelite-starter.git
cd voxelite-starter
./gradlew :desktop:run
```

Use `gradlew.bat :desktop:run` in Windows Command Prompt.

## Gradle Kotlin DSL

Add the dependency to `build.gradle.kts` in your Java or Application project.

```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.archan0621:voxelite:0.1.0")
}
```

## Gradle Groovy DSL

Add the dependency to `build.gradle` in your Java or Application project.

```groovy
repositories {
    mavenCentral()
}

dependencies {
    implementation "io.github.archan0621:voxelite:0.1.0"
}
```

## Maven

Maven uses Central by default. Add the dependency to `pom.xml`.

```xml
<dependencies>
    <dependency>
        <groupId>io.github.archan0621</groupId>
        <artifactId>voxelite</artifactId>
        <version>0.1.0</version>
    </dependency>
</dependencies>
```

## Run a block edit

In a Gradle Application project, save the [headless example](https://github.com/archan0621/voxelite/blob/v0.1.0/examples/headless/src/main/java/example/Main.java) at `src/main/java/example/Main.java`. Set `application { mainClass.set("example.Main") }` in Kotlin DSL or `application { mainClass = 'example.Main' }` in Groovy DSL. Run `./gradlew run` and look for `Voxelite starter: placed, read and removed a block.` The example uses only the published Voxelite core and keeps edits in memory.

Use the [API map](api.md) for chunk generation, persistence and physics, the [LibGDX rendering guide](guides/libgdx-voxel-engine.md) for a graphical client or the [Netty server guide](guides/multiplayer-voxel-server.md) for multiplayer.

## Build from source

For development against `main`, clone Voxelite and use **JDK 21** with the repository's Gradle 8.10 Wrapper.

```bash
git clone https://github.com/archan0621/voxelite.git
cd voxelite
./gradlew build
./gradlew -p examples/headless run
```

The source example uses the checkout's API. The [0.1.0 API map](api.md) links to the published version's tagged source. For the full reference game, see [OpenCraft's four-checkout setup](https://github.com/archan0621/Opencraft#build-from-source).
