# Build a voxel game with a coding agent

Start your project from the [independent Voxelite Starter](https://github.com/archan0621/voxelite-starter). It gives your agent a working desktop game, a headless test suite and an `AGENTS.md` guide. Ask it to run `./gradlew build :headless:run` before changing game rules, then verify interactive changes with `./gradlew :desktop:run`.

Give your agent the [API map](../api.md), the [headless starter](../getting-started.md) and the repository's `AGENTS.md` before asking it to implement a feature. For an independent project, use the published Maven Central coordinates in Getting Started and select only the modules it needs. Begin with a change the core can test without opening a window.

For example, ask the agent to add a flat terrain generator and test that adjacent chunks agree along their shared boundary. Then ask for a desktop view that renders the same block IDs and a test that placing a block changes the world. Require each example to compile against the checked-out API. For cross-repository work, record and compare all four Git revisions before diagnosing missing methods.
