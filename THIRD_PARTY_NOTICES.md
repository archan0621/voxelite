# Third-party notices

Voxelite publishes thin JARs. Dependencies are resolved separately and retain their upstream terms.

| Component | Use | License |
| --- | --- | --- |
| LibGDX 1.14.0 and gdx-jnigen-loader 2.5.2 | API and runtime. LibGDX headless backend and desktop natives are test dependencies. | [Apache-2.0](https://github.com/libgdx/libgdx/blob/1.14.0/LICENSE) |
| Gson 2.10.1 | API and runtime | [Apache-2.0](https://github.com/google/gson/blob/gson-parent-2.10.1/LICENSE) |
| JUnit 5.9.3, OpenTest4J and API Guardian | Tests | [EPL-2.0](https://github.com/junit-team/junit5/blob/r5.9.3/LICENSE.md) for JUnit; Apache-2.0 for OpenTest4J and API Guardian |
| Mockito 5.3.1, Byte Buddy and Objenesis | Tests | [MIT](https://github.com/mockito/mockito/blob/v5.3.1/LICENSE) for Mockito; Apache-2.0 for Byte Buddy and Objenesis |
| Gradle Wrapper 8.10 | Checked-in build scripts and wrapper JAR | [Apache-2.0](https://github.com/gradle/gradle/blob/v8.10.0/LICENSE) |

## Simplex noise provenance

Voxelite's `src/main/java/kr/co/voxelite/world/SimplexNoise.java` is adapted directly from [Stefan Gustavson's Java reference](https://itn-web.it.liu.se/~stegu76/simplexnoise/SimplexNoise.java), version **2012-03-09**. The downloaded source SHA-256 is `80419585f71d327a363f92106bcc90843c75aaf0b711ccd05d0babc1c39e9332`.

Gustavson placed the reference implementation in the public domain. Its source header is preserved and credits Peter Eastman's optimizations. Ken Perlin is credited for the simplex noise algorithm. Voxelite's own changes are covered by the project's Apache-2.0 license.

The adaptation retains the 2D and 3D sampling code, removes the unused 4D sampler, and replaces the fixed table with per-instance tables initialized by a seeded backward shuffle. The shuffle preserves the existing seed-to-permutation mapping. The constructor and both public `noise` overloads retain their previous signatures.
