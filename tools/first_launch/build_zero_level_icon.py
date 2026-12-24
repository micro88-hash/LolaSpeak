"""
Builds app/src/main/res/drawable/zero.webp, the gauge icon of the "Starting from Zero" English level
(FirstLaunchActivity, first page), in the style of beginner / intermediate / advanced.webp:
  - the grey track is the unfilled right half of intermediate.webp, mirrored to the left,
  - a short blue -> cyan arc at the start of the track (about 9 degrees),
  - the needle of beginner.webp, turned to point straight left.
Needs opencv-python (pip install opencv-python-headless).

usage:  python tools/first_launch/build_zero_level_icon.py
"""
import os
import cv2
import numpy as np

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
RES = os.path.join(ROOT, "app", "src", "main", "res", "drawable")
PIVOT = (78.0, 108.5)       # centre of the gauge (needle base), pixels of the 156 x 156 icons
R_OUT, R_IN = 66.0, 42.0    # outer / inner radius of the track
ARC_DEGREES = 9.0
NEEDLE_TURN = 43.0          # beginner.webp's needle points up-left (137 deg); zero points left (180 deg)


def load(name):
    return cv2.imread(os.path.join(RES, name + ".webp"), cv2.IMREAD_UNCHANGED).astype(np.float32)


def over(base, top):
    """Alpha-composites two float32 BGRA images."""
    ta = top[:, :, 3:4] / 255.0
    ba = base[:, :, 3:4] / 255.0
    out_a = ta + ba * (1 - ta)
    rgb = (top[:, :, :3] * ta + base[:, :, :3] * ba * (1 - ta)) / np.maximum(out_a, 1e-6)
    return np.concatenate([rgb, out_a * 255.0], axis=2)


def main():
    intermediate, beginner = load("intermediate"), load("beginner")
    h, w = intermediate.shape[:2]
    yy, xx = np.mgrid[0:h, 0:w].astype(np.float32)
    dist = np.hypot(xx - PIVOT[0], yy - PIVOT[1])

    # 1. track: right half of intermediate (needle removed), mirrored to the left half
    track = intermediate.copy()
    track[dist < 36] = 0                      # the needle (about 27 px long); the track starts at radius 42
    half = int(PIVOT[0])
    track[:, half:half + 3] = track[:, half + 3:half + 4]    # the cut where intermediate's colour stops
    track[:, :half] = track[:, half:2 * half][:, ::-1]
    track[:, 2 * half:] = 0

    # 2. short blue -> cyan arc, 8x supersampled for smooth edges
    s = 8
    big_y, big_x = np.mgrid[0:h * s, 0:w * s].astype(np.float32)
    bx, by = (big_x + 0.5) / s, (big_y + 0.5) / s
    d = np.hypot(bx - PIVOT[0], by - PIVOT[1])
    ang = np.degrees(np.arctan2(PIVOT[1] - by, bx - PIVOT[0]))      # 180 = straight left
    mask = ((d >= R_IN) & (d <= R_OUT) & (ang >= 180.0 - ARC_DEGREES) & (ang <= 180.0)).astype(np.float32)
    mask = cv2.resize(mask, (w, h), interpolation=cv2.INTER_AREA)
    t = np.clip((d - R_IN) / (R_OUT - R_IN), 0, 1)                  # 0 inner .. 1 outer
    t = cv2.resize(t, (w, h), interpolation=cv2.INTER_AREA)
    inner_bgr, outer_bgr = np.array([255, 200, 59]), np.array([255, 108, 122])   # cyan -> blue/violet
    color = inner_bgr[None, None, :] * (1 - t[:, :, None]) + outer_bgr[None, None, :] * t[:, :, None]
    arc = np.concatenate([color, mask[:, :, None] * 255.0], axis=2).astype(np.float32)

    # 3. needle of beginner.webp, turned to point left
    needle = np.zeros_like(beginner)
    white = (beginner[:, :, :3].min(axis=2) > 200) & (dist < 40) & (beginner[:, :, 3] > 0)
    needle[white] = beginner[white]
    rot = cv2.getRotationMatrix2D(PIVOT, NEEDLE_TURN, 1.0)
    needle = cv2.warpAffine(needle, rot, (w, h), flags=cv2.INTER_CUBIC, borderMode=cv2.BORDER_CONSTANT, borderValue=0)

    icon = over(over(track, arc), needle)
    out = os.path.join(RES, "zero.webp")
    cv2.imwrite(out, np.clip(icon, 0, 255).astype(np.uint8), [cv2.IMWRITE_WEBP_QUALITY, 101])
    print("wrote", out, os.path.getsize(out), "bytes")


if __name__ == "__main__":
    main()
