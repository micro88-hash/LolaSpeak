"""
Builds obb/content/first_launch/embassy.webp, the icon of the "Embassy" topic (72 x 72, like the other topic icons):
a classical government building, no flag (the old icon was the Statue of Liberty).
Needs Pillow (pip install pillow).

usage:  python tools/first_launch/build_embassy_icon.py
"""
import os

from PIL import Image, ImageChops, ImageDraw

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
OUT = os.path.join(ROOT, "obb", "content", "first_launch", "embassy.webp")
SIZE = 72
SCALE = 8  # drawn 8 times larger, then scaled down (smooth edges)


def main():
    s = SIZE * SCALE
    u = s / 72.0
    img = Image.new("RGBA", (s, s), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)

    def rect(x0, y0, x1, y1, fill, radius=0.0):
        box = (x0 * u, y0 * u, x1 * u, y1 * u)
        if radius:
            d.rounded_rectangle(box, radius=radius * u, fill=fill)
        else:
            d.rectangle(box, fill=fill)

    stone, stone_dark, shade = (236, 230, 218, 255), (200, 192, 176, 255), (170, 162, 148, 255)

    # pediment (triangle roof) with a round window
    d.polygon([(6 * u, 29 * u), (36 * u, 17 * u), (66 * u, 29 * u)], fill=stone_dark)
    d.polygon([(11 * u, 28 * u), (36 * u, 19.5 * u), (61 * u, 28 * u)], fill=stone)
    d.ellipse((32 * u, 22 * u, 40 * u, 28.5 * u), fill=(120, 150, 190, 255))
    rect(5, 28.5, 67, 32.5, stone, 1)
    rect(5, 31, 67, 33, shade, 0.5)

    # columns
    for cx in (11, 22.5, 34, 45.5, 57):
        rect(cx, 33, cx + 5, 53, stone, 1.2)
        rect(cx + 3.2, 33, cx + 5, 53, stone_dark, 1)
        rect(cx - 1, 33, cx + 6, 35, stone_dark, 0.8)
        rect(cx - 1, 51, cx + 6, 53, stone_dark, 0.8)

    # steps
    rect(5, 53, 67, 57, stone, 1)
    rect(3, 57, 69, 61, stone_dark, 1)
    rect(1, 61, 71, 66, shade, 1.2)

    img = ImageChops.offset(img, 0, int(-3 * u))  # centre the building vertically (the top is empty)
    img = img.resize((SIZE, SIZE), Image.LANCZOS)
    img.save(OUT, "WEBP", quality=95, method=6)
    print("->", OUT)


if __name__ == "__main__":
    main()
