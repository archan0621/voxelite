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

`src/main/java/kr/co/voxelite/world/SimplexNoise.java` credits Ken Perlin and closely resembles [Stefan Gustavson's Java example](https://github.com/SRombauts/SimplexNoise/blob/master/references/SimplexNoise.java), which credits Peter Eastman's optimizations. [Gustavson put his example code in the public domain](https://www.itn.liu.se/~stegu76/simplexnoise/DSOnoises.html). The exact origin and terms of every portion of the local file could not be established from its history. The Apache-2.0 declaration covers project-authored portions and does not claim to relicense upstream portions.
