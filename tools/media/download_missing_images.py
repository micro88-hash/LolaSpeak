#!/usr/bin/env python3
"""Download the images that are still online-only into the local media folder.

Reads the online URLs from db/backend.db and saves each one as
    <OUT>/<table>/<column>/<column>_<primary key>.<ext>
which is the naming rule of the media folder that tools/media/build_local_media.py imports.

Usage:  python tools/media/download_missing_images.py [OUT_DIR]      (default H:/lola_media)

Files that already exist are kept; only missing ones are downloaded. A URL shared by
several rows is downloaded once and copied.
"""
import os
import shutil
import sqlite3
import sys
import urllib.parse
import urllib.request
from concurrent.futures import ThreadPoolExecutor

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
DB = os.path.join(ROOT, "db", "backend.db")
OUT = sys.argv[1] if len(sys.argv) > 1 else "H:/lola_media"

# (table, primary-key column, image columns)
TARGETS = [
    ("watch_video_info", "id", ["coverImage", "nextVideoCoverImage"]),
    ("watch_youtube_video_info", "videoId", ["image"]),
    ("watch_recommended_video_info", "videoId", ["coverImage"]),
]
IMAGE_EXT = {"webp", "jpg", "jpeg", "png", "gif"}
MAGIC = [(b"RIFF", "webp"), (b"\xff\xd8\xff", "jpg"), (b"\x89PNG", "png"), (b"GIF8", "gif")]


def fetch(url):
    parts = urllib.parse.urlsplit(url)
    safe = urllib.parse.urlunsplit((parts.scheme, parts.netloc,
                                    urllib.parse.quote(parts.path, safe="/%"), parts.query, ""))
    req = urllib.request.Request(safe, headers={"User-Agent": "Mozilla/5.0"})
    last = None
    for _ in range(3):
        try:
            with urllib.request.urlopen(req, timeout=60) as r:
                return r.read()
        except Exception as e:  # noqa: BLE001
            last = e
    raise last


def sniff(data, url):
    for magic, ext in MAGIC:
        if data.startswith(magic):
            return ext
    ext = urllib.parse.urlsplit(url).path.rsplit(".", 1)[-1].lower()
    return ext if ext in IMAGE_EXT else None


def main():
    db = sqlite3.connect("file:%s?mode=ro" % DB.replace("\\", "/"), uri=True)
    jobs = []   # (table, column, key, url)
    for table, pk, columns in TARGETS:
        for column in columns:
            for key, url in db.execute("select `%s`, `%s` from `%s` where `%s` like 'http%%'" % (pk, column, table, column)):
                jobs.append((table, column, key, url))
    urls = sorted({j[3] for j in jobs})
    print("rows: %d, distinct urls: %d, out: %s" % (len(jobs), len(urls), OUT))

    def get(url):
        try:
            data = fetch(url)
            return url, data, sniff(data, url), None
        except Exception as e:  # noqa: BLE001
            return url, None, None, str(e)

    with ThreadPoolExecutor(8) as pool:
        got = {u: (d, x, err) for u, d, x, err in pool.map(get, urls)}

    saved = kept = 0
    failed = []
    for table, column, key, url in jobs:
        data, ext, err = got[url]
        if data is None or ext is None:
            failed.append((table, column, key, err or "not an image"))
            continue
        folder = os.path.join(OUT, table, column)
        os.makedirs(folder, exist_ok=True)
        path = os.path.join(folder, "%s_%s.%s" % (column, key, ext))
        if os.path.exists(path):
            kept += 1
            continue
        with open(path, "wb") as fh:
            fh.write(data)
        saved += 1
    print("saved %d, already there %d, failed %d" % (saved, kept, len(failed)))
    for f in failed:
        print("  FAILED", f)


if __name__ == "__main__":
    main()
