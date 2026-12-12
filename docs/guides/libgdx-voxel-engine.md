# Render a voxel world with LibGDX

Install `io.github.archan0621:voxelient:0.1.0` from Maven Central using [Getting Started](../getting-started.md).

Give Voxelient a Voxelite world and an atlas whose texture indices match the game's block types. Supply a texture provider for per-face tiles and a render-layer provider for materials that need a different rendering pass.

In a LibGDX screen, initialize the client engine on the render thread. Call `update(delta)` before `render()`, forward window resize events to `resize`, and call `dispose()` before releasing the world. Leave core updates enabled for the normal single-player loop. In the multiplayer screen, disable those updates when the network path owns the world.

Compare the `VoxelientEngine.builder(coreEngine)` setup in OpenCraft's single-player screen with the corresponding multiplayer setup. [GameScreen](https://github.com/archan0621/Opencraft/blob/main/src/main/java/kr/co/opencraft/screen/GameScreen.java) · [MultiplayerGameScreen](https://github.com/archan0621/Opencraft/blob/main/src/main/java/kr/co/opencraft/screen/MultiplayerGameScreen.java)
