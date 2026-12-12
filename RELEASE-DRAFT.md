# Voxelite ecosystem 0.1.0 release candidate notes

For the published release, see the [GitHub release notes](https://github.com/archan0621/voxelite/releases/tag/v0.1.0) and [official installation guide](https://archan0621.github.io/voxelite/getting-started/).

First Maven release candidate for the Voxelite ecosystem. OpenCraft is the reference application.

| Module | Maven coordinate | Purpose |
| --- | --- | --- |
| Voxelite | `io.github.archan0621:voxelite:0.1.0` | Headless Java voxel engine |
| Voxelient | `io.github.archan0621:voxelient:0.1.0` | LibGDX rendering and input |
| Voxeliver | `io.github.archan0621:voxeliver:0.1.0` | Netty multiplayer server |

The artifacts target Java 17. The project build and packaging use JDK 21. Voxelient and Voxeliver depend on Voxelite transitively. The source JARs carry the project license and attribution files. Voxelite’s simplex sampler now uses [Gustavson’s public-domain Java reference](THIRD_PARTY_NOTICES.md#simplex-noise-provenance) and retains the existing seeded output in compatibility tests.

See the [changelog](CHANGELOG.md), [getting-started guide](docs/getting-started.md) and [release verification instructions](docs/release-and-discovery.md).

## Maintainer checks before publishing this draft

- Record the compatible OpenCraft, Voxelite, Voxelient and Voxeliver commit SHAs alongside the validation results.
- Sign with the release owner's GPG key, make the public key available to Central, and validate the final bundle in the Portal.
- After public release, run the documented Central-only consumer check from an empty Gradle cache. Update Getting Started with the public installation status and publish the release notes.
