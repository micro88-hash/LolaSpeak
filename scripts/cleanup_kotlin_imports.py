#!/usr/bin/env python3
"""Post-process converted Kotlin: fix imports and common JADX leftovers."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app" / "src" / "main" / "java"


def cleanup(text: str) -> str:
    text = re.sub(r"^import (.+);\s*$", r"import \1", text, flags=re.MULTILINE)
    text = text.replace("import kotlin.enums.EnumEntries;\n", "")
    text = text.replace("import kotlin.enums.EnumEntriesKt;\n", "")
    text = re.sub(r"^\s*Intrinsics\.checkNotNullParameter\([^\n]+\)\n", "", text, flags=re.MULTILINE)
    return text


def main() -> None:
    count = 0
    for path in JAVA.rglob("*.kt"):
        original = path.read_text(encoding="utf-8")
        updated = cleanup(original)
        if updated != original:
            path.write_text(updated, encoding="utf-8", newline="\n")
            count += 1
    print(f"Cleaned {count} Kotlin files")


if __name__ == "__main__":
    main()
