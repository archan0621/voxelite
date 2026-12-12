# Changelog

## 0.1.0

- Voxelite provides a headless Java core for chunk management, world persistence, voxel physics and block queries.
- Voxelient provides LibGDX terrain meshing, rendering, camera and input.
- Voxeliver provides a Netty multiplayer server with world management, player sessions and chunk streaming.
- The three libraries use the `io.github.archan0621` group, target Java 17 and link to the same Voxelite version. Java package names remain unchanged.
- The three libraries are available from Maven Central. See [Getting Started](docs/getting-started.md) for installation.
- The local release workflow stages POMs, binary JARs, sources and Javadoc. The independent smoke project exercises each package on its own Maven dependency graph.
- Voxelite uses the traceable 2012-03-09 public-domain Java simplex noise reference with a seed-compatible permutation. Existing public noise signatures are retained.
