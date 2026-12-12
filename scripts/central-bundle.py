#!/usr/bin/env python3
"""Sign staged Maven artifacts and assemble an upload-layout ZIP locally."""

import argparse
import hashlib
from pathlib import Path
import shutil
import subprocess
import tempfile
import zipfile


GROUP_PATH = Path("io/github/archan0621")
ARTIFACTS = ("voxelite", "voxelient", "voxeliver")
ARTIFACT_SUFFIXES = (".pom", ".jar", "-sources.jar", "-javadoc.jar")


def staged_artifacts(staging, version):
    for artifact in ARTIFACTS:
        directory = GROUP_PATH / artifact / version
        for suffix in ARTIFACT_SUFFIXES:
            relative = directory / f"{artifact}-{version}{suffix}"
            if not (staging / relative).is_file():
                raise SystemExit(f"Missing staged artifact: {relative}")
            yield relative


def bundle(staging, output, version, key):
    artifacts = list(staged_artifacts(staging, version))
    if output.exists():
        raise SystemExit(f"Bundle already exists: {output}")

    with tempfile.TemporaryDirectory(prefix="voxelite-central-") as scratch:
        scratch_dir = Path(scratch)
        for relative in artifacts:
            artifact = scratch_dir / relative
            artifact.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(staging / relative, artifact)
            signature = artifact.with_name(artifact.name + ".asc")
            subprocess.run(
                ["gpg", "--armor", "--local-user", key, "--output", str(signature),
                 "--detach-sign", str(artifact)],
                check=True,
            )
            subprocess.run(
                ["gpg", "--verify", str(signature), str(artifact)], check=True
            )
            data = artifact.read_bytes()
            for name in ("md5", "sha1", "sha256", "sha512"):
                digest = hashlib.new(name, data).hexdigest()
                artifact.with_name(f"{artifact.name}.{name}").write_text(
                    digest, encoding="ascii"
                )

        with zipfile.ZipFile(output, "x", compression=zipfile.ZIP_DEFLATED) as archive:
            for file in sorted(scratch_dir.rglob("*")):
                if file.is_file():
                    archive.write(file, file.relative_to(scratch_dir).as_posix())


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("staging", type=Path, help="Gradle Maven staging repository")
    parser.add_argument("output", type=Path, help="Path to a new ZIP file")
    parser.add_argument("--key", required=True, help="Local GPG signing key fingerprint")
    parser.add_argument("--version", default="0.1.0", help="Version in the staging repository")
    args = parser.parse_args()
    if not args.version or Path(args.version).name != args.version or args.version in {".", ".."}:
        parser.error("version must be a single path component")
    bundle(args.staging, args.output, args.version, args.key)
    print(f"Created {args.output}")


if __name__ == "__main__":
    main()
