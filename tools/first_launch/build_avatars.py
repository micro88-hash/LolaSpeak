"""
Builds the simple flat avatars of the first launch screens as vector drawables (app/src/main/res/drawable):

    estimated_results_week_1.xml    "What you can expect", week 1   (woman)
    estimated_results_week_4.xml    week 4                          (man)
    estimated_results_week_12.xml   week 12                         (woman)
    estimated_results_month_12.xml  month 12                        (group of five: man, woman, man, woman, man)
    level_check_avatar.xml          "Welcome! Let's confirm your level" (woman)

usage:  python tools/first_launch/build_avatars.py
"""
import os

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
RES = os.path.join(ROOT, "app", "src", "main", "res", "drawable")

SKIN_LIGHT, SKIN_MID, SKIN_DARK = "#F6C9A5", "#E2A678", "#8D5A3B"
NECK_SHADE = {"#F6C9A5": "#E7B18A", "#E2A678": "#CD9062", "#8D5A3B": "#7A4B2F"}
DARK = "#2B2B33"


def path(data, fill=None, stroke=None, width=0, cap="round"):
    attrs = 'android:pathData="%s"' % data
    if fill:
        attrs += ' android:fillColor="%s"' % fill
    if stroke:
        attrs += ' android:strokeColor="%s" android:strokeWidth="%s" android:strokeLineCap="%s"' % (stroke, width, cap)
    return "<path %s />" % attrs


def circle(cx, cy, r, fill):
    return path("M%s,%s m-%s,0 a%s,%s 0 1,0 %s,0 a%s,%s 0 1,0 -%s,0" % (cx, cy, r, r, r, 2 * r, r, r, 2 * r), fill)


def person(skin, hair, shirt, hair_style, glasses=False, beard=None, hat=None, extra_front="", extra_back="", mustache=None):
    """One person, head and shoulders, drawn in a 200 x 200 box (feet / chest cut at the bottom edge)."""
    parts = []
    # back hair
    if hair_style == "long":
        parts.append(path("M52,92 C44,40 76,32 100,32 C124,32 156,40 148,92 L154,150 C140,160 60,160 46,150 Z", hair))
    elif hair_style == "wavy":
        parts.append(path("M50,92 C40,38 76,30 100,30 C124,30 160,38 150,92 C160,110 150,124 156,146 "
                          "C146,158 134,148 130,140 L70,140 C66,148 54,158 44,146 C50,124 40,110 50,92 Z", hair))
    elif hair_style == "bob":
        parts.append(path("M52,95 C46,42 78,34 100,34 C122,34 154,42 148,95 L148,118 C140,126 60,126 52,118 Z", hair))
    parts.append(extra_back)
    # body
    parts.append(path("M22,200 C22,152 56,138 100,138 C144,138 178,152 178,200 Z", shirt))
    # neck
    parts.append(path("M86,112 L114,112 L114,140 C108,148 92,148 86,140 Z", NECK_SHADE[skin]))
    # ears and head
    parts.append(circle(60, 90, 7, skin))
    parts.append(circle(140, 90, 7, skin))
    parts.append(circle(100, 86, 41, skin))
    # beard
    if beard:
        parts.append(path("M60,92 C60,132 78,144 100,144 C122,144 140,132 140,92 C136,112 126,118 100,118 C74,118 64,112 60,92 Z", beard))
    # front hair
    if hair_style == "long":
        parts.append(path("M58,86 C58,50 78,44 100,44 C124,44 142,50 142,86 C128,70 112,62 98,58 C84,66 68,76 58,86 Z", hair))
    elif hair_style == "wavy":
        parts.append(path("M58,84 C56,50 80,42 100,42 C122,42 144,50 142,84 C130,72 118,60 104,56 C92,66 74,76 58,84 Z", hair))
    elif hair_style == "bob":
        parts.append(path("M56,88 C54,48 78,42 100,42 C122,42 146,48 144,88 C128,76 118,64 100,60 C84,66 72,78 56,88 Z", hair))
    elif hair_style == "short":
        parts.append(path("M59,82 C56,48 80,40 100,40 C120,40 144,48 141,82 C132,66 118,62 100,62 C82,62 68,66 59,82 Z", hair))
    elif hair_style == "curly":
        for cx, cy, r in ((66, 62, 16), (84, 50, 17), (104, 46, 18), (124, 50, 17), (140, 64, 16), (62, 80, 11), (142, 80, 11)):
            parts.append(circle(cx, cy, r, hair))
    elif hair_style == "bald":
        parts.append(path("M58,74 C60,60 70,56 76,60 C68,66 62,70 58,74 Z", hair))
        parts.append(path("M142,74 C140,60 130,56 124,60 C132,66 138,70 142,74 Z", hair))
    # hat
    if hat == "chef":
        parts.append(path("M64,58 L136,58 L132,40 L68,40 Z", "#FFFFFF"))
        for cx, cy, r in ((72, 32, 16), (100, 24, 19), (128, 32, 16)):
            parts.append(circle(cx, cy, r, "#FFFFFF"))
        parts.append(path("M64,58 L136,58", stroke="#D8D8DE", width=3, cap="butt"))
    elif hat == "cap":
        parts.append(path("M58,70 C56,38 78,32 100,32 C122,32 144,38 142,70 Z", "#33404F"))
        parts.append(path("M56,72 L122,72 C132,72 144,76 150,82 L56,82 Z", "#26303C"))
        parts.append(circle(100, 52, 6, "#F2B632"))
    elif hat == "nurse":
        parts.append(path("M66,56 L134,56 L128,34 L72,34 Z", "#FFFFFF"))
        parts.append(path("M100,38 L100,52 M93,45 L107,45", stroke="#E04B5A", width=4, cap="butt"))
    elif hat == "headband":
        parts.append(path("M57,66 C70,50 130,50 143,66 L141,78 C128,62 72,62 59,78 Z", "#F6C731"))
    # face
    parts.append(circle(86, 88, 4, DARK))
    parts.append(circle(114, 88, 4, DARK))
    parts.append(circle(77, 99, 6, "#F08C7C" if skin != SKIN_DARK else "#A8634A").replace("/>", 'android:fillAlpha="0.45" />'))
    parts.append(circle(123, 99, 6, "#F08C7C" if skin != SKIN_DARK else "#A8634A").replace("/>", 'android:fillAlpha="0.45" />'))
    parts.append(path("M88,104 Q100,116 112,104", stroke="#F6E3D2" if beard else DARK, width=3))
    if mustache:
        parts.append(path("M82,100 Q100,92 118,100 Q108,106 100,102 Q92,106 82,100 Z", mustache))
    if glasses:
        # lenses centered on the eyes (x 86 / 114), narrow bridge
        parts.append(path("M86,88 m-9,0 a9,9 0 1,0 18,0 a9,9 0 1,0 -18,0", stroke=DARK, width=2.5))
        parts.append(path("M114,88 m-9,0 a9,9 0 1,0 18,0 a9,9 0 1,0 -18,0", stroke=DARK, width=2.5))
        parts.append(path("M95,88 L105,88", stroke=DARK, width=2.5))
    parts.append(extra_front)
    return "\n".join(p for p in parts if p)


def wrap(body, size=200, aapt=False):
    head = ('<?xml version="1.0" encoding="utf-8"?>\n'
            '<!-- generated by tools/first_launch/build_avatars.py -->\n'
            '<vector xmlns:android="http://schemas.android.com/apk/res/android"%s\n'
            '    android:width="%ddp"\n    android:height="%ddp"\n'
            '    android:viewportWidth="%d"\n    android:viewportHeight="%d">\n') % (
                '\n    xmlns:aapt="http://schemas.android.com/aapt"' if aapt else "", size, size, size, size)
    return head + body + "\n</vector>\n"


def at(inner, x, y, scale):
    return '<group android:translateX="%s" android:translateY="%s" android:scaleX="%s" android:scaleY="%s">\n%s\n</group>' % (
        x, y, scale, scale, inner)


def write(name, xml):
    with open(os.path.join(RES, name + ".xml"), "w", encoding="utf-8", newline="\n") as fh:
        fh.write(xml)
    print("->", name + ".xml")


def main():
    # week 1: woman, long wavy blonde hair, light green sweater and a scarf
    scarf = path("M62,134 C80,152 120,152 138,134 L142,150 C120,166 80,166 58,150 Z", "#9AA0A6")
    write("estimated_results_week_1", wrap(
        person(SKIN_LIGHT, "#E8B866", "#B8D8A0", "wavy", extra_front=scarf)))

    # week 4: man, curly brown hair, short beard, dark apron
    apron = path("M64,200 L70,150 C82,146 118,146 130,150 L136,200 Z", "#2E3138") + path(
        "M70,150 L88,200 M130,150 L112,200", stroke="#2E3138", width=5, cap="butt")
    write("estimated_results_week_4", wrap(
        person(SKIN_MID, "#6B4426", "#F0EEE8", "curly", beard="#6B4426", extra_front=apron)))

    # week 12: woman, long dark brown hair, round glasses, backpack straps
    straps = path("M52,150 L58,200 M148,150 L142,200", stroke="#C9742E", width=8, cap="butt")
    write("estimated_results_week_12", wrap(
        person(SKIN_LIGHT, "#5A3A28", "#D8CFC0", "long", glasses=True, extra_front=straps)))

    # month 12: chef (man), woman with headband, man with glasses (middle), nurse (woman), man with a cap
    chef = person(SKIN_LIGHT, "#BDBDC4", "#F4F4F6", "bald", hat="chef", mustache="#BDBDC4")
    athlete = person(SKIN_DARK, "#1F1A17", "#2F6F9F", "bob", hat="headband")
    suit = person(SKIN_MID, "#3A2C25", "#2B3A55", "short", glasses=True, beard="#3A2C25")
    nurse = person(SKIN_LIGHT, "#4B2E22", "#EAF4F6", "bob", hat="nurse")
    worker = person(SKIN_LIGHT, "#8A6A3E", "#8C6A45", "short", hat="cap", mustache="#8A6A3E")
    group = (at(chef, -15, 90, 0.55) + "\n" + at(worker, 105, 90, 0.55) + "\n" +
             at(athlete, 8, 76, 0.62) + "\n" + at(nurse, 68, 76, 0.62) + "\n" + at(suit, 30, 60, 0.7))
    write("estimated_results_month_12", wrap(group))

    # level check: woman with short wavy blonde hair and a blue top, on a round green background
    background = ('<path android:pathData="M100,100 m-100,0 a100,100 0 1,0 200,0 a100,100 0 1,0 -200,0">\n'
                  '    <aapt:attr name="android:fillColor">\n'
                  '        <gradient android:type="linear" android:startX="30" android:startY="20" '
                  'android:endX="170" android:endY="190">\n'
                  '            <item android:offset="0" android:color="#5FBF8F" />\n'
                  '            <item android:offset="1" android:color="#0E2A2E" />\n'
                  '        </gradient>\n    </aapt:attr>\n</path>')
    face = at(person(SKIN_LIGHT, "#E9C98A", "#4C97DB", "wavy"), 0, 22, 1.0)
    clip = '<clip-path android:pathData="M100,100 m-100,0 a100,100 0 1,0 200,0 a100,100 0 1,0 -200,0" />'
    write("level_check_avatar", wrap(background + "\n<group>\n" + clip + "\n" + face + "\n</group>", aapt=True))


if __name__ == "__main__":
    main()
