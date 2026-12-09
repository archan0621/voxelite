# Measure chunk I/O and rendering performance

## Core chunk I/O

Run `./gradlew -p examples/headless chunkIoBenchmark` from the core checkout. It checks each round trip before recording the result. For timing, serialize and load a fixture of known density into a temporary directory. Record blocks per chunk, encoded bytes, storage/filesystem, JDK, hardware, warmup and measured iterations. Record save and load timings separately. The benchmark measures two fixtures separately.

Example Cloud run on December 9, 2026 with Temurin 21.0.13, Linux x86_64 on AMD EPYC 9V74, and a temporary file on the overlay filesystem. Each fixture used 30 warmup and 100 measured round trips on one repeatedly overwritten file. Timings include buffered file I/O and do not measure durable writes or a full world save.

| Blocks | File size | Save median | Save p95 | Load median | Load p95 |
| ---: | ---: | ---: | ---: | ---: | ---: |
| 256 | 4,108 bytes | 0.158 ms | 0.245 ms | 0.281 ms | 0.382 ms |
| 4,096 | 65,548 bytes | 0.587 ms | 1.039 ms | 0.403 ms | 1.606 ms |

## Desktop rendering

Use the same OpenCraft commit, world seed, resolution, view distance and camera route for both runs. Warm up the world before recording. Collect median and 95th-percentile frame time, mesh compile and upload time, and rendered geometry. Record CPU/GPU and graphics driver versions with the results. Use separate runs for cold world generation and steady-state movement. The [performance logger](https://github.com/archan0621/voxelite/blob/main/src/main/java/kr/co/voxelite/util/PerformanceLogger.java) exposes the `opencraft.perf` JVM property for diagnostics.
