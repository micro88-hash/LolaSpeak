#!/usr/bin/env python3
"""Generate app-specific attrs.xml from R.styleable usage and apktool attrs source."""

from __future__ import annotations

import re
import xml.etree.ElementTree as ET
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE_ROOTS = (
    ROOT / "app" / "src" / "main" / "java" / "com" / "lolaspeak",
)
LAYOUT_ROOT = ROOT / "app" / "src" / "main" / "res" / "layout"
LAYOUT_ATTR_RE = re.compile(r'app:([A-Za-z0-9_]+)=')
CUSTOM_VIEW_RE = re.compile(r"<([a-z][a-z0-9_.]*)\.")
APK_ATTRS = Path(
    r"d:\LSH_Root\WORK\DebugApk\lolaspeak_v12.12.1_x64_xxhdpi\base\res\values\attrs.xml"
)
OUT = ROOT / "app" / "src" / "main" / "res" / "values" / "attrs.xml"

STYLEABLE_ARRAY_DECL_RE = re.compile(
    r"int\[\]\s+(\w+)\s*=\s*R\.styleable\.(\w+)\s*;"
)
STYLEABLE_OBTAIN_RE = re.compile(
    r"obtainStyledAttributes(?:\([^)]*?,\s*)?(?:[\w.]+\.)?R\.styleable\.(\w+)"
)
STYLEABLE_REF_RE = re.compile(r"(?:[\w.]+\.)?R\.styleable\.(\w+)")


def parse_apk_attrs(path: Path) -> dict[str, ET.Element]:
    text = path.read_text(encoding="utf-8")
    # ElementTree chokes on unquoted enum values sometimes; attrs.xml is well-formed.
    root = ET.fromstring(text)
    attrs: dict[str, ET.Element] = {}
    for child in root:
        if child.tag == "attr" and "name" in child.attrib:
            attrs[child.attrib["name"]] = child
    return attrs


def element_to_xml(elem: ET.Element, indent: str = "    ") -> str:
    name = elem.attrib["name"]
    fmt = elem.attrib.get("format")
    fmt_attr = f' format="{fmt}"' if fmt else ""
    if len(elem):
        inner = "\n".join(
            f"{indent}    {ET.tostring(c, encoding='unicode').strip()}"
            for c in elem
        )
        return f"{indent}<attr name=\"{name}\"{fmt_attr}>\n{inner}\n{indent}</attr>"
    return f'{indent}<attr name="{name}"{fmt_attr} />'


def match_styleable(full: str, names: set[str]) -> tuple[str, str] | None:
    matches = [name for name in names if full.startswith(name + "_")]
    if not matches:
        return None
    styleable = max(matches, key=len)
    return styleable, full[len(styleable) + 1 :]


def collect_styleables() -> dict[str, set[str]]:
    groups: dict[str, set[str]] = defaultdict(set)
    declared: set[str] = set()
    java_files: list[Path] = []
    for root in SOURCE_ROOTS:
        if root.is_dir():
            java_files.extend(root.rglob("*.java"))
            java_files.extend(root.rglob("*.kt"))
    for path in java_files:
        text = path.read_text(encoding="utf-8", errors="ignore")
        for _var, name in STYLEABLE_ARRAY_DECL_RE.findall(text):
            declared.add(name)
        declared.update(STYLEABLE_OBTAIN_RE.findall(text))

    for path in java_files:
        text = path.read_text(encoding="utf-8", errors="ignore")
        for ref in STYLEABLE_REF_RE.findall(text):
            if ref in declared:
                continue
            matched = match_styleable(ref, declared)
            if matched:
                groups[matched[0]].add(matched[1])

    for name in declared:
        groups.setdefault(name, set())
    return groups


def collect_layout_custom_attrs(needed: set[str]) -> None:
    custom_packages = (
        "rm.com.",
        "com.aitsuki.",
        "com.asksira.",
    )
    for path in LAYOUT_ROOT.rglob("*.xml"):
        for line in path.read_text(encoding="utf-8", errors="ignore").splitlines():
            if not any(pkg in line for pkg in custom_packages):
                continue
            needed.update(LAYOUT_ATTR_RE.findall(line))


def main() -> None:
    if not APK_ATTRS.is_file():
        raise SystemExit(f"Missing source attrs: {APK_ATTRS}")

    apk_attrs = parse_apk_attrs(APK_ATTRS)
    styleables = collect_styleables()

    needed_attrs: set[str] = set()
    for attrs in styleables.values():
        needed_attrs.update(attrs)
    collect_layout_custom_attrs(needed_attrs)

    # Always keep widget attr used by manifest/widgets
    needed_attrs.add("appWidgetRadius")

    missing: list[str] = []
    lines = ['<?xml version="1.0" encoding="utf-8"?>', "<resources>"]

    for name in sorted(needed_attrs):
        elem = apk_attrs.get(name)
        if elem is None:
            missing.append(name)
            lines.append(f'    <attr name="{name}" format="reference|string|integer|boolean|color|dimension|float" />')
            continue
        lines.append(element_to_xml(elem))

    for styleable_name in sorted(styleables):
        attrs = sorted(styleables[styleable_name])
        lines.append(f'    <declare-styleable name="{styleable_name}">')
        for attr in attrs:
            lines.append(f'        <attr name="{attr}" />')
        lines.append("    </declare-styleable>")

    lines.append("</resources>")
    OUT.write_text("\n".join(lines) + "\n", encoding="utf-8")

    print(f"Wrote {OUT.relative_to(ROOT)}")
    print(f"Styleables: {len(styleables)}, attrs: {len(needed_attrs)}")
    if missing:
        print(f"Missing in APK attrs ({len(missing)}): {', '.join(sorted(missing))}")


if __name__ == "__main__":
    main()
