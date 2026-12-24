"""
Builds app/src/main/assets/database/asset_json_v14.sql from tools/json_assets/*.json.

The app's JSON files (Lottie animations, onboarding course data) are not shipped as asset files any more:
they live in the DB table asset_json (name, data), filled by migration 13 -> 14 from this SQL file and
already present in the bundled DB. The app reads them through JsonAssets (setDbAnimation for Lottie).
Edit the files in tools/json_assets, then run:  python tools/build_asset_json_sql.py
"""
import json
import os

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))
SRC = os.path.join(ROOT, "tools", "json_assets")
OUT = os.path.join(ROOT, "app", "src", "main", "assets", "database", "asset_json_v14.sql")


def sql_str(t):
    """Exact text as a hex literal: no escaping, no expression depth limit for long multi-line documents."""
    return "CAST(X'%s' AS TEXT)" % t.encode("utf-8").hex().upper()


def main():
    lines = ["DELETE FROM `asset_json`"]
    total = 0
    for name in sorted(os.listdir(SRC)):
        if not name.endswith(".json"):
            continue
        raw = open(os.path.join(SRC, name), encoding="utf-8-sig").read()
        json.loads(raw)  # must be valid JSON
        lines.append("INSERT INTO `asset_json` (`name`, `data`) VALUES ('%s', %s)" % (name.replace("'", "''"), sql_str(raw)))
        total += 1
    with open(OUT, "w", encoding="utf-8", newline="\n") as fh:
        for line in lines:
            assert "\n" not in line
            fh.write(line + "\n")
    print("files:", total, "->", OUT, os.path.getsize(OUT), "bytes")


if __name__ == "__main__":
    main()
