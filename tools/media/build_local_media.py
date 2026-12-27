"""
Local images: copies the image folder into the OBB and writes the DB patch that points the image columns at them.

    python tools/media/build_local_media.py [H:/lola_media]

Input folder layout (naming rule): <table>/<column>/<column>_<id>.<webp|jpg|png>, <id> = the row's `id`.
Two folders have no table level, they are columns of journey_unit_item_info:  coverImage/, largePreviewImage/.
journey_sections_item_info_info/image/image_<n>: <n> is not the row id but the order of the 16 rows with a picture
(row id 52 + n; checked by comparing the files with the CDN images).

Every picture goes through tools/media/media_pipeline.py on its way: a photo of a person becomes a simple avatar
(tools/media/avatarize.py), any other picture is re-encoded smaller, identical results are stored once (the three sizes
of a free-speaking picture share one file). The source folder is never modified; results are cached in tools/media/.cache/.
Id-less text ids work too: watch_youtube_video_info/image/image_<videoId>.jpg (the file id is the table's key).

Output
  obb/content/media/<table>/<column>/<column>_<id>.<ext>      the images, packed into the OBB (services/obb/ObbAssets)
  tools/database/local_media.sql                              one UPDATE per image, applied by build_backend_db.py:
        UPDATE <table> SET <column>='file:///android_asset/media/<table>/<column>/<column>_<id>.<ext>' WHERE <column>='<old url>'
     (all rows that share the same URL get the same local file; Glide loads the path from the OBB, see
      ObbGlideModelLoader). Rows without a local file keep their URL.
  tools/media/local_media_report.txt                          what is missing (tables, columns, rows)
"""
import collections
import hashlib
import io
import json
import os
import re
import shutil
import sqlite3
import sys
import urllib.parse
import urllib.request
from concurrent.futures import ThreadPoolExecutor

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import generated_covers  # noqa: E402  (covers for the rows that have no picture)
import media_pipeline   # noqa: E402  (avatars + smaller images)

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
SRC = sys.argv[1] if len(sys.argv) > 1 else "H:/lola_media"
DB = os.path.join(ROOT, "db", "backend.db")
OUT_MEDIA = os.path.join(ROOT, "obb", "content", "media")
OUT_SQL = os.path.join(ROOT, "tools", "database", "local_media.sql")
OUT_REPORT = os.path.join(ROOT, "tools", "media", "local_media_report.txt")
OUT_MISSING = os.path.join(ROOT, "tools", "media", "missing_images.csv")
CACHE = os.path.join(ROOT, "tools", "media", "url_match_cache.json")   # "<file sha1>|<url>" -> true / false
PREFIX = "file:///android_asset/media/"

# folder (relative to SRC) -> (table, column)
FLAT = {"coverImage": ("journey_unit_item_info", "coverImage"),
        "largePreviewImage": ("journey_unit_item_info", "largePreviewImage")}
# (table, column) -> {file number: row id}  for tables whose file numbers are not row ids
RENUMBER = {("journey_sections_item_info_info", "image"): {n: 52 + n for n in range(1, 17)}}

# image columns of the DB that have no folder in SRC are found by scanning the DB (column name + http value)
IMAGE_EXT = ("webp", "jpg", "jpeg", "png", "gif")
IMAGE_COLUMN = re.compile(r"(?<!video)(?<!Video)image|cover(?!Video|video)|icon|logo|thumb|poster|avatar|picture", re.I)   # not video / audio columns


def q(db, sql, *a):
    return db.execute(sql, a).fetchall()


_cache = json.load(open(CACHE, encoding="utf-8")) if os.path.exists(CACHE) else {}


def same_picture(path, url):
    """True when the CDN image of `url` is the local file (identical bytes, or identical pixels re-encoded)."""
    data = open(path, "rb").read()
    key = hashlib.sha1(data).hexdigest() + "|" + url
    if key in _cache:
        return _cache[key]
    try:
        remote = urllib.request.urlopen(urllib.request.Request(urllib.parse.quote(url, safe=":/?&=%+#@~"), headers={"User-Agent": "lola"}), timeout=30).read()
    except Exception as e:                      # offline / dead link: do not cache, treat as "unknown"
        print("  could not download", url[:80], str(e)[:40])
        return None
    result = remote == data
    if not result:
        from PIL import Image, ImageChops, ImageStat
        a, b = Image.open(io.BytesIO(remote)).convert("RGB"), Image.open(io.BytesIO(data)).convert("RGB")
        result = a.size == b.size and sum(ImageStat.Stat(ImageChops.difference(a, b)).mean) / 3 < 1.0
    _cache[key] = result
    return result


def sql_str(s):
    return "'" + s.replace("'", "''") + "'"


def main():
    db = sqlite3.connect("file:%s?mode=ro" % DB.replace("\\", "/"), uri=True)
    # 1. the files
    found = {}   # (table, column) -> {id: filename}
    videos = {}  # (table, column) -> number of video files seen (not imported)
    for root, _, files in os.walk(SRC):
        rel = os.path.relpath(root, SRC).replace("\\", "/")
        parts = rel.split("/")
        if rel in FLAT:
            table, column = FLAT[rel]
        elif len(parts) == 2:
            table, column = parts
        else:
            continue
        for name in files:
            m = re.match(r"(.+)\.(\w+)$", name)
            if not m or not m.group(1).startswith(parts[-1] + "_") or len(m.group(1)) == len(parts[-1]) + 1:
                print("skipped (name does not follow <column>_<id>):", rel, name)
                continue
            if m.group(2).lower() not in IMAGE_EXT:   # videos (coverVideo, largePreviewVideo): not images, not imported
                videos[(table, column)] = videos.get((table, column), 0) + 1
                continue
            key = m.group(1)[len(parts[-1]) + 1:]     # the id: a number, or a text id such as a YouTube videoId
            found.setdefault((table, column), {})[key] = (os.path.join(root, name), parts[-1], m.group(2))

    media_pipeline.prewarm(found)   # avatars of all the photos of people, in parallel (cached)

    # 2. copy + statements
    shutil.rmtree(OUT_MEDIA, ignore_errors=True)
    statements, report, missing = [], [], []
    total_files = total_rows = 0
    stats, kept_persons, stored = {}, [], {}      # stats: per folder, how many avatar / reencoded / original
    bytes_in = bytes_out = deduplicated = 0
    for (table, column), files in sorted(found.items()):
        info = q(db, "pragma table_info(`%s`)" % table)
        cols = [r[1] for r in info]
        if column not in cols:
            report.append("FOLDER WITHOUT COLUMN: %s.%s (%d files)" % (table, column, len(files)))
            continue
        # the id used in the file names: the `id` column, else the primary key (`videoId` of the watch_* tables)
        pk = next((r for r in info if r[1] == "id"), None) or next((r for r in info if r[5] == 1), None)
        pk_name = pk[1] if pk else "id"
        if not pk or pk[2].upper() == "INTEGER":
            files = {int(k): v for k, v in files.items() if k.isdigit()}
        renumber = RENUMBER.get((table, column))
        rows = q(db, "select `%s`, `%s` from `%s` where `%s` like 'http%%'" % (pk_name, column, table, column))
        url_of = {}
        for rid, url in rows:
            url_of.setdefault(rid, set()).add(url)
        dest_dir = os.path.join(OUT_MEDIA, table, column)
        os.makedirs(dest_dir, exist_ok=True)
        used_urls, orphan = set(), []
        same = media_pipeline.SAME_PICTURE_AS.get("%s/%s" % (table, column))
        same_files = found.get(tuple(same.split("/")), {}) if same else {}
        for number, (path, base, ext) in sorted(files.items()):
            rid = renumber.get(number) if renumber else number
            # person -> avatar, other image -> re-encoded smaller; identical results are stored once
            sib = same_files.get(str(number))
            data, new_ext, kind, detail = media_pipeline.process(table, column, number, path, ext, sib[0] if sib else None)
            stats.setdefault((table, column), collections.Counter())[kind] += 1
            if kind != "avatar" and detail not in ("no face", "kept on purpose"):
                kept_persons.append((table, column, number, detail))
            bytes_in += os.path.getsize(path)
            digest = hashlib.sha1(data).hexdigest()
            if digest in stored:
                dest_rel = stored[digest]
                deduplicated += 1
            else:
                dest_name = "%s_%s.%s" % (base, number, new_ext)
                with open(os.path.join(dest_dir, dest_name), "wb") as fh:
                    fh.write(data)
                dest_rel = stored[digest] = "%s/%s/%s" % (table, column, dest_name)
                bytes_out += len(data)
                total_files += 1
            urls = url_of.get(rid)
            if not urls:
                orphan.append(number)
                continue
            candidates = sorted(urls)
            if len(candidates) > 1:   # one id, several pictures: find out which URL this file is (CDN comparison)
                with ThreadPoolExecutor(8) as pool:
                    verdict = list(pool.map(lambda u: same_picture(path, u), candidates))
                candidates = [u for u, v in zip(candidates, verdict) if v]
            for url in candidates:
                if url in used_urls:
                    continue
                used_urls.add(url)
                statements.append("UPDATE `%s` SET `%s`=%s WHERE `%s`=%s" % (
                    table, column, sql_str(PREFIX + dest_rel), column, sql_str(url)))
        covered = sum(1 for _, url in rows if url in used_urls)
        missing += [(table, column, rid, url) for rid, url in rows if url not in used_urls]
        total_rows += covered
        missing_rows = len(rows) - covered
        line = "%-34s %-28s files=%-4d rows with url=%-5d local=%-5d still online=%d" % (
            table, column, len(files), len(rows), covered, missing_rows)
        if orphan:
            line += "  | files without a row: %s" % orphan[:8]
        (report if missing_rows or orphan else []).append(line)
        print(line)

    # rows that have no picture at all (phrase packs without a cover): a generated avatar cover
    gen_statements, gen_count = generated_covers.build(db, OUT_MEDIA, PREFIX, sql_str)
    statements += gen_statements
    total_files += gen_count
    total_rows += gen_count
    if gen_count:
        print("generated covers: %d" % gen_count)
        report.append("GENERATED COVERS (rows with no picture): %d" % gen_count)

    with open(OUT_MISSING, "w", encoding="utf-8", newline="\n") as fh:
        fh.write("table,column,id,online_url   (expected file: <table>/<column>/<column>_<id>.webp)\n")
        for t, c, rid, url in sorted(missing):
            fh.write("%s,%s,%s,%s\n" % (t, c, rid, url))
    with open(CACHE, "w", encoding="utf-8") as fh:
        json.dump(_cache, fh, indent=0, sort_keys=True)
    with open(OUT_SQL, "w", encoding="utf-8", newline="\n") as fh:
        fh.write("-- generated by tools/media/build_local_media.py: image columns -> local files of the OBB (media/)\n")
        fh.write("\n".join(statements) + "\n")

    # 3. image columns that have no folder at all
    have = set(found)
    none = []
    tables = [r[0] for r in q(db, "select name from sqlite_master where type='table' and name not like 'sqlite_%' "
                                  "and name not like 'room_%'")]
    for table in tables:
        for c in [r[1] for r in q(db, "pragma table_info(`%s`)" % table)]:
            if (table, c) in have or not IMAGE_COLUMN.search(c):
                continue
            n = q(db, "select count(*) from `%s` where typeof(`%s`)='text' and `%s` like 'http%%' "
                      "and `%s` not like '%%.mp4%%' and `%s` not like '%%.mp3%%'" % (table, c, c, c, c))[0][0]
            if n:
                none.append((table, c, n))
    with open(OUT_REPORT, "w", encoding="utf-8", newline="\n") as fh:
        fh.write("LOCAL IMAGES REPORT (source %s)\n\n" % SRC)
        fh.write("Images: %d files stored (%d identical ones shared), %d rows now point at a local file.\n" % (
            total_files, deduplicated, total_rows))
        fh.write("Size: %.1f MB in the source folder -> %.1f MB in the OBB.\n\n" % (bytes_in / 1e6, bytes_out / 1e6))
        fh.write("WHAT WAS DONE (avatar = photo of a person drawn as a simple avatar, reencoded = same picture, smaller):\n")
        for (t, c), cnt in sorted(stats.items()):
            fh.write("  %-34s %-26s %s\n" % (t, c, ", ".join("%s %d" % (k, v) for k, v in sorted(cnt.items()))))
        fh.write("\nPHOTOS WITH A PERSON THAT WERE KEPT (no head-and-shoulders avatar possible):\n")
        for t, c, n, why in kept_persons:
            fh.write("  %-34s %-26s id %-6s %s\n" % (t, c, n, why))
        fh.write("\n")
        fh.write("TABLE / COLUMN WITHOUT AN IMAGE FOLDER (rows still use the online URL):\n")
        for t, c, n in none:
            fh.write("  %-34s %-22s %d rows\n" % (t, c, n))
        fh.write("\nVIDEO FILES IN THE FOLDER (not imported: the image loader does not play videos):\n")
        for (t, c), n in sorted(videos.items()):
            fh.write("  %-34s %-22s %d files\n" % (t, c, n))
        fh.write("\nFOLDERS WITH MISSING IMAGES (some rows of the table have no file):\n")
        for line in report:
            fh.write("  " + line + "\n")
    print("\nfiles stored: %d (%d shared), %.1f MB -> %.1f MB, rows local: %d, statements: %d" % (
        total_files, deduplicated, bytes_in / 1e6, bytes_out / 1e6, total_rows, len(statements)))
    print("avatars: %d, kept persons: %d" % (sum(c["avatar"] for c in stats.values()), len(kept_persons)))
    print("-> %s\n-> %s\n-> %s" % (OUT_MEDIA, OUT_SQL, OUT_REPORT))


if __name__ == "__main__":
    main()
