"""Builds the default launcher icon (adaptive icon layers) from a logo PNG.

    python tools/assets/build_launcher_icon.py "C:/path/logo19.png"

Writes app/src/main/res/mipmap-<dpi>/ic_launcher_default_foreground.webp (the logo, centered in the 66 % safe
zone of the 108 dp adaptive icon) and ic_launcher_default_background.webp (solid white, the logo's own background).
"""
import sys
from pathlib import Path
from PIL import Image

ROOT = Path(__file__).resolve().parents[2]
RES = ROOT / "app" / "src" / "main" / "res"
SIZES = {"mdpi": 108, "hdpi": 162, "xhdpi": 216, "xxhdpi": 324, "xxxhdpi": 432}
FILL = 0.62   # logo width as a share of the 108 dp layer; the safe zone (never cropped by a mask) is 66 %

logo = Image.open(sys.argv[1]).convert("RGBA")
for dpi, px in SIZES.items():
    scale = px * FILL / max(logo.size)
    w, h = round(logo.width * scale), round(logo.height * scale)
    fg = Image.new("RGBA", (px, px), (0, 0, 0, 0))
    fg.paste(logo.resize((w, h), Image.LANCZOS), ((px - w) // 2, (px - h) // 2))
    out = RES / f"mipmap-{dpi}"
    fg.save(out / "ic_launcher_default_foreground.webp", "WEBP", lossless=True, method=6)
    Image.new("RGBA", (px, px), (255, 255, 255, 255)).save(out / "ic_launcher_default_background.webp", "WEBP", lossless=True)
    print(dpi, px, "logo", (w, h))
