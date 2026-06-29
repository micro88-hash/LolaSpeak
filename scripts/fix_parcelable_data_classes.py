#!/usr/bin/env python3
"""Restore @Parcelize on data classes that originally implemented Parcelable."""

from __future__ import annotations

import argparse
import re
import subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "app" / "src" / "main" / "java" / "com" / "lolaspeak" / "lolaspeak"

DATA_CLASS_START = re.compile(r"^(\s*)data class (\w+)\(")

STALE_IMPORTS = {
    "import android.os.Parcel",
    "import com.facebook.appevents.iap.InAppPurchaseConstants",
    "import com.google.firebase.remoteconfig.RemoteConfigConstants",
    "import com.mixpanel.android.util.MPConstants",
    "import java.util.List",
    "import kotlin.collections.CollectionsKt",
}


def split_lines(text: str) -> list[str]:
    return text.replace("\r\n", "\n").replace("\r", "\n").split("\n")


def git_parcelable_paths(rev: str = "05f3837") -> list[Path]:
    result = subprocess.run(
        ["git", "grep", "-l", "implements Parcelable", rev, "--", "app/src/main/java/com/lolaspeak/**/*.kt"],
        cwd=ROOT,
        capture_output=True,
        text=True,
        encoding="utf-8",
        errors="replace",
    )
    paths: list[Path] = []
    for line in result.stdout.splitlines():
        if ":" not in line:
            continue
        _, rel = line.split(":", 1)
        paths.append(ROOT / rel.strip())
    return paths


def scan_missing_parcelize() -> list[Path]:
    paths: list[Path] = []
    for path in JAVA_ROOT.rglob("*.kt"):
        text = path.read_text(encoding="utf-8", errors="replace")
        if "import android.os.Parcelable" not in text:
            continue
        if "@Parcelize" in text:
            continue
        if "data class " not in text:
            continue
        paths.append(path)
    return sorted(paths)


def scan_parens(
    lines: list[str], start_line: int, open_col: int, depth_before: int
) -> tuple[int, int] | None:
    """Return (close_line, close_col) for the `(` at open_col."""
    depth = depth_before
    in_string = False
    escape = False
    for line_idx in range(start_line, len(lines)):
        line = lines[line_idx]
        col_start = open_col if line_idx == start_line else 0
        for col in range(col_start, len(line)):
            ch = line[col]
            if in_string:
                if escape:
                    escape = False
                elif ch == "\\":
                    escape = True
                elif ch == '"':
                    in_string = False
                continue
            if ch == '"':
                in_string = True
                continue
            if ch == "(":
                depth += 1
            elif ch == ")":
                depth -= 1
                if depth == depth_before:
                    return line_idx, col + 1
    return None


def find_data_class(lines: list[str]) -> tuple[int, int, int, str] | None:
    """Return (start_line, close_line, close_col, name) or None."""
    for i, line in enumerate(lines):
        m = DATA_CLASS_START.match(line)
        if not m:
            continue
        name = m.group(2)
        open_col = line.index("(", m.start())
        depth_before = line[:open_col].count("(") - line[:open_col].count(")")
        result = scan_parens(lines, i, open_col, depth_before)
        if result is None:
            return None
        close_line, close_col = result
        return i, close_line, close_col, name
    return None


def already_parcelable(lines: list[str], start: int, close_line: int, close_col: int) -> bool:
    for k in range(max(0, start - 3), start):
        if "@Parcelize" in lines[k]:
            return True
    tail = lines[close_line][close_col:].strip()
    if tail.startswith(": Parcelable") or tail == ": Parcelable":
        return True
    for k in range(close_line + 1, min(close_line + 3, len(lines))):
        if lines[k].strip().startswith(": Parcelable"):
            return True
    return False


def apply_parcelize(lines: list[str], start: int, close_line: int, close_col: int) -> list[str]:
    out = lines[:]
    indent = re.match(r"^(\s*)", out[start]).group(1)
    out.insert(start, f"{indent}@Parcelize")

    close_line += 1
    line = out[close_line]
    before = line[:close_col]
    after = line[close_col:].strip()
    if after.startswith(": Parcelable"):
        return out
    if after.startswith("{"):
        out[close_line] = f"{before.rstrip()} : Parcelable {after}"
    elif after:
        out[close_line] = f"{before.rstrip()} : Parcelable{after}"
    else:
        out[close_line] = f"{before.rstrip()} : Parcelable"
    return out


def clean_imports(lines: list[str]) -> list[str]:
    out: list[str] = []
    for line in lines:
        stripped = line.strip()
        if stripped in STALE_IMPORTS:
            continue
        out.append(line)

    pkg_idx = next((i for i, line in enumerate(out) if line.startswith("package ")), None)
    if pkg_idx is None:
        return out

    has_parcelable = any("import android.os.Parcelable" in line for line in out)
    has_parcelize = any("import kotlinx.parcelize.Parcelize" in line for line in out)

    if not has_parcelable:
        out.insert(pkg_idx + 1, "")
        out.insert(pkg_idx + 2, "import android.os.Parcelable")
        pkg_idx = next(i for i, line in enumerate(out) if line.startswith("package "))

    if not has_parcelize:
        parcelable_idx = next(i for i, line in enumerate(out) if "import android.os.Parcelable" in line)
        out.insert(parcelable_idx + 1, "import kotlinx.parcelize.Parcelize")

    return out


def fix_java_list_types(text: str) -> str:
    return text.replace("List<Integer>", "List<Int>")


def fix_data_class_file(path: Path, dry_run: bool) -> bool:
    raw = path.read_text(encoding="utf-8", errors="replace")
    lines = split_lines(raw)

    if not any("data class " in line for line in lines):
        return False

    found = find_data_class(lines)
    if found is None:
        return False

    start, close_line, close_col, _ = found
    if already_parcelable(lines, start, close_line, close_col):
        return False

    lines = apply_parcelize(lines, start, close_line, close_col)
    lines = clean_imports(lines)
    updated = fix_java_list_types("\n".join(lines).rstrip("\n") + "\n")

    if updated == raw.replace("\r\n", "\n").replace("\r", "\n"):
        return False

    if dry_run:
        print(f"would fix {path.relative_to(ROOT)}")
    else:
        path.write_text(updated, encoding="utf-8", newline="\n")
    return True


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--dry-run", action="store_true")
    parser.add_argument("--rev", default="05f3837")
    parser.add_argument(
        "--scan",
        action="store_true",
        help="Also scan for Parcelable import + data class without @Parcelize",
    )
    args = parser.parse_args()

    paths = git_parcelable_paths(args.rev)
    if args.scan:
        scanned = scan_missing_parcelize()
        seen = {p.resolve() for p in paths}
        for path in scanned:
            if path.resolve() not in seen:
                paths.append(path)

    fixed = 0
    skipped = 0
    for path in sorted(set(paths)):
        if not path.is_file():
            continue
        if fix_data_class_file(path, args.dry_run):
            fixed += 1
        else:
            skipped += 1

    print(f"Fixed {fixed} Parcelable data classes ({skipped} unchanged/skipped)")


if __name__ == "__main__":
    main()
