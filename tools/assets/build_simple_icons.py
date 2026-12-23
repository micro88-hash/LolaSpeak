"""Replaces the photos / 3D renders of the offline content images with simple, meaningful flat icons.

Folders (app/src/main/assets):
  first_launch/   topic icons + covers, reviewer avatars, step icons of the first-launch questionnaire
  language_test/  the pictures of the vocabulary / grammar test

Every file keeps its name, size, format and channels, so the DB content (asset_json) and the app need no change.
The icons are Google Noto Color Emoji, the flat "2D" set (Apache License 2.0, github.com/googlefonts/noto-emoji),
downloaded into a cache folder on first use. The originals are read from --source (a backup made before the first
run; default: assets_images_backup next to the repository), so the script can be run again with other choices.

  icon    the icon, transparent background, filling the image
  cover   large topic card: soft two-colour gradient with the icon in the middle (opaque)
  avatar  reviewer picture: circle with a gradient and a person icon

usage: python tools/assets/build_simple_icons.py [--source DIR] [--cache DIR] [--sheet FILE]
Needs numpy + opencv-python.
"""
import argparse
import os
import sys
import tempfile
import urllib.request

import cv2
import numpy as np

REPO = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
ASSETS = os.path.join(REPO, "app", "src", "main", "assets")
NOTO_URL = "https://raw.githubusercontent.com/googlefonts/noto-emoji/main/2D/png/512/emoji_u{name}.png"

# file -> (kind, [code point names tried in order], gradient colours for cover / avatar: (top, bottom) as hex)
def e(*cps):
    return "_".join(cps)

FIRST_LAUNCH = {
    "abroad_copy_4es3fkm.webp": ("icon", ["1f30d"]),
    "adventure_icon.webp": ("icon", ["1fa82", "1f3c4"]),
    "adventurebig.webp": ("cover", ["1f3c4"], ("80DEEA", "00838F")),
    "apps_copy_j7etgtr.webp": ("icon", ["1f5a5"]),
    "art.webp": ("icon", ["1f3a8"]),
    "artbig.webp": ("cover", ["1f5bc"], ("CE93D8", "6A1B9A")),
    "beauty.webp": ("icon", ["1f460"]),
    "beautystylebig.webp": ("cover", ["1f484"], ("F8BBD0", "C2185B")),
    "business.webp": ("icon", ["1f4b0"]),
    "businessbig.webp": ("cover", ["1f3e2"], ("B0BEC5", "37474F")),
    "career_icon.webp": ("icon", ["1f4bc"]),
    "careerbig.webp": ("cover", ["1f454"], ("80CBC4", "00695C")),
    "daily.webp": ("icon", ["1f44b"]),
    "dailylifebig.webp": ("cover", ["1f4dd"], ("FFE082", "F9A825")),
    "doctor.webp": ("icon", ["1f3e5"]),
    "doctorbig.webp": ("cover", ["1fa7a"], ("A5D6A7", "2E7D32")),
    "elena_copy.webp": ("avatar", [e("1f469")], ("FFCC80", "EF6C00")),
    "embassy.webp": ("icon", ["1f5fd"]),
    "embassybig.webp": ("cover", ["1f3db"], ("B39DDB", "4527A0")),
    "food.webp": ("icon", ["1f951"]),
    "foodbig.webp": ("cover", ["1f957"], ("C5E1A5", "558B2F")),
    "frame_296483448.webp": ("icon", ["1f5ff"]),
    "gym.webp": ("icon", ["1f3cb"]),
    "gymbig.webp": ("cover", ["1f4aa"], ("FFAB91", "D84315")),
    "katya_copy.webp": ("avatar", [e("1f469", "200d", "1f9b0")], ("90CAF9", "1565C0")),
    "listening_copy_4ycnelw.webp": ("icon", ["1f3a7"]),
    "luba_copy.webp": ("avatar", [e("1f469", "200d", "1f9b1")], ("CE93D8", "6A1B9A")),
    "maria_copy.webp": ("avatar", [e("1f471", "200d", "2640")], ("80CBC4", "00695C")),
    "party.webp": ("icon", ["1f57a"]),
    "partybig.webp": ("cover", ["1f389"], ("F48FB1", "AD1457")),
    "politics.webp": ("icon", ["1f310"]),
    "politicsbig.webp": ("cover", ["1f5f3"], ("90CAF9", "1565C0")),
    "pronunciation_copy_o3xcdsy.webp": ("icon", ["1f444"]),
    "restaurant.webp": ("icon", ["1f37d"]),
    "restaurantbig.webp": ("cover", ["1f372"], ("EF9A9A", "C62828")),
    "romance_romance.webp": ("icon", ["1f49d"]),
    "romancebig.webp": ("cover", ["1f495"], ("F8BBD0", "AD1457")),
    "school_copy_mu7o281.webp": ("icon", ["1f392"]),
    "shopping.webp": ("icon", ["1f6cd"]),
    "shoppingbig.webp": ("cover", ["1f457"], ("FFCC80", "E65100")),
    "speaking_copy_gjmop4g.webp": ("icon", ["1f399"]),
    "tech.webp": ("icon", ["1f4f1"]),
    "techbig.webp": ("cover", ["1f4bb"], ("B0BEC5", "455A64")),
    "textbooks_copy_sjujkin.webp": ("icon", ["1f4da"]),
    "tonya_copy.webp": ("avatar", [e("1f469", "1f3fd")], ("FFF59D", "F57F17")),
    "travel_icon.webp": ("icon", ["2708"]),
    "travelbig.webp": ("cover", ["1f690"], ("81D4FA", "0277BD")),
    "tutor_copy_mprvnvc.webp": ("icon", ["1f453"]),
    "university_copy_x4gz91q.webp": ("icon", ["1f393"]),
    "vocabulary_copy_xppc5cj.webp": ("icon", ["1f524"]),
}

LANGUAGE_TEST = {
    "grammar_apple.webp": ("icon", ["1f34e"]),
    "grammar_book.webp": ("icon", ["1f4d6"]),
    "grammar_books.webp": ("icon", ["1f4da"]),
    "grammar_car.webp": ("icon", ["1f699"]),
    "grammar_cat.webp": ("icon", ["1f431"]),
    "grammar_chair.webp": ("icon", ["1fa91"]),
    "grammar_hat.webp": ("icon", ["1f3a9"]),
    "grammar_house.webp": ("icon", ["1f3e0"]),
    "grammar_key.webp": ("icon", ["1f511"]),
    "grammar_money.webp": ("icon", ["1f4b0"]),
    "grammar_scissors.webp": ("icon", ["2702"]),
    "lex_apple.webp": ("icon", ["1f34e"]),
    "lex_ball.webp": ("icon", ["1f3be"]),
    "lex_board.webp": ("icon", ["1fab5", "1f4cb"]),
    "lex_chair.webp": ("icon", ["1fa91"]),
    "lex_chicken.webp": ("icon", ["1f425"]),
    "lex_couple.webp": ("icon", ["1f491"]),
    "lex_happy.webp": ("icon", ["1f600"]),
    "lex_honey.webp": ("icon", ["1f36f"]),
    "lex_icecube.webp": ("icon", ["1f9ca"]),
    "lex_key.webp": ("icon", ["1f511"]),
    "lex_meat_.webp": ("icon", ["1f969"]),
    "lex_moon.webp": ("icon", ["1f315"]),
    "lex_produce.webp": ("icon", ["1f955"]),
    "lex_record.webp": ("icon", ["1f4bf"]),
    "lex_tea.webp": ("icon", ["1f375"]),
}


def noto(cps, cache):
    """The 512 px RGBA emoji for the first of [cps] that exists (also tried with a trailing variation selector)."""
    os.makedirs(cache, exist_ok=True)
    for name in cps:
        for variant in (name, name + "_fe0f"):
            path = os.path.join(cache, variant + ".png")
            if not os.path.exists(path):
                try:
                    with urllib.request.urlopen(NOTO_URL.format(name=variant), timeout=60) as r, open(path, "wb") as f:
                        f.write(r.read())
                except Exception:
                    continue
            img = cv2.imread(path, cv2.IMREAD_UNCHANGED)
            if img is not None:
                return img
    raise SystemExit(f"no Noto emoji for {cps}")


def rgb(hexcolor):
    return np.array([int(hexcolor[i:i + 2], 16) for i in (0, 2, 4)][::-1], np.float32)  # BGR


def place(canvas_bgr, canvas_alpha, emoji, scale, cx, cy):
    """Alpha-composites the emoji, scaled to `scale` of the canvas width, centred at (cx, cy) in fractions."""
    h, w = canvas_bgr.shape[:2]
    size = max(2, int(round(w * scale)))
    e = cv2.resize(emoji, (size, size), interpolation=cv2.INTER_AREA).astype(np.float32)
    x0 = int(round(cx * w - size / 2))
    y0 = int(round(cy * h - size / 2))
    xs, ys = max(0, x0), max(0, y0)
    xe, ye = min(w, x0 + size), min(h, y0 + size)
    if xe <= xs or ye <= ys:
        return
    piece = e[ys - y0:ye - y0, xs - x0:xe - x0]
    a = piece[..., 3:4] / 255.0
    region = canvas_bgr[ys:ye, xs:xe]
    canvas_bgr[ys:ye, xs:xe] = piece[..., :3] * a + region * (1 - a)
    if canvas_alpha is not None:
        ra = canvas_alpha[ys:ye, xs:xe]
        canvas_alpha[ys:ye, xs:xe] = np.maximum(ra, piece[..., 3])


def gradient(size, top, bottom):
    t = np.linspace(0, 1, size, dtype=np.float32)[:, None, None]
    img = rgb(top)[None, None, :] * (1 - t) + rgb(bottom)[None, None, :] * t
    img = np.repeat(img, size, axis=1)
    yy, xx = np.mgrid[0:size, 0:size].astype(np.float32)
    glow = np.exp(-(((xx - size * 0.5) ** 2 + (yy - size * 0.42) ** 2) / (2 * (size * 0.33) ** 2)))[..., None]
    return np.clip(img * (1 - 0.28 * glow) + 255 * 0.28 * glow, 0, 255)


def render(kind, emoji, size, channels, colors):
    if kind == "icon":
        canvas = np.zeros((size, size, 3), np.float32)
        alpha = np.zeros((size, size), np.float32)
        place(canvas, alpha, emoji, 0.94, 0.5, 0.5)
        return np.dstack([canvas, alpha]).astype(np.uint8)
    if kind == "cover":
        canvas = gradient(size, *colors)
        shadow = np.zeros((size, size, 4), np.float32)
        shadow[..., 3] = 0
        place(canvas, None, np.dstack([np.zeros((emoji.shape[0], emoji.shape[1], 3), np.float32), emoji[..., 3] * 0.22]), 0.64, 0.5, 0.56)
        place(canvas, None, emoji, 0.64, 0.5, 0.52)
        return np.clip(canvas, 0, 255).astype(np.uint8)
    if kind == "avatar":
        canvas = gradient(size, *colors)
        place(canvas, None, emoji, 0.86, 0.5, 0.56)
        yy, xx = np.mgrid[0:size, 0:size].astype(np.float32)
        r = size / 2
        alpha = np.clip((r - np.sqrt((xx - r + 0.5) ** 2 + (yy - r + 0.5) ** 2)) * 1.0 + 0.5, 0, 1) * 255
        return np.dstack([np.clip(canvas, 0, 255), alpha]).astype(np.uint8)
    raise ValueError(kind)


def write(path, img):
    ok = cv2.imwrite(path, img, [cv2.IMWRITE_WEBP_QUALITY, 101])  # > 100: lossless
    if not ok:
        raise SystemExit(f"cannot write {path}")


def sheet(folders, out):
    tiles = []
    for folder in folders:
        for f in sorted(os.listdir(folder)):
            if not f.lower().endswith((".webp", ".png")):
                continue
            img = cv2.imread(os.path.join(folder, f), cv2.IMREAD_UNCHANGED)
            h, w = img.shape[:2]
            s = 140 / max(h, w)
            small = cv2.resize(img, (max(1, int(w * s)), max(1, int(h * s))), interpolation=cv2.INTER_AREA)
            tile = np.full((150, 150, 3), (60, 50, 40), np.float32)
            if small.shape[2] == 4:
                a = small[..., 3:4] / 255.0
                rgb_ = small[..., :3]
            else:
                a = np.ones(small.shape[:2] + (1,), np.float32)
                rgb_ = small
            y, x = (150 - small.shape[0]) // 2, (150 - small.shape[1]) // 2
            region = tile[y:y + small.shape[0], x:x + small.shape[1]]
            tile[y:y + small.shape[0], x:x + small.shape[1]] = rgb_ * a + region * (1 - a)
            tile = tile.astype(np.uint8)
            cv2.putText(tile, f[:20], (2, 12), cv2.FONT_HERSHEY_SIMPLEX, 0.35, (255, 255, 255), 1)
            tiles.append(tile)
    cols = 8
    while len(tiles) % cols:
        tiles.append(np.zeros((150, 150, 3), np.uint8))
    cv2.imwrite(out, np.vstack([np.hstack(tiles[k:k + cols]) for k in range(0, len(tiles), cols)]))


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--source", default=os.path.join(REPO, "..", "asset_images_backup"))
    parser.add_argument("--cache", default=os.path.join(tempfile.gettempdir(), "noto_emoji_2d"))
    parser.add_argument("--sheet", default="")
    args = parser.parse_args()
    for folder, table in (("first_launch", FIRST_LAUNCH), ("language_test", LANGUAGE_TEST)):
        src_dir = os.path.join(args.source, folder)
        dst_dir = os.path.join(ASSETS, folder)
        missing = sorted(set(os.listdir(src_dir)) - set(table))
        if missing:
            sys.exit(f"{folder}: no icon chosen for {missing}")
        for name, spec in table.items():
            kind, cps = spec[0], spec[1]
            colors = spec[2] if len(spec) > 2 else None
            original = cv2.imread(os.path.join(src_dir, name), cv2.IMREAD_UNCHANGED)
            size, channels = original.shape[0], original.shape[2]
            img = render(kind, noto(cps, args.cache), size, channels, colors)
            write(os.path.join(dst_dir, name), img)
        print(f"{folder}: {len(table)} images")
    if args.sheet:
        sheet([os.path.join(ASSETS, "first_launch"), os.path.join(ASSETS, "language_test")], args.sheet)


if __name__ == "__main__":
    main()
