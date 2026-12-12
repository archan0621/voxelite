# Release and discovery guide

For application setup, see [Getting Started](getting-started.md). The staging steps below are for maintainers preparing and validating a release.

## Stage the three Maven libraries

The 0.1.0 release coordinates are `io.github.archan0621:{voxelite,voxelient,voxeliver}:0.1.0`. Stage from the four compatible sibling checkouts with JDK 21 and OpenCraft's Gradle 8.10 Wrapper. OpenCraft is the reference game and is outside the Maven publication.

```bash
stage="$(mktemp -d)/repository"
(
    cd opencraft
    ./gradlew build :voxelite:build :voxelient:build :voxeliver:build \
        :voxelite:publishMavenJavaPublicationToStagingRepository \
        :voxelient:publishMavenJavaPublicationToStagingRepository \
        :voxeliver:publishMavenJavaPublicationToStagingRepository \
        -PpublicationRepository="$stage"
)
```

Run the standalone package checks with JDK 17. The smoke build uses Maven POMs and resolves Voxelite's group only from the staged repository when the property is set. Each check declares one ecosystem dependency. The rendering check compiles mesh data on the CPU and the server check starts and stops a server world and exercises its packet codec through Netty’s embedded channel.

```bash
./voxelite/gradlew -p voxelite/examples/release-smoke clean verifyPackages \
    -PvoxeliteRepository="$stage"
```

## Sign and assemble the Portal bundle

Check the local signer with `gpg --list-secret-keys --keyid-format LONG`. Use the release owner's key and make its public key available to the key servers supported by Central. Enter any passphrase in GnuPG's local prompt. Keep key material and Portal credentials outside the repositories.

```bash
python3 voxelite/scripts/central-bundle.py "$stage" voxelite-0.1.0-central.zip \
    --key RELEASE_SIGNING_KEY_FINGERPRINT
```

The ZIP follows Maven's directory layout. It contains the three POMs and binary, sources and Javadoc JARs with verified detached signatures and MD5, SHA-1, SHA-256 and SHA-512 checksums. [Central requirements](https://central.sonatype.org/publish/requirements/) · [GPG and public key distribution](https://central.sonatype.org/publish/requirements/gpg/) · [Portal bundle format](https://central.sonatype.org/publish/publish-portal-upload/)

Voxelite attributes its seeded simplex sampler to [Gustavson’s public-domain Java reference](https://github.com/archan0621/voxelite/blob/v0.1.0/THIRD_PARTY_NOTICES.md#simplex-noise-provenance). The sampler preserved the tested terrain and saved-to-new chunk boundaries. For a separate OpenCraft binary release, review its [asset terms, source exceptions and dependencies](https://github.com/archan0621/Opencraft/blob/main/THIRD_PARTY_NOTICES.md).

## Verify a published release

Use JDK 17 and a fresh Gradle user home to verify the publicly released packages. Run the same standalone checks without the staging override. The consumer then resolves dependencies from Maven Central.

```bash
GRADLE_USER_HOME="$(mktemp -d)" ./voxelite/gradlew \
    -p voxelite/examples/release-smoke clean verifyPackages --refresh-dependencies
```

Record the four compatible commit SHAs and the JDK and Gradle versions in the release notes. Publish GitHub release notes after the Central-only checks pass.

## GitHub About and Topics

| Repository | About | Topics |
| --- | --- | --- |
| OpenCraft | A Minecraft-style voxel sandbox and reference game built with Java, LibGDX, and Voxelite. | minecraft-clone, voxel-game, java, libgdx, sandbox-game, multiplayer |
| Voxelite | A headless Java voxel game engine for chunk management, world persistence, and block physics. | voxel-engine, game-engine, java, libgdx, voxel, chunk-management |
| Voxelient | LibGDX voxel rendering, mesh scheduling, camera, and input for Java games built on Voxelite. | voxel-rendering, voxel-engine, libgdx, java, game-client, 3d-rendering |
| Voxeliver | A Java and Netty dedicated voxel game server for the Voxelite ecosystem. | voxel, game-server, multiplayer, netty, java, networking, dedicated-server |

Use the repository website field for the final public docs URL. Add `greedy-meshing` as a topic if you want to surface the comparison and legacy builder.

## Deploy and submit the docs

In Voxelite's GitHub Pages settings, select **GitHub Actions** as the source and run **Documentation** manually from `main`. If the Pages URL differs from the one in `mkdocs.yml`, update the canonical URL, `robots.txt` sitemap link and `llms.txt` links together. Confirm the homepage, getting-started guide and `sitemap.xml` return HTTP 200. Crawlers read `robots.txt` from the origin root. The copy under a GitHub Pages project path is useful when deploying the site to a dedicated domain, where it can be served from the root. Check the origin policy for OAI-SearchBot before submission. Verify ownership in Google Search Console and Bing Webmaster Tools, then submit the sitemap. [Google sitemap help](https://developers.google.com/search/docs/crawling-indexing/sitemaps/build-sitemap) · [Bing Webmaster Tools](https://www.bing.com/webmasters/)

## Share technical examples and measure discovery

For a voxel game directory submission, prepare the OpenCraft repository link, one original screenshot with a caption, the tested build instructions and feature list. For a technical post, use the visible-face versus greedy mesh guide and include sources, fixture settings and measured results. Link the relevant guide and source files from the post.

Once the site is public, record the same discovery queries monthly in new sessions. Collect the returned link and whether its documented example actually runs. Use generic queries before brand queries, such as “Java voxel game engine with chunk loading”, “LibGDX voxel renderer”, and “Java Netty voxel game server.”

| Date | Search engine or AI product | Exact query | Project surfaced | Source URL | Install attempted and result |
| --- | --- | --- | --- | --- | --- |
| | | | | | |
