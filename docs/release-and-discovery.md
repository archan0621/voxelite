# Release and discovery guide

## Stage a release

1. The four repositories license their project-authored source code under Apache-2.0. Before distributing OpenCraft binaries, review the [game asset terms, source exceptions and dependencies](https://github.com/archan0621/Opencraft/blob/main/THIRD_PARTY_NOTICES.md). Review [Voxelite’s simplex noise attribution](https://github.com/archan0621/voxelite/blob/main/THIRD_PARTY_NOTICES.md#simplex-noise-provenance) when reusing its source.
2. Match the four Git revisions and run OpenCraft's composite CI. This catches mismatches across the player, terrain and networking APIs.
3. From the directory containing all four repositories, choose a shared version and a new destination. Run the modules in order.

```bash
version=0.1.0
stage="$PWD/voxelite-release-$version"
for module in voxelite voxelient voxeliver; do
    (
        cd "$module"
        ./gradlew clean build publishMavenJavaPublicationToStagingRepository \
            -PvoxeliteVersion="$version" -PpublicationRepository="$stage"
    ) || exit
done
(
    cd voxelite
    ./gradlew -p examples/headless run \
        -PvoxeliteVersion="$version" -PvoxeliteRepository="$stage"
)
```

The file repository contains the POMs, binary JARs, source JARs and Javadoc JARs. Core and client use group `kr.co.archan`. Server uses `kr.co.archan.lab`. Confirm developer metadata and namespace ownership with Maven Central before publishing. If the namespaces need to change, update the module groups, project dependencies and example together. Use the maintainer's signing key and Portal credentials outside the repository to sign and validate the release bundle. [Maven Central publication requirements](https://central.sonatype.org/publish/requirements/) · [Portal bundle upload](https://central.sonatype.org/publish/publish-portal-upload/)

Tag the tested commits and create GitHub releases after confirming the artifacts resolve. Include the four compatible SHAs and note the JDK and Gradle versions. The [headless template](https://github.com/archan0621/voxelite/tree/main/examples/headless) can become an independent GitHub template repository once its dependency resolves from a public package repository.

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
