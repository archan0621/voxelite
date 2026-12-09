# Voxelite development

- Use JDK 21 and Gradle 8.10. Run `./gradlew build` and `./gradlew -p examples/headless run` from the repository root.
- Keep the engine headless. Rendering, camera and input live in Voxelient. Networking and sessions live in Voxeliver. Concrete terrain generation, block IDs and game rules live in the game.
- Start at `VoxeliteEngine` for lifecycle, `World` and `ChunkManager` for block and chunk access, and `PhysicsSystem` for movement and block collision.
- Use temporary directories for persistence tests. Keep public examples aligned with the API and test the starter against the staged Maven artifact when changing publication settings.
- Run `python -m mkdocs build --strict` after edits to the documentation site.
