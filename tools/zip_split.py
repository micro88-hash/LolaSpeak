"""
Packs a folder into one ZIP (deflate, best compression) and splits it into parts of at most 50 MB.

    python tools/zip_split.py <folder> <out_dir> [name] [--part-mb 50]

Writes <out_dir>/<name>.zip.001, .002, ... plus SHA256SUMS.txt (of every part and of the whole zip).
Join the parts back (byte-wise concatenation, in order):
    Windows:  copy /b name.zip.001+name.zip.002+... name.zip     (or join.bat)
    Linux/macOS:  cat name.zip.0* > name.zip                     (or join.sh)
then unzip name.zip. Files that are already compressed (audio, video, images, APK, OBB) are stored with deflate
anyway; deflate falls back to near-stored size for them.
"""
import hashlib
import os
import sys
import zipfile

STORE_EXT = {".mp4", ".m4a", ".ogg", ".mp3", ".webp", ".jpg", ".jpeg", ".png", ".apk", ".gz", ".zip", ".aar", ".jar", ".obb"}


def main():
    args = sys.argv[1:]
    part_mb = 50
    if "--part-mb" in args:
        i = args.index("--part-mb"); part_mb = int(args[i + 1]); del args[i:i + 2]
    src, out_dir = os.path.abspath(args[0]), os.path.abspath(args[1])
    name = args[2] if len(args) > 2 else os.path.basename(src)
    os.makedirs(out_dir, exist_ok=True)
    zip_path = os.path.join(out_dir, name + ".zip")
    top = os.path.basename(src)
    files = []
    for base, dirs, names in os.walk(src):
        dirs.sort()
        for n in sorted(names):
            files.append(os.path.join(base, n))
    with zipfile.ZipFile(zip_path, "w", allowZip64=True) as zf:
        for i, path in enumerate(files, 1):
            arc = os.path.join(top, os.path.relpath(path, src)).replace(os.sep, "/")
            ext = os.path.splitext(path)[1].lower()
            # already-compressed formats: deflating them again costs time and gains < 1 %
            if ext in STORE_EXT:
                zf.write(path, arc, compress_type=zipfile.ZIP_STORED)
            else:
                zf.write(path, arc, compress_type=zipfile.ZIP_DEFLATED, compresslevel=9)
            if i % 2000 == 0:
                print(f"  {i}/{len(files)} files", flush=True)
    total = os.path.getsize(zip_path)
    part_size = part_mb * 1000 * 1000
    sums = []
    whole = hashlib.sha256()
    parts = []
    with open(zip_path, "rb") as fh:
        n = 0
        while True:
            chunk = fh.read(part_size)
            if not chunk:
                break
            n += 1
            part = f"{zip_path}.{n:03d}"
            with open(part, "wb") as out:
                out.write(chunk)
            whole.update(chunk)
            sums.append(f"{hashlib.sha256(chunk).hexdigest()}  {os.path.basename(part)}")
            parts.append(os.path.basename(part))
    os.remove(zip_path)
    sums.append(f"{whole.hexdigest()}  {name}.zip")
    with open(os.path.join(out_dir, "SHA256SUMS.txt"), "w", newline="\n") as fh:
        fh.write("\n".join(sums) + "\n")
    with open(os.path.join(out_dir, "join.bat"), "w", newline="\r\n") as fh:
        fh.write("@echo off\r\nrem Joins the parts into %s.zip, then unzip it.\r\ncopy /b %s %s.zip\r\n"
                 % (name, "+".join(parts), name))
    with open(os.path.join(out_dir, "join.sh"), "w", newline="\n") as fh:
        fh.write("#!/bin/sh\n# Joins the parts into %s.zip, then: unzip %s.zip\ncat %s > %s.zip\n"
                 % (name, name, " ".join(parts), name))
    print(f"{len(files)} files -> {total / 1e6:.0f} MB zip -> {len(parts)} parts of <= {part_mb} MB in {out_dir}")


if __name__ == "__main__":
    main()
