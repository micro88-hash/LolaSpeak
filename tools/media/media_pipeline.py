"""
What happens to every image of the media folder on its way into the OBB (used by build_local_media.py):

  * a photo of a person       -> a simple flat avatar (tools/media/avatarize.py), WebP
  * any other image           -> re-encoded smaller (JPEG -> WebP, PNG -> lossless WebP) when that saves space
  * the result is cached in tools/media/.cache/ (keyed by the file's SHA-1 and the avatar code version), so a second
    run only processes new / changed files.  The source folder (H:/lola_media) is never modified.
"""
import hashlib
import io
import json
import os
import sys

from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
CACHE_DIR = os.path.join(HERE, ".cache")

# folders (table/column) whose pictures are not photos of people to replace: kept as they are (only re-encoded)
KEEP_PHOTOS = {
    "words_build_in_pack_info_info/cover",        # emoji
    "speak_phrases_packs_category/cover",         # icons
    "free_speaking_category_info/image",          # topic icons
    "free_speaking_category_info/smallImage",
}
# folder -> layout ("portrait" | "composite" | "collage"); the others are chosen by the size of the face
#   collage: the journey section pictures (5 rounded tiles: people, food, objects ...); only the people's tiles become
#   avatars (tools/media/collage.py)
FORCE_MODE = {
    "watch_youtube_video_info/image": "composite",      # covers with text and graphics: the text stays
    "journey_section_info_info/image": "collage",
    "journey_sections_item_info_info/image": "collage",
    "journey_next_section_info/image": "collage",
}
# single pictures of a kept folder that are converted anyway:  (folder, id) -> layout
#   "Culture" (a marble bust) and "About You" (a photo in a speech bubble) are topic icons that show a person
FORCE_ONE = {
    ("free_speaking_category_info/image", "12"): "portrait",
    ("free_speaking_category_info/smallImage", "12"): "portrait",
    ("free_speaking_category_info/image", "20"): "bubble",
    ("free_speaking_category_info/smallImage", "20"): "bubble",
}
# pictures that look like a face to the detector but are not a person: perceptual hashes (dHash) of two hands, a
# banknote portrait and a belly; every copy of those pictures (any folder) is kept as it is.
# (The marble statue "David" is a person-like picture: it becomes an avatar too.)
NOT_A_PERSON = (0x93121c88c1f19089, 0xc73ccfab60f40f03, 0x60cc8444c0010142)
# columns that show the same picture as another column of the same table (the avatar is built once, in a size that
# serves both):  column -> the column whose file is used
SAME_PICTURE_AS = {
    "free_speaking_item_info/smallImage": "free_speaking_item_info/image",
    "free_speaking_item_info/smallestImage": "free_speaking_item_info/image",
}

_avatarizer = None


def dhash(path):
    import numpy as np
    im = Image.open(path).convert("L").resize((9, 8), Image.LANCZOS)
    a = np.asarray(im, dtype=np.int16)
    bits = (a[:, 1:] > a[:, :-1]).flatten()
    return int("".join("1" if b else "0" for b in bits), 2)


def not_a_person(path):
    try:
        h = dhash(path)
    except Exception:  # noqa: BLE001
        return False
    return any(bin(h ^ ref).count("1") <= 6 for ref in NOT_A_PERSON)


def avatarizer():
    global _avatarizer
    if _avatarizer is None:
        import avatarize
        _avatarizer = avatarize.Avatarizer()
    return _avatarizer


def _webp(image, **kw):
    buf = io.BytesIO()
    image.save(buf, "WEBP", method=6, **kw)
    return buf.getvalue()


def avatar_of(path, folder, number):
    """(webp bytes, info) of the avatar of a photo, or (None, reason)."""
    import avatarize
    data = open(path, "rb").read()
    mode = FORCE_ONE.get((folder, str(number))) or FORCE_MODE.get(folder, "auto")
    import collage
    key = "%s_v%d_%s" % (hashlib.sha1(data).hexdigest(), avatarize.VERSION, mode)
    if mode == "collage":
        key += "%d" % collage.VERSION
    cache = os.path.join(CACHE_DIR, "avatars")
    os.makedirs(cache, exist_ok=True)
    hit, none = os.path.join(cache, key + ".webp"), os.path.join(cache, key + ".none")
    if os.path.exists(hit):
        return open(hit, "rb").read(), json.load(open(hit + ".json"))
    if os.path.exists(none):
        return None, open(none, encoding="utf-8").read()
    im = Image.open(path)
    im.load()
    if mode == "collage":
        res = collage.convert(im.convert("RGBA"), avatarizer())
    else:
        res = avatarizer().convert(im.convert("RGBA"), folder=folder, mode=mode)
    if res is None:
        reason = "no person in the collage" if mode == "collage" else (avatarizer().last_reason or "no face")
        open(none, "w", encoding="utf-8").write(reason)
        return None, reason
    image, info = res
    has_alpha = image.getchannel("A").getextrema()[0] < 250
    out = _webp(image if has_alpha else image.convert("RGB"), quality=90, alpha_quality=100)
    open(hit, "wb").write(out)
    json.dump(info, open(hit + ".json", "w"))
    return out, info


def reencode(path, ext):
    """(bytes, ext) of the image re-encoded smaller, or the file itself when that does not help."""
    data = open(path, "rb").read()
    if ext.lower() == "webp":
        return data, "webp"
    try:
        im = Image.open(path)
        im.load()
        has_alpha = im.mode in ("RGBA", "LA") or "transparency" in im.info
        im = im.convert("RGBA" if has_alpha else "RGB")
        out = _webp(im, lossless=True) if ext.lower() == "png" else _webp(im, quality=82)
    except Exception:  # noqa: BLE001
        return data, ext
    return (out, "webp") if len(out) < 0.9 * len(data) else (data, ext)


def process(table, column, number, path, ext, sibling_path=None):
    """-> (bytes, ext, kind, detail)   kind: avatar | photo-kept (a person that could not be drawn) | reencoded | original"""
    folder = "%s/%s" % (table, column)
    if folder in KEEP_PHOTOS and (folder, str(number)) not in FORCE_ONE:
        reason = "kept on purpose"
    elif not_a_person(path):
        reason = "not a person"
    else:
        source = sibling_path or path            # a smaller copy of the same picture uses the avatar of the big one
        data, info = avatar_of(source, SAME_PICTURE_AS.get(folder, folder), number)
        if data is not None:
            return data, "webp", "avatar", info
        reason = info
    out, new_ext = reencode(path, ext)
    kind = "reencoded" if (new_ext != ext or len(out) != os.path.getsize(path)) else "original"
    return out, new_ext, kind, reason


def _warm(job):
    path, folder = job
    import cv2
    cv2.setNumThreads(1)
    try:
        if not not_a_person(path):
            avatar_of(path, folder, 0)
    except Exception as e:  # noqa: BLE001
        return "%s: %s" % (path, e)
    return None


def prewarm(found, workers=None):
    """Fills the avatar cache of every picture in parallel (found: {(table, column): {id: (path, base, ext)}})."""
    from concurrent.futures import ProcessPoolExecutor
    jobs = []
    for (table, column), files in found.items():
        folder = "%s/%s" % (table, column)
        if folder in KEEP_PHOTOS or folder in SAME_PICTURE_AS:
            continue
        jobs += [(path, folder) for path, _, _ in files.values()]
    workers = workers or max(1, min(10, (os.cpu_count() or 2) - 2))
    print("avatars: %d pictures, %d processes" % (len(jobs), workers), flush=True)
    done = 0
    with ProcessPoolExecutor(workers) as pool:
        for err in pool.map(_warm, jobs, chunksize=4):
            done += 1
            if err:
                print("  failed:", err)
            if done % 200 == 0:
                print("  %d / %d" % (done, len(jobs)), flush=True)
