"""
Builds app/src/main/res/drawable-nodpi/level_check_avatar.webp, the round Lola avatar of the "Welcome! Let's
confirm your level" screen (LevelCheckActivity).

The source is a screen recording of the current LolaSpeak app (this project's own copy of the avatar is the older
blue-haired one): the first frame of the level-check welcome screen. The circle is cut out with a transparent
corner, so the screen's own background shows around it.
Needs opencv-python (pip install opencv-python-headless).

usage:  python tools/first_launch/build_level_check_avatar.py <recording.mp4> [seconds=0.5]
"""
import os
import sys
import cv2
import numpy as np

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
OUT = os.path.join(ROOT, "app", "src", "main", "res", "drawable-nodpi", "level_check_avatar.webp")
# the circle in the 1080 x 2400 recording
CENTER, RADIUS = (540, 1196), 444
SIZE = 512


def main():
    video = cv2.VideoCapture(sys.argv[1])
    video.set(cv2.CAP_PROP_POS_MSEC, float(sys.argv[2] if len(sys.argv) > 2 else 0.5) * 1000)
    ok, frame = video.read()
    if not ok or frame.shape[:2] != (2400, 1080):
        raise SystemExit("expected a 1080 x 2400 recording")
    x, y = CENTER
    square = frame[y - RADIUS - 4:y + RADIUS + 4, x - RADIUS - 4:x + RADIUS + 4]
    big = 8
    side = square.shape[0]
    mask = np.zeros((side * big, side * big), np.uint8)
    cv2.circle(mask, (side * big // 2, side * big // 2), (RADIUS + 2) * big, 255, -1, cv2.LINE_AA)
    mask = cv2.resize(mask, (side, side), interpolation=cv2.INTER_AREA)
    icon = cv2.cvtColor(square, cv2.COLOR_BGR2BGRA)
    icon[:, :, 3] = mask
    icon = cv2.resize(icon, (SIZE, SIZE), interpolation=cv2.INTER_AREA)
    os.makedirs(os.path.dirname(OUT), exist_ok=True)
    cv2.imwrite(OUT, icon, [cv2.IMWRITE_WEBP_QUALITY, 92])
    print("wrote", OUT, os.path.getsize(OUT), "bytes")


if __name__ == "__main__":
    main()
