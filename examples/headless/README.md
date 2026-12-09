# Voxelite headless starter

From the Voxelite root, run `./gradlew -p examples/headless run` with JDK 21. The example checks that block placement, reading and removal work without a graphical display.

For an independent project, copy this directory and use Gradle 8.10. For locally staged packages, run `gradle -PvoxeliteRepository=/absolute/path/to/repo run` in the copied directory. See the [getting-started guide](../../docs/getting-started.md) for staging commands. When you adopt a publicly published package, remove the `includeBuild` block from the copied `settings.gradle` and set the published group and version in `build.gradle`.
