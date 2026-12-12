# Changelog

## 0.1.0 — release candidate

- Voxelite provides a headless Java core for chunk management, world persistence, voxel physics and block queries.
- Voxelient provides LibGDX terrain meshing, rendering, camera and input.
- Voxeliver provides a Netty multiplayer server with world management, player sessions and chunk streaming.
- The three libraries use the `io.github.archan0621` group, target Java 17 and link to the same Voxelite version. Java package names remain unchanged.
- The local release workflow stages POMs, binary JARs, sources and Javadoc. The independent smoke project exercises each package on its own Maven dependency graph.
