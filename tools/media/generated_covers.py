"""
Covers for the rows that have no picture at all (used by build_local_media.py).

The "Phrases - ..." packs of phrase_pack_info were added to the content without a cover, so their cards were empty.
Every such row gets a simple flat avatar on a soft gradient (the style of the other avatars), drawn from a fixed seed
of the row id, so a rebuild always gives the same picture.

    TARGETS = (table, column, key column, size)   rows whose column is NULL or '' are filled
"""
import io
import os
import random

from PIL import Image

import avatarize

TARGETS = (
    ("phrase_pack_info", "cover", "id", (489, 708)),    # the size of the other covers of this table
)

SKIN = ([255, 224, 196], [244, 194, 160], [226, 166, 120], [198, 134, 98], [150, 98, 70], [112, 72, 52])
HAIR = ([40, 28, 24], [74, 52, 36], [112, 78, 48], [170, 122, 68], [214, 178, 104], [150, 150, 154], [196, 70, 52])
SHIRT = ([196, 120, 112], [112, 150, 196], [124, 176, 140], [228, 186, 96], [150, 124, 190], [226, 226, 232],
         [60, 70, 96], [210, 140, 170], [90, 150, 160])
BACK = (([244, 214, 196], [214, 170, 190]), ([200, 226, 240], [150, 180, 214]), ([206, 232, 206], [150, 190, 160]),
        ([246, 232, 190], [226, 186, 120]), ([226, 212, 244], [170, 156, 216]), ([196, 232, 232], [120, 176, 188]),
        ([250, 214, 214], [220, 150, 160]), ([220, 226, 236], [150, 160, 190]))
STYLES = ("short", "short", "curly", "long", "wavy", "bob", "short", "curly")


def mixc(a, b, t):
    return [a[i] * (1 - t) + b[i] * t for i in range(3)]


def cover(seed, size):
    """RGB image of one generated cover."""
    rnd = random.Random(seed * 7919 + 13)
    w, h = size
    sp = {
        "skin": rnd.choice(SKIN), "hair": rnd.choice(HAIR), "shirt": rnd.choice(SHIRT),
        "style": rnd.choice(STYLES), "beard": None, "sunglasses": rnd.random() < 0.08,
    }
    s = 0.42 * w / 82.0                        # the regular bust of avatarize.centre(): head 42% of the width
    sp["scale"], sp["body_scale"] = s, s * 1.05
    sp["eye"] = (w / 2.0, 0.47 * h)            # a bit low: the 16:9 band the pack cards show is cut from the middle
    sp["angle"] = rnd.uniform(-4, 4)
    light, deep = rnd.choice(BACK)
    if rnd.random() < 0.5:
        light, deep = deep, light
    corners = [mixc(light, deep, rnd.uniform(0.0, 0.25)), mixc(light, deep, rnd.uniform(0.25, 0.6)),
               mixc(light, deep, rnd.uniform(0.4, 0.8)), mixc(light, deep, rnd.uniform(0.7, 1.0))]
    import numpy as np
    u = np.linspace(0, 1, w)[None, :, None]
    v = np.linspace(0, 1, h)[:, None, None]
    tl, tr, bl, br = [np.array(c, float) for c in corners]
    bg = tl * (1 - u) * (1 - v) + tr * u * (1 - v) + bl * (1 - u) * v + br * u * v
    canvas = Image.fromarray(np.clip(bg, 0, 255).astype("uint8")).convert("RGBA")
    svg = '<svg xmlns="http://www.w3.org/2000/svg" width="%d" height="%d" viewBox="0 0 %d %d">%s</svg>' % (
        w, h, w, h, avatarize.avatar_svg(sp))
    import resvg_py
    overlay = Image.open(io.BytesIO(bytes(resvg_py.svg_to_bytes(svg_string=svg, width=w, height=h)))).convert("RGBA")
    canvas.alpha_composite(overlay)
    return canvas.convert("RGB")


def build(db, out_media, prefix, sql_str):
    """Writes the covers into out_media; returns (UPDATE statements, number of covers)."""
    statements, count = [], 0
    for table, column, key, size in TARGETS:
        rows = db.execute("select `%s` from `%s` where `%s` is null or `%s`=''" % (key, table, column, column)).fetchall()
        if not rows:
            continue
        dest = os.path.join(out_media, table, column)
        os.makedirs(dest, exist_ok=True)
        for (rid,) in rows:
            name = "%s_%s.webp" % (column, rid)
            buf = io.BytesIO()
            cover(int(rid), size).save(buf, "WEBP", quality=86, method=6)
            with open(os.path.join(dest, name), "wb") as fh:
                fh.write(buf.getvalue())
            statements.append("UPDATE `%s` SET `%s`=%s WHERE `%s`=%s AND (`%s` IS NULL OR `%s`='')" % (
                table, column, sql_str(prefix + "%s/%s/%s" % (table, column, name)), key, rid, column, column))
            count += 1
    return statements, count
