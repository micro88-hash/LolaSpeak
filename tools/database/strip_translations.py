"""
Removes the non-English (Hangul) text from the app content.

    python tools/database/strip_translations.py [source_name] [target_name]
        defaults: backend_2026_12_28  backend_no_tran      (db/<name>.db -> db/<target>.db and obb/content/database/)

Every text value that contains Hangul becomes an empty string:
  * plain text columns (translations, subtitles, chat lines, descriptions ...): the whole value becomes ''
  * JSON values (asset_json.data): only the string values that contain Hangul become '' (the JSON stays valid)
  * HTML pages (grammar_theory.data, the grammar lessons; dataEn is empty for every lesson): text that contains
    Hangul is removed, the English examples, tables and markup stay; elements that end up empty are dropped
Afterwards the script scans the whole DB again and fails if any Hangul is left.

Run it after tools/database/build_backend_db.py, then point BackendDatabase.ASSET_DATABASE to
"database/<target_name>.db".

The same helpers clean the source data of the published package (tools/export_en_final.py):
strip_db_file(path), strip_sql_file(path), strip_json_file(path).
(This file spells the Hangul ranges with code points on purpose, so the file itself holds no Hangul.)
"""
import json
import os
import re
import shutil
import sqlite3
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))

_RANGES = [(0x1100, 0x11FF), (0x3130, 0x318F), (0xA960, 0xA97F), (0xAC00, 0xD7AF), (0xD7B0, 0xD7FF)]
_CLASS = "".join("%s-%s" % (chr(a), chr(b)) for a, b in _RANGES)
HANGUL = re.compile("[" + _CLASS + "]")
LATIN = re.compile("[A-Za-z0-9]")
_OPEN_Q, _CLOSE_Q, _ELLIPSIS = chr(0x201C), chr(0x201D), chr(0x2026)


def strip_json(value):
    if isinstance(value, str):
        return "" if HANGUL.search(value) else value
    if isinstance(value, list):
        return [strip_json(v) for v in value]
    if isinstance(value, dict):
        return {k: strip_json(v) for k, v in value.items()}
    return value


# an English example in quotes inside a Korean sentence: "..." ending a sentence, or a quote still open at the end of
# the text node (the example goes on in the next tag:  <Korean words> "I am <span>not</span> late!")
QUOTED = re.compile("[\"" + _OPEN_Q + "]([^\"" + _CLOSE_Q + _CLASS + "]*?)([\"" + _CLOSE_Q + "]|$)")


def _clean_text(text):
    """A text node with Korean in it is a Korean explanation: it goes, except the English examples quoted in it
    (other English words in it are only fragments of the explanation)."""
    if not HANGUL.search(text):
        return text
    keep = []
    for m in QUOTED.finditer(text):
        inner, close = m.group(1), m.group(2)
        if not LATIN.search(inner):
            continue
        if close == "":                                  # open quote: the example continues after this node
            keep.append(m.group(0))
        elif inner.rstrip()[-1:] in (".", "!", "?", _ELLIPSIS):         # a whole example sentence
            keep.append(m.group(0))
    return " ".join(keep)


EMPTY = re.compile(r"<(h[1-6]|p|li|th|td|tr|thead|tbody|table|ul|ol|span|div|strong|em|b)\b[^>]*>\s*</\1>", re.I)


def strip_html(html):
    html = re.sub(r'<html lang="ko"', '<html lang="en"', html)
    parts = re.split(r"(<[^>]+>)", html)
    parts = [p if p.startswith("<") else _clean_text(p) for p in parts]
    out = "".join(parts)
    while True:                                  # elements left empty (a Korean heading, a translation span ...)
        new = EMPTY.sub("", out)
        # a heading whose section lost all its (Korean) text
        new = re.sub(r"<h([2-6])\b[^>]*>[^<]*</h\1>\s*(?=<h[1-6]\b|</body>)", "", new, flags=re.I)
        if new == out:
            break
        out = new
    return re.sub(r"\n\s*\n(\s*\n)+", "\n\n", out)


def strip_value(value):
    s = value.strip()
    if s[:1] in "[{":
        try:
            return json.dumps(strip_json(json.loads(s)), ensure_ascii=False, indent=2)
        except ValueError:
            pass
    if "<html" in s[:200].lower() or "<body" in s.lower():
        return strip_html(value)
    return ""


def strip_db_file(path, quiet=False):
    """Empties every text value with Hangul in the SQLite file (in place). Returns the number of values changed."""
    db = sqlite3.connect(path)
    total = 0
    tables = [r[0] for r in db.execute("SELECT name FROM sqlite_master WHERE type='table'")]
    for t in tables:
        cols = [r[1] for r in db.execute('PRAGMA table_info("%s")' % t)]
        for col in cols:
            rows = db.execute('SELECT rowid, "%s" FROM "%s" WHERE typeof("%s") = \'text\'' % (col, t, col)).fetchall()
            changes = [(strip_value(v), rid) for rid, v in rows if HANGUL.search(v)]
            if changes:
                db.executemany('UPDATE "%s" SET "%s" = ? WHERE rowid = ?' % (t, col), changes)
                total += len(changes)
                if not quiet:
                    print("%-45s %6d values" % (t + "." + col, len(changes)))
    db.commit()
    left = 0
    for t in tables:
        for col in [r[1] for r in db.execute('PRAGMA table_info("%s")' % t)]:
            for (v,) in db.execute('SELECT "%s" FROM "%s" WHERE typeof("%s") = \'text\'' % (col, t, col)):
                if HANGUL.search(v):
                    left += 1
    if left:
        sys.exit("FAILED: %d values in %s still contain Hangul" % (left, path))
    db.execute("VACUUM")
    db.close()
    return total


SQL_LITERAL = re.compile(r"'(?:[^']|'')*'")


def strip_sql_file(path):
    """SQL script (INSERT statements): a string literal with Hangul becomes ''. Returns the number of literals."""
    text = open(path, encoding="utf-8").read()
    n = [0]

    def repl(m):
        if HANGUL.search(m.group(0)):
            n[0] += 1
            return "''"
        return m.group(0)

    out = SQL_LITERAL.sub(repl, text)
    if HANGUL.search(out):
        sys.exit("FAILED: %s still contains Hangul outside string literals" % path)
    open(path, "w", encoding="utf-8", newline="").write(out)
    return n[0]


def strip_json_file(path):
    """JSON file: every string value with Hangul becomes ''. Returns True when the file changed."""
    raw = open(path, encoding="utf-8").read()
    if not HANGUL.search(raw):
        return False
    data = strip_json(json.loads(raw))
    indent = 2 if "\n" in raw.strip() else None
    out = json.dumps(data, ensure_ascii=False, indent=indent)
    if HANGUL.search(out):
        sys.exit("FAILED: %s still contains Hangul (in a key?)" % path)
    open(path, "w", encoding="utf-8", newline="\n").write(out + "\n")
    return True


def main():
    src_name = sys.argv[1] if len(sys.argv) > 1 else "backend_2026_12_28"
    dst_name = sys.argv[2] if len(sys.argv) > 2 else "backend_no_tran"
    src = os.path.join(ROOT, "db", src_name + ".db")
    dst = os.path.join(ROOT, "db", dst_name + ".db")
    shutil.copyfile(src, dst)
    total = strip_db_file(dst)
    obb = os.path.join(ROOT, "obb", "content", "database", dst_name + ".db")
    shutil.copyfile(dst, obb)
    print("%d values changed, no Hangul left\n-> %s\n-> %s" % (total, dst, obb))


if __name__ == "__main__":
    main()
