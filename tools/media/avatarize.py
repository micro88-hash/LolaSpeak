"""
Photos of people -> simple flat avatars (the same flat style as tools/first_launch/build_avatars.py).

    from avatarize import Avatarizer
    result = Avatarizer().convert(Image.open(path), folder="episode_info/cover")      # RGBA image, or None
    # None = the picture has no person that can be drawn as an avatar (kept as it is)

How it works
  1. finds the faces (YuNet face detector, OpenCV DNN) and, per face, the five landmarks (eyes, nose, mouth corners);
  2. finds the person pixels (PP-HumanSeg, OpenCV DNN);
  3. reads the look of every person from the photo: skin tone, hair colour and length, beard, sunglasses, shirt colour;
  4. draws one avatar per face as an SVG (resvg) at the face position, with the person's own colours.
  Layouts:
    portrait   the picture is regenerated: a smooth background of the colours of the photo's corners + the avatars,
               always a regular head-and-shoulders bust in the middle of the picture (whatever the framing of the
               photo: close-up, full body, a small figure in a scene), so any crop (circle, card) shows the head.
               Transparent photos keep their transparent background (the bust fades out at the bottom).
    composite  pictures with text / graphics / several things (YouTube covers, collages): the person is erased from
               the photo (inpainting) and the avatar is drawn on top, so text and graphics stay.
    bubble     a photo in a speech-bubble icon: only the photo inside the bubble is replaced by the avatar.
  Pictures with no usable face (or a face smaller than 5% of the picture) are left alone (convert() returns None).

The two models (about 6.4 MB) are downloaded once to tools/media/models/ (OpenCV model zoo).
"""
import io
import math
import os
import urllib.request

import cv2
import numpy as np
from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
MODELS = os.path.join(HERE, "models")
YUNET = os.path.join(MODELS, "face_detection_yunet_2023mar.onnx")
SEG = os.path.join(MODELS, "human_segmentation_pphumanseg_2023mar.onnx")
ZOO = "https://github.com/opencv/opencv_zoo/raw/main/models/"
MODEL_URLS = {
    YUNET: ZOO + "face_detection_yunet/face_detection_yunet_2023mar.onnx",
    SEG: ZOO + "human_segmentation_pphumanseg/human_segmentation_pphumanseg_2023mar.onnx",
}
VERSION = 4                 # bump when the drawing / analysis changes (invalidates the importer's cache)
MAX_SIDE = 768              # avatars are flat art: rendered at most this big
DARK = "#2B2B33"


def ensure_models():
    os.makedirs(MODELS, exist_ok=True)
    for path, url in MODEL_URLS.items():
        if os.path.exists(path) and os.path.getsize(path) > 100_000:
            continue
        for attempt in range(3):
            try:
                with urllib.request.urlopen(url, timeout=120) as r, open(path, "wb") as fh:
                    fh.write(r.read())
                break
            except Exception as e:  # noqa: BLE001
                if attempt == 2:
                    raise RuntimeError("could not download %s: %s" % (url, e))


# ------------------------------------------------------------------------------------------- helpers
def to_rgb(rgba):
    """RGBA PIL image -> RGB numpy (transparent parts flattened onto grey, so that they are neither face nor hair)."""
    bg = Image.new("RGBA", rgba.size, (128, 128, 128, 255))
    bg.alpha_composite(rgba)
    return np.array(bg.convert("RGB"))


def hexc(c):
    return "#%02X%02X%02X" % tuple(int(max(0, min(255, round(v)))) for v in c)


def lum(c):
    return 0.299 * c[0] + 0.587 * c[1] + 0.114 * c[2]


def dist(a, b):
    return float(np.linalg.norm(np.asarray(a, float) - np.asarray(b, float)))


def shade(c, f):
    return [v * f for v in c]


def mix(a, b, t):
    return [x * (1 - t) + y * t for x, y in zip(a, b)]


def patch(img, cx, cy, rx, ry, mask=None):
    """Pixels of the ellipse-ish box around (cx, cy); only person pixels when a mask is given."""
    h, w = img.shape[:2]
    x0, x1 = int(max(0, cx - rx)), int(min(w, cx + rx + 1))
    y0, y1 = int(max(0, cy - ry)), int(min(h, cy + ry + 1))
    if x1 <= x0 or y1 <= y0:
        return np.zeros((0, 3))
    block = img[y0:y1, x0:x1].reshape(-1, 3)
    if mask is not None:
        block = block[mask[y0:y1, x0:x1].reshape(-1)]
    return block


def median(px, default=None):
    return np.median(px, axis=0) if len(px) >= 12 else default


# ------------------------------------------------------------------------------------------- the avatar
SKIN_DEFAULT = [226, 166, 120]
HAIR_DEFAULT = [60, 42, 30]
SHIRT_DEFAULT = [140, 170, 200]


def person_parts(sp):
    """SVG of one avatar in a 200 x 200 template (eyes at y=88, x=86/114). Returns (back, body, head)."""
    skin, hair, shirt = hexc(sp["skin"]), hexc(sp["hair"]), hexc(sp["shirt"])
    neck = hexc(shade(sp["skin"], 0.88))
    style, beard = sp["style"], sp.get("beard")

    def path(d, fill=None, stroke=None, width=0, extra=""):
        a = 'd="%s"' % d
        a += ' fill="%s"' % fill if fill else ' fill="none"'
        if stroke:
            a += ' stroke="%s" stroke-width="%s" stroke-linecap="round"' % (stroke, width)
        return "<path %s %s/>" % (a, extra)

    def circle(cx, cy, r, fill, extra=""):
        return '<circle cx="%s" cy="%s" r="%s" fill="%s" %s/>' % (cx, cy, r, fill, extra)

    back, body, head = [], [], []
    if style == "long":
        back.append(path("M52,92 C44,40 76,32 100,32 C124,32 156,40 148,92 L154,150 C140,160 60,160 46,150 Z", hair))
    elif style == "wavy":
        back.append(path("M50,92 C40,38 76,30 100,30 C124,30 160,38 150,92 C160,110 150,124 156,146 "
                         "C146,158 134,148 130,140 L70,140 C66,148 54,158 44,146 C50,124 40,110 50,92 Z", hair))
    elif style == "bob":
        back.append(path("M52,95 C46,42 78,34 100,34 C122,34 154,42 148,95 L148,118 C140,126 60,126 52,118 Z", hair))
    body.append(path("M22,900 L22,176 C22,150 58,138 100,138 C142,138 178,150 178,176 L178,900 Z", shirt))
    body.append(path("M86,112 L114,112 L114,140 C108,148 92,148 86,140 Z", neck))
    head.append(circle(60, 90, 7, skin))
    head.append(circle(140, 90, 7, skin))
    head.append(circle(100, 86, 41, skin))
    if beard is not None:
        head.append(path("M60,92 C60,132 78,144 100,144 C122,144 140,132 140,92 C136,112 126,118 100,118 C74,118 64,112 60,92 Z", hexc(beard)))
    if style == "long":
        head.append(path("M58,86 C58,50 78,44 100,44 C124,44 142,50 142,86 C128,70 112,62 98,58 C84,66 68,76 58,86 Z", hair))
    elif style == "wavy":
        head.append(path("M58,84 C56,50 80,42 100,42 C122,42 144,50 142,84 C130,72 118,60 104,56 C92,66 74,76 58,84 Z", hair))
    elif style == "bob":
        head.append(path("M56,88 C54,48 78,42 100,42 C122,42 146,48 144,88 C128,76 118,64 100,60 C84,66 72,78 56,88 Z", hair))
    elif style == "short":
        head.append(path("M59,82 C56,48 80,40 100,40 C120,40 144,48 141,82 C132,66 118,62 100,62 C82,62 68,66 59,82 Z", hair))
    elif style == "curly":
        for cx, cy, r in ((66, 62, 16), (84, 50, 17), (104, 46, 18), (124, 50, 17), (140, 64, 16), (62, 80, 11), (142, 80, 11)):
            head.append(circle(cx, cy, r, hair))
    # face
    if sp.get("sunglasses"):
        head.append('<rect x="68" y="79" width="27" height="18" rx="7" fill="%s"/>' % DARK)
        head.append('<rect x="105" y="79" width="27" height="18" rx="7" fill="%s"/>' % DARK)
        head.append(path("M94,86 L106,86", stroke=DARK, width=3))
    else:
        head.append(circle(86, 88, 4, DARK))
        head.append(circle(114, 88, 4, DARK))
    blush = hexc(mix(sp["skin"], [235, 110, 100], 0.55))
    head.append(circle(77, 100, 6, blush, 'fill-opacity="0.45"'))
    head.append(circle(123, 100, 6, blush, 'fill-opacity="0.45"'))
    head.append(path("M88,105 Q100,116 112,105", stroke="#F6E3D2" if beard is not None else DARK, width=3))
    return "".join(back), "".join(body), "".join(head)


def avatar_svg(sp):
    """SVG fragment of one avatar placed in picture pixels."""
    back, body, head = person_parts(sp)
    ex, ey = sp["eye"]
    s, bx, ang = sp["scale"], sp["body_scale"], sp["angle"]
    ht = 'translate(%.2f,%.2f) rotate(%.2f) scale(%.4f) translate(-100,-88)' % (ex, ey, ang, s)
    bt = 'translate(%.2f,%.2f) scale(%.4f,%.4f) translate(-100,-88)' % (ex, ey, bx, s)
    return '<g transform="%s">%s</g><g transform="%s">%s</g><g transform="%s">%s</g>' % (ht, back, bt, body, ht, head)


# ------------------------------------------------------------------------------------------- the engine
class Avatarizer:
    def __init__(self):
        ensure_models()
        self.detector = cv2.FaceDetectorYN.create(YUNET, "", (320, 320), 0.6, 0.3, 5000)
        self.seg = cv2.dnn.readNet(SEG)
        self.last_reason = ""        # why convert() returned None

    # -- detection
    def faces(self, img):
        h, w = img.shape[:2]
        found = []
        for scale in (1.0, 2.0, 0.5):
            if scale == 2.0 and min(h, w) > 700:
                continue
            if scale == 0.5 and max(h, w) < 1300:
                continue
            im = cv2.resize(img, None, fx=scale, fy=scale, interpolation=cv2.INTER_CUBIC if scale > 1 else cv2.INTER_AREA)
            self.detector.setInputSize((im.shape[1], im.shape[0]))
            _, res = self.detector.detect(np.ascontiguousarray(im[:, :, ::-1]))
            for r in (res if res is not None else []):
                found.append({"box": [float(v) / scale for v in r[0:4]],
                              "lm": np.array(r[4:14], float).reshape(5, 2) / scale, "score": float(r[14])})
        found.sort(key=lambda f: -f["score"])
        keep = []
        for f in found:
            if all(iou(f["box"], k["box"]) < 0.35 for k in keep):
                keep.append(f)
        return [f for f in keep if f["box"][2] >= 0.03 * min(h, w)]

    def person_mask(self, img):
        h, w = img.shape[:2]
        blob = (cv2.resize(img, (192, 192)).astype(np.float32) / 255.0 - 0.5) / 0.5
        self.seg.setInput(cv2.dnn.blobFromImage(blob))
        out = self.seg.forward()[0]
        logit = cv2.resize(out[1] - out[0], (w, h), interpolation=cv2.INTER_LINEAR)
        mask = (logit > 0).astype(np.uint8)
        return cv2.morphologyEx(mask, cv2.MORPH_CLOSE, np.ones((5, 5), np.uint8)) > 0

    # -- analysis of one face
    def describe(self, img, mask, f, index, big=False):
        h, w = img.shape[:2]
        x, y, fw, fh = f["box"]
        rel_face = fw / min(h, w)
        re, le, nose, mr, ml = f["lm"]
        d = max(8.0, float(np.hypot(*(le - re))))
        angle = float(np.degrees(np.arctan2(le[1] - re[1], le[0] - re[0])))
        angle = max(-18.0, min(18.0, angle))
        eye = (re + le) / 2
        cx = eye[0]
        # skin: the skin-coloured pixels inside the face box (YCrCb test), without shadows (eyes, brows, beard)
        skin = np.array(SKIN_DEFAULT, float)
        inner = patch(img, x + fw / 2, y + 0.55 * fh, 0.35 * fw, 0.35 * fh)
        if len(inner) > 30:
            ycc = cv2.cvtColor(np.ascontiguousarray(inner.reshape(-1, 1, 3)), cv2.COLOR_RGB2YCrCb).reshape(-1, 3)
            px = inner[(ycc[:, 1] >= 133) & (ycc[:, 1] <= 175) & (ycc[:, 2] >= 75) & (ycc[:, 2] <= 130)]
            if len(px) > 30:
                ls = px @ np.array([0.299, 0.587, 0.114])
                lo, hi = np.percentile(ls, [50, 95])
                skin = np.minimum(255, np.median(px[(ls >= lo) & (ls <= hi)], axis=0) * 1.04)
        # hair: the pixels above the forehead that are not skin (none = probably bald)
        band = patch(img, cx, y - 0.22 * fh, 0.5 * fw, 0.3 * fh, mask)
        if len(band) < 40:
            band = patch(img, cx, y - 0.22 * fh, 0.5 * fw, 0.3 * fh)
        hair, no_hair = None, False
        if len(band) >= 40:
            ycc = cv2.cvtColor(np.ascontiguousarray(band.reshape(-1, 1, 3)), cv2.COLOR_RGB2YCrCb).reshape(-1, 3)
            skinlike = (ycc[:, 1] >= 133) & (ycc[:, 1] <= 175) & (ycc[:, 2] >= 75) & (ycc[:, 2] <= 130) & \
                       (np.abs(band @ np.array([0.299, 0.587, 0.114]) - lum(skin)) < 45)
            if (~skinlike).mean() < 0.3:
                no_hair = True
            else:
                hair = np.median(band[~skinlike], axis=0)
        if hair is None:
            hair = np.array(HAIR_DEFAULT, float)
        bald = False
        # volume above the head
        volume = 0.0
        if not no_hair:
            for k in range(1, 12):
                row = patch(img, cx, y - k * 0.06 * fh, 0.5 * d, 2, mask)
                if len(row) < 6 or np.mean([dist(p, hair) < 60 for p in row]) < 0.5:
                    break
                volume = k * 0.06
        # clothes: the person pixels below the chin that are neither skin nor hair
        below = patch(img, cx, y + fh * 1.55, 0.55 * fw, 0.45 * fh, mask)
        shirt = None
        if len(below) > 30:
            far = np.array([dist(p, skin) > 48 and dist(p, hair) > 36 for p in below[::2]])
            if far.mean() > 0.25:
                shirt = np.median(below[::2][far], axis=0)
        if shirt is None:
            shirt = np.array(SHIRT_DEFAULT, float)

        # hair beside / below the face
        def side(sign, y0, y1):
            xs = x - 0.25 * fw if sign < 0 else x + fw + 0.25 * fw
            px = patch(img, xs, y + (y0 + y1) / 2 * fh, 0.2 * fw, (y1 - y0) / 2 * fh, mask)
            if len(px) <= 20:
                return 0.0
            ycc = cv2.cvtColor(np.ascontiguousarray(px.reshape(-1, 1, 3)), cv2.COLOR_RGB2YCrCb).reshape(-1, 3)
            skinlike = (ycc[:, 1] >= 133) & (ycc[:, 1] <= 175) & (ycc[:, 2] >= 75) & (ycc[:, 2] <= 130) & \
                       (np.abs(px @ np.array([0.299, 0.587, 0.114]) - lum(skin)) < 45)
            far_shirt = np.linalg.norm(px - shirt, axis=1) > 50
            hairlike = np.linalg.norm(px - hair, axis=1) < 60       # the colour of this person's hair (not the background)
            return float(np.mean(~skinlike & far_shirt & hairlike))
        near = (side(-1, 0.4, 1.1) + side(1, 0.4, 1.1)) / 2
        low = (side(-1, 1.15, 1.7) + side(1, 1.15, 1.7)) / 2
        # beard: dark stubble round the mouth and chin
        mouth = (mr + ml) / 2
        chin_y = y + 0.92 * fh                  # the box bottom is below the chin: stay on the face
        bpx = patch(img, mouth[0], mouth[1] + 0.12 * fh + (chin_y - mouth[1] - 0.12 * fh) / 2, 0.34 * fw,
                    max(2.0, (chin_y - mouth[1] - 0.12 * fh) / 2), mask)
        beard = None
        if len(bpx) > 40:                        # a beard = most of the chin is clearly darker than the skin
            ls = bpx @ np.array([0.299, 0.587, 0.114])
            dark = ls < 0.6 * lum(skin)
            if dark.mean() > 0.62 and lum(skin) > 90:
                b = np.median(bpx[dark], axis=0)
                # also dark beside the mouth corners (a neck shadow or a scarf is not), and of the hair's colour
                sides = np.vstack([patch(img, mr[0] - 0.1 * fw, mouth[1] + 0.12 * fh, 0.09 * fw, 0.09 * fh, mask),
                                   patch(img, ml[0] + 0.1 * fw, mouth[1] + 0.12 * fh, 0.09 * fw, 0.09 * fh, mask)])
                side_dark = float(np.mean(sides @ np.array([0.299, 0.587, 0.114]) < 0.65 * lum(skin))) if len(sides) > 20 else 0.0
                if side_dark > 0.55 and dist(b, hair) < 55 and dist(b, shirt) > 45:
                    beard = b
        long_hair = near > 0.45 and low > 0.45
        if beard is not None and not (near > 0.65 and low > 0.65):
            long_hair = False                       # bearded: long hair only when it is really long
        if no_hair and not big and rel_face < 0.2:
            # a small face: the few pixels above the forehead say nothing (a person far away is not bald): dark short hair
            no_hair, hair = False, np.array(shade(skin, 0.38), float)
        bald = no_hair and (near < 0.25 or big)      # in a close-up the background beside the head fools `near`
        if bald:
            style = "bald"
        elif long_hair:
            style = "wavy" if index % 2 else "long"
        elif near > 0.35 and low > 0.25 and beard is None:
            style = "bob"
        elif volume > 0.3 or near > 0.35:
            style = "curly"
        else:
            style = "short"
        # sunglasses: both eyes dark
        sun = False
        eyes = [patch(img, p[0], p[1], 0.22 * d, 0.14 * d) for p in (re, le)]
        if all(len(e) > 6 for e in eyes):
            sun = lum(np.mean(np.vstack(eyes), axis=0)) < 0.38 * lum(skin) and lum(skin) > 70
        # shoulder width: the person mask across the shoulders
        row_y = int(min(h - 1, y + fh * 1.45))
        shoulders = 2.7 * fw
        if mask is not None and 0 <= row_y < h:
            row = mask[row_y]
            c = int(min(max(cx, 0), w - 1))
            if row[c]:
                l = r = c
                while l > 0 and row[l - 1]:
                    l -= 1
                while r < w - 1 and row[r + 1]:
                    r += 1
                shoulders = r - l
        shoulders = float(min(max(shoulders, 1.9 * fw), 3.4 * fw))
        scale = fw / 66.0                            # the template head is 82 wide, the face box a bit narrower
        return {
            "eye": (float(eye[0]), float(eye[1])), "angle": angle, "scale": scale,
            "body_scale": shoulders / 156.0, "skin": skin, "hair": hair, "style": style, "shirt": shirt,
            "beard": beard, "sunglasses": sun, "face": (x, y, fw, fh), "mouth_y": float(mouth[1]),
        }

    # -- the picture
    def bubble(self, rgba):
        """A photo inside a speech-bubble icon (white ring + tail, transparent outside): the photo disc becomes an avatar."""
        arr = np.array(rgba)
        rgb = arr[:, :, :3].astype(int)
        inner = ((arr[:, :, 3] > 200) & (rgb.min(axis=2) < 225)).astype(np.uint8)       # not the white ring / transparent
        inner = cv2.morphologyEx(inner, cv2.MORPH_CLOSE, np.ones((7, 7), np.uint8))
        n, lab, stats, _ = cv2.connectedComponentsWithStats(inner)
        if n < 2:
            self.last_reason = "no photo in the bubble"
            return None
        disc = (lab == 1 + int(np.argmax(stats[1:, cv2.CC_STAT_AREA]))).astype(np.uint8)
        cnts, _ = cv2.findContours(disc, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)
        filled = np.zeros_like(disc)
        cv2.drawContours(filled, cnts, -1, 1, -1)
        ys, xs = np.where(filled)
        x0, x1, y0, y1 = xs.min(), xs.max() + 1, ys.min(), ys.max() + 1
        m = filled[y0:y1, x0:x1].astype(bool)
        crop = arr[y0:y1, x0:x1, :3].copy()
        k = max(3, int(0.06 * min(m.shape))) | 1
        rim = m & ~(cv2.erode(m.astype(np.uint8), cv2.getStructuringElement(cv2.MORPH_ELLIPSE, (k, k))) > 0)
        crop[~m] = np.median(crop[rim], axis=0) if rim.any() else 200
        res = self.convert(Image.fromarray(crop).convert("RGBA"), mode="portrait")
        if res is None:
            return None
        av = np.array(res[0].convert("RGB").resize((x1 - x0, y1 - y0), Image.LANCZOS))
        out = arr.copy()
        region = out[y0:y1, x0:x1]
        region[m, :3] = av[m]
        return Image.fromarray(out), {"mode": "bubble", "faces": 1, "rel": res[1]["rel"]}

    def convert(self, rgba, folder="", mode="auto"):
        """Returns (RGBA image, info dict) or None when there is nothing to convert."""
        if mode == "bubble":
            return self.bubble(rgba)
        force = mode.endswith("!")          # "composite!": convert whatever the size of the figure
        mode = mode.rstrip("!")
        img = to_rgb(rgba)
        h, w = img.shape[:2]
        faces = self.faces(img)
        self.last_reason = ""
        if not faces:
            self.last_reason = "no face"
            return None
        main = max(f["box"][2] for f in faces)
        rel = main / min(h, w)
        if rel < 0.05:
            self.last_reason = "face too small"
            return None
        # the main face is always kept: among the biggest faces, the one the detector is surest about
        best = max((f for f in faces if f["box"][2] >= 0.85 * main), key=lambda f: f["score"])
        # the people of a portrait: the main face and the faces about as big (a smaller "face" is a false hit: hand, pattern ...)
        strong = [f for f in faces if f is best or (f["box"][2] >= 0.55 * main and f["score"] >= 0.8)]
        explicit = force
        if mode == "auto":
            # one person -> a centred head-and-shoulders portrait (whatever the framing of the photo: close-up, full body,
            # a small figure in a scene); several people in a scene stay in place (composite) unless they are big
            mode = "portrait" if (rel >= 0.17 or len(strong) == 1) else "composite"
        mask = self.person_mask(img)
        if rel < 0.10 and not explicit:
            # a scene with small people (a meeting, a crowd): nothing to draw as a head-and-shoulders avatar. A figure
            # that stands out (one big blob of person pixels) is a person photographed from afar: that one is converted.
            n, _, st, _ = cv2.connectedComponentsWithStats(mask.astype(np.uint8))
            blob = max([st[i, cv2.CC_STAT_AREA] for i in range(1, n)] or [0]) / float(h * w)
            if blob < 0.05:
                self.last_reason = "small figures in a scene"
                return None
        if mode == "composite" and not explicit:
            ys = np.where(mask.any(axis=1))[0]
            if len(ys) and (ys[-1] - ys[0]) > 4.8 * best["box"][3] and (ys[-1] - ys[0]) > 0.6 * h:
                if 2 <= len(strong) <= 3:
                    mode = "portrait"
                else:
                    self.last_reason = "full-body figure"
                    return None
            elif rel < 0.10 and 2 <= len(strong) <= 3:
                mode = "portrait"
        if mode == "portrait":
            faces = strong[:3]
        else:
            faces = [f for f in faces if f is best or f["score"] >= 0.7]
        people = [self.describe(img, mask, f, i, big=rel > 0.38) for i, f in enumerate(sorted(faces, key=lambda f: f["box"][0]))]
        people.sort(key=lambda p: p["face"][2])      # small (far) first, big (near) last
        has_alpha = float((np.array(rgba)[:, :, 3] < 250).mean()) > 0.08
        fade = None
        if mode == "portrait":
            self.centre(people, w, h, has_alpha)
        r = min(1.0, MAX_SIDE / max(h, w))
        tw, th = max(1, round(w * r)), max(1, round(h * r))
        clip, canvas = None, None           # clip: where the avatar may be drawn (None = everywhere)
        if has_alpha:
            canvas = Image.new("RGBA", (tw, th), (0, 0, 0, 0))
            a = (np.array(rgba.resize((tw, th), Image.BILINEAR))[:, :, 3] > 16).astype(np.uint8)
            rows = np.where(a.any(axis=1))[0]
            if len(rows) and rows[-1] < 0.97 * th:          # a cut-out that floats: its bust fades out at the bottom
                fade = (int(rows[0]), int(rows[-1]))
        elif mode == "composite":
            region = self.person_region(mask, faces, h, w)
            canvas = Image.fromarray(self.erase(img, region)).resize((tw, th), Image.LANCZOS).convert("RGBA")
            k = max(3, int(0.012 * max(h, w))) | 1
            clip = cv2.resize(cv2.dilate(region.astype(np.uint8), cv2.getStructuringElement(cv2.MORPH_ELLIPSE, (k, k))),
                              (tw, th), interpolation=cv2.INTER_NEAREST) > 0
        else:
            canvas = Image.fromarray(self.background(img, mask, tw, th)).convert("RGBA")
        svg = '<svg xmlns="http://www.w3.org/2000/svg" width="%d" height="%d" viewBox="0 0 %d %d">%s</svg>' % (
            tw, th, w, h, "".join(avatar_svg(p) for p in people))
        import resvg_py
        overlay = Image.open(io.BytesIO(bytes(resvg_py.svg_to_bytes(svg_string=svg, width=tw, height=th)))).convert("RGBA")
        if clip is not None:
            for p in people:                      # heads and hair are never clipped, only the bodies
                fx, fy, fw, fh = p["face"]
                clip[max(0, int((fy - 0.8 * fh) * r)):int((fy + 0.95 * fh) * r) + 1,
                     max(0, int((fx - 0.7 * fw) * r)):int((fx + 1.7 * fw) * r) + 1] = True
            ov = np.array(overlay)
            ov[:, :, 3] = np.where(clip, ov[:, :, 3], 0)
            overlay = Image.fromarray(ov)
        if fade is not None:                      # soft lower edge instead of a hard cut
            top, bottom = fade
            start = bottom - 0.22 * (bottom - top)
            ramp = np.clip((bottom - np.arange(th)) / max(1.0, bottom - start), 0.0, 1.0)[:, None]
            ov = np.array(overlay).astype(np.float32)
            ov[:, :, 3] *= ramp
            overlay = Image.fromarray(ov.astype(np.uint8))
        canvas.alpha_composite(overlay)
        return canvas, {"mode": mode, "faces": len(people), "rel": round(rel, 3)}

    @staticmethod
    def centre(people, w, h, has_alpha):
        """A standard head-and-shoulders layout: the people side by side in the middle of the picture, whatever the
        framing of the photo was (a close-up whose face sat in a corner, a full-body shot ...)."""
        by_x = sorted(people, key=lambda p: p["face"][0])
        n = len(by_x)
        slot = w / n
        s = min(0.42 * w / 82.0, 0.34 * h / 82.0, 0.9 * slot / 164.0)
        for k, p in enumerate(by_x):
            bx = s * 1.05
            cx = slot * (k + 0.5)
            # a tall picture is often shown cut to its middle (16:9 cards, circles): the head sits lower in it
            cy = (0.37 + 0.10 * min(1.0, max(0.0, (1.0 - w / float(h)) / 0.3))) * h
            if has_alpha and n == 1:        # a cut-out keeps its place in the card, only the framing is made regular
                cx = min(max(p["eye"][0], 82 * bx), w - 82 * bx) if w > 164 * bx else w / 2
                cy = min(max(p["eye"][1], 0.30 * h), 0.42 * h)
            p["scale"], p["body_scale"] = s, bx
            p["eye"] = (cx, cy)
            p["angle"] = p["angle"] * 0.5

    def background(self, img, mask, tw, th):
        """Smooth background from the colours of the photo's four corners (person pixels left out)."""
        h, w = img.shape[:2]
        pw, ph = max(2, int(w * 0.14)), max(2, int(h * 0.14))
        outside = img[~mask] if (~mask).any() else img.reshape(-1, 3)
        fallback = np.median(outside, axis=0) if len(outside) else np.array([200, 200, 210.0])
        corners = []
        for x0, y0 in ((0, 0), (w - pw, 0), (0, h - ph), (w - pw, h - ph)):
            px = img[y0:y0 + ph, x0:x0 + pw].reshape(-1, 3)[(~mask[y0:y0 + ph, x0:x0 + pw]).reshape(-1)]
            corners.append(np.median(px, axis=0) if len(px) > 0.15 * pw * ph else None)
        known = [c for c in corners if c is not None]
        avg = np.mean(known, axis=0) if known else fallback
        tl, tr, bl, br = [c if c is not None else avg for c in corners]
        u = np.linspace(0, 1, tw)[None, :, None]
        v = np.linspace(0, 1, th)[:, None, None]
        out = (tl * (1 - u) * (1 - v) + tr * u * (1 - v) + bl * (1 - u) * v + br * u * v)
        return np.clip(out, 0, 255).astype(np.uint8)

    def person_region(self, mask, faces, h, w):
        """The pixels of the people that have a face: their segmentation blobs (or a box round the face)."""
        n, labels = cv2.connectedComponents(mask.astype(np.uint8))
        keep = np.zeros((h, w), bool)
        for f in faces:
            fx, fy, fw, fh = f["box"]
            cx, cy = int(min(w - 1, max(0, fx + fw / 2))), int(min(h - 1, max(0, fy + fh / 2)))
            lab = labels[cy, cx]
            if lab:
                keep |= labels == lab
            else:                                           # the segmentation missed the face: take what is near
                keep[max(0, int(fy - fh * 0.3)):int(fy + fh * 1.6), max(0, int(fx - fw * 0.5)):int(fx + fw * 1.5)] = True
        return keep

    def erase(self, img, region):
        """The photo without its people: their pixels are inpainted from the surroundings (low resolution)."""
        h, w = img.shape[:2]
        grow = max(5, int(0.035 * max(h, w))) | 1
        keep = cv2.dilate(region.astype(np.uint8), cv2.getStructuringElement(cv2.MORPH_ELLIPSE, (grow, grow)))
        f = max(1, int(round(max(h, w) / 160)))
        small = cv2.resize(img, (max(2, w // f), max(2, h // f)), interpolation=cv2.INTER_AREA)
        ms = cv2.resize(keep, (small.shape[1], small.shape[0]), interpolation=cv2.INTER_NEAREST)
        filled = cv2.inpaint(small, ms * 255, 4, cv2.INPAINT_TELEA)
        filled = cv2.GaussianBlur(cv2.resize(filled, (w, h), interpolation=cv2.INTER_CUBIC), (0, 0), 3)
        alpha = cv2.GaussianBlur(keep.astype(np.float32), (0, 0), 2.0)[:, :, None]
        return np.clip(img * (1 - alpha) + filled * alpha, 0, 255).astype(np.uint8)


def iou(a, b):
    ax, ay, aw, ah = a
    bx, by, bw, bh = b
    ix = max(0, min(ax + aw, bx + bw) - max(ax, bx))
    iy = max(0, min(ay + ah, by + bh) - max(ay, by))
    inter = ix * iy
    return inter / (aw * ah + bw * bh - inter + 1e-9)


if __name__ == "__main__":
    import sys
    src, dst = sys.argv[1], sys.argv[2]
    res = Avatarizer().convert(Image.open(src).convert("RGBA"), mode=sys.argv[3] if len(sys.argv) > 3 else "auto")
    if res is None:
        print("no avatar (no face / full body)")
    else:
        res[0].save(dst)
        print(res[1])
