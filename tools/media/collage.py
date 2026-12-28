"""
Journey section collages: 5 rounded tiles side by side, overlapping (small, medium, big centre, medium, small), on a
transparent background, 741 x 393. Every tile that shows a person becomes a simple flat avatar (avatarize.py); food,
objects, statues and icons stay as they are. The layout and the rounded corners are kept: only the visible part of each
tile is replaced, the transparency (alpha) of the original is reused.

    python tools/media/collage.py <in.webp> <out.webp>       (one picture, for checking)

Used by media_pipeline.py (mode "collage") for journey_section_info_info, journey_sections_item_info_info and
journey_next_section_info: the three tables show the same 16 collages.
"""
import hashlib

import numpy as np
from PIL import Image

VERSION = 1             # bump to rebuild the cached collages

# visible part of each tile in a 741 x 393 collage: (x0, x1, y0, y1); the tiles further back are hidden under the
# nearer ones, so these spans do not overlap
TILES_741 = [
    (0, 108, 87, 306),      # small left
    (108, 228, 51, 343),    # medium left
    (228, 514, 0, 393),     # centre
    (514, 634, 51, 343),    # medium right
    (634, 741, 87, 306),    # small right
]

# the face detector also fires on a pizza, cherries, an Oscar statuette and marble busts (scores 0.60 - 0.90); every
# real person in these collages scores 0.92 or more
MIN_FACE_SCORE = 0.92

# tiles that show a person seen from behind (no face to detect): picture key (see key()) -> tile numbers.
# The head is found with the person segmenter and the avatar is drawn there.
BACK_VIEW = {
    "533844cdb5": [2],      # woman in a red dress in a sea cave (section "Travel")
}


def key(rgba):
    """Short hash of the picture's pixels (the same for every copy, whatever the file format)."""
    return hashlib.sha1(rgba.convert("RGBA").resize((64, 34)).tobytes()).hexdigest()[:10]


def tiles(w, h):
    sx, sy = w / 741.0, h / 393.0
    return [(round(a * sx), round(b * sx), round(c * sy), round(d * sy)) for a, b, c, d in TILES_741]


def _flatten(crop):
    """The tile crop on an opaque background (its transparent rounded corners filled with the tile's median colour), so
    the avatarizer treats it as a photo and paints the background instead of leaving it transparent."""
    a = np.array(crop)
    alpha = a[:, :, 3] > 200
    if alpha.all():
        return crop.convert("RGB")
    fill = np.median(a[alpha][:, :3], axis=0).astype(np.uint8) if alpha.any() else np.zeros(3, np.uint8)
    rgb = a[:, :, :3].copy()
    rgb[~alpha] = fill
    return Image.fromarray(rgb)


def _head_from_mask(avatarizer, img):
    """A face entry (as Avatarizer.faces returns) placed on the head of the biggest person blob."""
    import cv2
    mask = avatarizer.person_mask(img).astype(np.uint8)
    n, lab, st, _ = cv2.connectedComponentsWithStats(mask)
    if n < 2:
        return None
    big = 1 + int(np.argmax(st[1:, cv2.CC_STAT_AREA]))
    ys, xs = np.where(lab == big)
    top, bottom = ys.min(), ys.max()
    band = xs[(ys >= top + 0.04 * (bottom - top)) & (ys <= top + 0.09 * (bottom - top))]
    if len(band) == 0:
        return None
    cx = float(np.median(band))
    fw = float(np.clip(0.11 * (bottom - top), 12, 0.6 * img.shape[1]))
    fh = 1.2 * fw
    x, y = cx - fw / 2, top + 0.35 * fw
    lm = np.array([[x + 0.3 * fw, y + 0.4 * fh], [x + 0.7 * fw, y + 0.4 * fh], [x + 0.5 * fw, y + 0.6 * fh],
                   [x + 0.35 * fw, y + 0.8 * fh], [x + 0.65 * fw, y + 0.8 * fh]])
    return {"box": [x, y, fw, fh], "lm": lm, "score": 0.99}


def _tile_avatar(avatarizer, flat, back_view):
    img = np.array(flat)
    if back_view:
        head = _head_from_mask(avatarizer, img)
        if head is None:
            return None
        found = [head]
    else:
        found = [f for f in avatarizer.faces(img) if f["score"] >= MIN_FACE_SCORE]
        if not found:
            return None
    real = avatarizer.faces
    avatarizer.faces = lambda _img: found       # convert() sees only the faces accepted here
    try:
        return avatarizer.convert(flat.convert("RGBA"), mode="portrait!")
    finally:
        avatarizer.faces = real


def convert(rgba, avatarizer):
    """(new RGBA collage, info) or None when no tile shows a person."""
    rgba = rgba.convert("RGBA")
    w, h = rgba.size
    out = np.array(rgba)
    back = BACK_VIEW.get(key(rgba), [])
    changed = []
    for i, (x0, x1, y0, y1) in enumerate(tiles(w, h)):
        res = _tile_avatar(avatarizer, _flatten(rgba.crop((x0, y0, x1, y1))), i in back)
        if res is None:
            continue
        av, info = res
        av = np.array(av.convert("RGB").resize((x1 - x0, y1 - y0), Image.LANCZOS))
        out[y0:y1, x0:x1, :3] = av          # alpha (rounded corners, overlaps) stays the original's
        changed.append({"tile": i, **info})
    if not changed:
        return None
    return Image.fromarray(out), {"mode": "collage", "tiles": changed}


if __name__ == "__main__":
    import sys
    import os
    sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
    import avatarize
    res = convert(Image.open(sys.argv[1]), avatarize.Avatarizer())
    if res is None:
        print("no person")
    else:
        res[0].save(sys.argv[2], "WEBP", quality=90, alpha_quality=100, method=6)
        print(res[1])
