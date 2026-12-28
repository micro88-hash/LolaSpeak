#!/usr/bin/env python3
"""Re-encode the big videos of the OBB content (obb/content/video/*.mp4) smaller, in place.

    python tools/obb/optimize_videos.py [--crf 27] [--min-mb 1.0] [--dry-run]

H.264 (libx264, slow preset, yuv420p, faststart); resolution, frame rate and audio are kept (audio is copied).
A video is only replaced when the new file is at least 12% smaller and has the same number of frames,
so running it twice does nothing the second time.

ffmpeg comes from PATH, or from the `imageio-ffmpeg` package (pip install imageio-ffmpeg).
"""
import argparse
import os
import shutil
import subprocess
import sys
import tempfile

import cv2

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
VIDEO_DIR = os.path.join(ROOT, "obb", "content", "video")


def ffmpeg():
    exe = shutil.which("ffmpeg")
    if exe:
        return exe
    try:
        import imageio_ffmpeg
        return imageio_ffmpeg.get_ffmpeg_exe()
    except ImportError:
        sys.exit("ffmpeg not found: install it or `pip install imageio-ffmpeg`")


def frames(path):
    cap = cv2.VideoCapture(path)
    n = int(cap.get(cv2.CAP_PROP_FRAME_COUNT))
    cap.release()
    return n


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--crf", type=int, default=27)
    ap.add_argument("--min-mb", type=float, default=1.0, help="leave videos smaller than this alone")
    ap.add_argument("--dry-run", action="store_true")
    args = ap.parse_args()
    exe = ffmpeg()
    before = after = 0
    for name in sorted(os.listdir(VIDEO_DIR)):
        path = os.path.join(VIDEO_DIR, name)
        size = os.path.getsize(path)
        before += size
        if not name.endswith(".mp4") or size < args.min_mb * 1e6:
            after += size
            continue
        tmp = os.path.join(tempfile.gettempdir(), "lola_opt_" + name)
        cmd = [exe, "-y", "-v", "error", "-i", path, "-map", "0:v:0", "-map", "0:a?", "-c:v", "libx264", "-preset", "slow",
               "-crf", str(args.crf), "-pix_fmt", "yuv420p", "-profile:v", "high", "-c:a", "copy",
               "-movflags", "+faststart", tmp]
        subprocess.run(cmd, check=True)
        new = os.path.getsize(tmp)
        ok = new < 0.88 * size and frames(tmp) == frames(path)
        print("%-36s %6.1f MB -> %6.1f MB  %s" % (name, size / 1e6, new / 1e6, "replaced" if ok else "kept (not smaller / frames differ)"))
        if ok and not args.dry_run:
            shutil.copyfile(tmp, path)
            after += new
        else:
            after += size
        os.remove(tmp)
    print("videos: %.1f MB -> %.1f MB" % (before / 1e6, after / 1e6))


if __name__ == "__main__":
    main()
