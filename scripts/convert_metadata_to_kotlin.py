#!/usr/bin/env python3
"""Convert JADX-decompiled Kotlin (@Metadata) Java sources back to .kt files."""

from __future__ import annotations

import argparse
import re
import shutil
from dataclasses import dataclass
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_JAVA = ROOT / "app" / "src" / "main" / "java"

METADATA_BLOCK = re.compile(r"^@Metadata\([^)]*(?:\([^)]*\)[^)]*)*\)\s*", re.MULTILINE | re.DOTALL)
COMPILED_FROM = re.compile(r"/\* compiled from: ([^ ]+\.kt) \*/")
TOP_CLASS = re.compile(
    r"^@Metadata\b[\s\S]*?"
    r"(?:^[ \t]*(?:/\*[\s\S]*?\*/|//[^\n]*)\s*)*"
    r"^(?P<mods>(?:public\s+)?(?:final\s+)?(?:abstract\s+)?)"
    r"(?:/\* data \*/\s+)?"
    r"(?P<kind>class|interface|enum)\s+(?P<name>\w+)",
    re.MULTILINE,
)
FIELD = re.compile(
    r"^(?P<mods>(?:private|public|protected)\s+(?:final\s+)?(?:static\s+)?)"
    r"(?P<type>[\w<>,\s\[\]?.$]+?)\s+(?P<name>\w+)\s*(?:=\s*[^;]+)?;",
    re.MULTILINE,
)
ENUM_CONST = re.compile(
    r"public\s+static\s+final\s+\w+\s+(\w+)\s*=\s*new\s+\w+\((.*)\);",
    re.MULTILINE,
)
INTRINSICS = re.compile(r"^\s*Intrinsics\.checkNotNullParameter\([^;]+;\)\s*$", re.MULTILINE)
JADX_NOISE = re.compile(
    r"^/\* (?:compiled from:|loaded from:|JADX .*?)\*/\s*$|"
    r"^import kotlin\.Metadata;\s*$|"
    r"^import kotlin\.jvm\.internal\.DefaultConstructorMarker;\s*$|"
    r"^import kotlin\.jvm\.internal\.Intrinsics;\s*$",
    re.MULTILINE,
)

JAVA_TO_KOTLIN_TYPE = {
    "void": "Unit",
    "int": "Int",
    "long": "Long",
    "boolean": "Boolean",
    "float": "Float",
    "double": "Double",
    "char": "Char",
    "byte": "Byte",
    "short": "Short",
    "String": "String",
    "Object": "Any",
}


@dataclass
class Candidate:
    path: Path
    class_name: str
    kind: str
    is_data: bool
    is_kt: bool
    is_enum: bool


def java_type_to_kotlin(jtype: str) -> str:
    jtype = jtype.strip()
    jtype = re.sub(r"\s+", " ", jtype)
    if jtype.endswith("[]"):
        inner = java_type_to_kotlin(jtype[:-2])
        return f"Array<{inner}>" if inner in {"Int", "Long", "Boolean", "Float", "Double", "Char", "Byte", "Short"} else f"Array<{inner}>"
    if jtype.startswith("Continuation<? super "):
        inner = jtype[len("Continuation<? super ") : -1]
        return f"Continuation<{java_type_to_kotlin(inner)}?>"
    jtype = jtype.replace("? extends ", "").replace("? super ", "")
    generic = re.match(r"([\w.$]+)<(.+)>$", jtype)
    if generic:
        base = generic.group(1).split(".")[-1]
        args = [java_type_to_kotlin(a.strip()) for a in split_generics(generic.group(2))]
        base = JAVA_TO_KOTLIN_TYPE.get(base, base)
        return f"{base}<{', '.join(args)}>"
    simple = jtype.split(".")[-1]
    return JAVA_TO_KOTLIN_TYPE.get(simple, simple)


def split_generics(s: str) -> list[str]:
    parts: list[str] = []
    depth = 0
    cur: list[str] = []
    for ch in s:
        if ch == "<":
            depth += 1
        elif ch == ">":
            depth -= 1
        elif ch == "," and depth == 0:
            parts.append("".join(cur).strip())
            cur = []
            continue
        cur.append(ch)
    if cur:
        parts.append("".join(cur).strip())
    return parts


def strip_java_wrapper(text: str) -> str:
    text = METADATA_BLOCK.sub("", text, count=1)
    text = JADX_NOISE.sub("", text)
    text = INTRINSICS.sub("", text)
    text = re.sub(r"\n{3,}", "\n\n", text)
    return text


def find_candidates(java_root: Path) -> list[Candidate]:
    out: list[Candidate] = []
    for path in sorted(java_root.rglob("*.java")):
        if "$" in path.stem:
            continue
        text = path.read_text(encoding="utf-8", errors="replace")
        m = TOP_CLASS.search(text)
        if not m or m.group("name") != path.stem:
            continue
        out.append(
            Candidate(
                path=path,
                class_name=m.group("name"),
                kind=m.group("kind"),
                is_data="/* data */" in text or "public final /* data */ class" in text,
                is_kt=path.name.endswith("Kt.java"),
                is_enum="EnumEntries" in text or "Failed to restore enum class" in text,
            )
        )
    return out


def extract_data_fields(text: str) -> list[tuple[str, str, str]]:
    """Return (fieldName, kotlinType, leadingAnnotations) for data class properties."""
    fields: list[tuple[str, str, str]] = []
    for m in re.finditer(
        r"((?:@\w+(?:\([^)]*\))?\s*)*)private final ([\w<>,\s\[\]?.$]+?) (\w+);",
        text,
    ):
        ann, jtype, name = m.group(1).strip(), m.group(2).strip(), m.group(3)
        if name.startswith("$") or "Companion" in name:
            continue
        ann_lines = "\n".join(f"    {line.strip()}" for line in ann.splitlines() if line.strip())
        fields.append((name, java_type_to_kotlin(jtype), ann_lines))
    return fields


def is_parcelable(text: str) -> bool:
    return "implements Parcelable" in text or "Landroid/os/Parcelable;" in text


def extract_imports(text: str, parcelable: bool = False) -> str:
    imports = []
    for line in text.splitlines():
        if not line.startswith("import "):
            continue
        if any(
            skip in line
            for skip in (
                "kotlin.Metadata",
                "Intrinsics",
                "DefaultConstructorMarker",
                "android.os.Parcel;",
            )
        ):
            continue
        imports.append(line.replace("import ", "import ").rstrip(";"))
    if parcelable:
        imports.append("import android.os.Parcelable")
        imports.append("import kotlinx.parcelize.Parcelize")
    return "\n".join(dict.fromkeys(imports))


def convert_data_class(text: str, name: str, package: str) -> str:
    fields = extract_data_fields(text)
    if not fields:
        return convert_generic(text, name, package)
    parcelable = is_parcelable(text)
    param_lines: list[str] = []
    for n, t, ann in fields:
        if ann:
            param_lines.append(ann)
        param_lines.append(f"    val {n}: {t},")
    params = "\n".join(param_lines).rstrip(",")
    body = ""
    companion = re.search(
        r"/\* renamed from: .*?Companion.*?\*/\s*public static final class Companion \{([\s\S]*?)\n    \}",
        text,
    )
    if companion:
        body = "\n\n    companion object {\n" + javaish_to_kotlinish(companion.group(1), indent=8) + "\n    }"
    parcel_suffix = " : Parcelable" if parcelable else ""
    parcel_ann = "@Parcelize\n" if parcelable else ""
    return (
        f"package {package}\n\n{extract_imports(text, parcelable=parcelable)}\n\n"
        f"{parcel_ann}data class {name}(\n{params}\n){parcel_suffix}{body}\n"
    )


def convert_enum(text: str, name: str, package: str) -> str:
    ctor = re.search(
        rf"private {name}\(String str, int i, (.*?)\) \{{([\s\S]*?)\n    \}}",
        text,
    )
    ctor_params = ""
    ctor_assign = ""
    if ctor:
        args = [a.strip() for a in ctor.group(1).split(",")]
        if len(args) >= 4:
            ctor_params = f"(val {args[0].split()[-1]}: String, val {args[1].split()[-1]}: String, val {args[2].split()[-1]}: Int, val {args[3].split()[-1]}: Int)"
            ctor_assign = "\n".join(
                line.strip()
                for line in ctor.group(2).strip().splitlines()
                if line.strip().startswith("this.")
            )
    entries = ENUM_CONST.findall(text)
    entry_lines = []
    for ename, args in entries:
        entry_lines.append(f"    {ename}({args}),")
    if entry_lines:
        entry_lines[-1] = entry_lines[-1].rstrip(",")
    entries_block = "\n".join(entry_lines)
    return (
        f"package {package}\n\n{extract_imports(text)}\n\n"
        f"enum class {name}{ctor_params} {{\n"
        f"{entries_block}\n"
        f"{'    ' + ctor_assign if ctor_assign else ''}\n"
        f"}}\n"
    )


def convert_interface(text: str, name: str, package: str) -> str:
    text = strip_java_wrapper(text)
    # Nested interfaces first
    nested = re.findall(
        r"@Metadata[\s\S]*?public interface (\w+) \{([\s\S]*?)\n    \}",
        text,
    )
    nested_kt = []
    main_body = text
    for iname, ibody in nested:
        methods = convert_interface_methods(ibody)
        nested_kt.append(f"    interface {iname} {{\n{methods}\n    }}")
        main_body = re.sub(
            r"/\* compiled from:[\s\S]*?public interface " + re.escape(iname) + r" \{[\s\S]*?\n    \}",
            "",
            main_body,
            count=1,
        )
    methods = convert_interface_methods(main_body.split("{", 1)[-1] if "{" in main_body else "")
    nested_block = ("\n\n" + "\n\n".join(nested_kt)) if nested_kt else ""
    props = re.findall(r"String get(\w+)\(\);", text)
    prop_lines = [f"    val {p[0].lower()}{p[1:]}: String" for p in props]
    props_block = ("\n" + "\n".join(prop_lines)) if prop_lines else ""
    return (
        f"package {package}\n\n{extract_imports(text)}\n\n"
        f"interface {name} {{\n{props_block}\n{methods}{nested_block}\n}}\n"
    )


def convert_interface_methods(body: str) -> str:
    lines: list[str] = []
    for m in re.finditer(
        r"(?:Object|void|String|boolean|int|long|float|double|\w+(?:<[^>]+>)?)\s+(\w+)\((.*?)\)\s*;",
        body,
    ):
        name, params = m.group(1), m.group(2).strip()
        if name.startswith("get") and not params and name != "get":
            continue
        if "Continuation" in params:
            params = re.sub(r",?\s*Continuation<\? super ([^>]+)>\s+\w+", "", params)
            ret = java_type_to_kotlin(m.group(0).split()[0])
            if ret == "Object":
                ret = "Any?"
            lines.append(f"    suspend fun {name}({convert_params(params)}): {ret}")
        elif params:
            ret_type = m.group(0).split()[0]
            ret = "Unit" if ret_type == "void" else java_type_to_kotlin(ret_type)
            lines.append(f"    fun {name}({convert_params(params)}): {ret}")
        else:
            ret_type = m.group(0).split()[0]
            ret = "Unit" if ret_type == "void" else java_type_to_kotlin(ret_type)
            lines.append(f"    fun {name}(): {ret}")
    return "\n".join(lines)


def convert_params(params: str) -> str:
    if not params.strip():
        return ""
    out = []
    for p in split_params(params):
        p = p.strip()
        if not p:
            continue
        if p.startswith("final "):
            p = p[6:]
        parts = p.rsplit(" ", 1)
        if len(parts) != 2:
            continue
        jtype, pname = parts[0], parts[1]
        out.append(f"{pname}: {java_type_to_kotlin(jtype)}")
    return ", ".join(out)


def split_params(s: str) -> list[str]:
    parts: list[str] = []
    depth = 0
    cur: list[str] = []
    for ch in s:
        if ch == "<":
            depth += 1
        elif ch == ">":
            depth -= 1
        elif ch == "," and depth == 0:
            parts.append("".join(cur).strip())
            cur = []
            continue
        cur.append(ch)
    if cur:
        parts.append("".join(cur).strip())
    return parts


def convert_kt_file(text: str, name: str, package: str) -> str:
    base = name[:-2] if name.endswith("Kt") else name
    text = strip_java_wrapper(text)
    funs: list[str] = []
    for m in re.finditer(
        r"public static (?:/\* synthetic \*/ )?(?:final )?(?:void|\w+(?:<[^>]+>)?)\s+(\w+)\((.*?)\)\s*\{",
        text,
    ):
        fname, params = m.group(1), m.group(2)
        if fname.endswith("$default"):
            continue
        body_start = m.end()
        body = extract_balanced_brace(text, body_start - 1)
        receiver = ""
        param_list = convert_params(params)
        if param_list.startswith("receiver: "):
            pass
        # first param is often extension receiver in JADX
        raw_params = split_params(params)
        if raw_params:
            first = raw_params[0].rsplit(" ", 1)
            if len(first) == 2 and first[1] in {"receiver", "broadcastReceiver", "<this>"} or fname in {"goAsync"}:
                receiver = java_type_to_kotlin(first[0]) + "."
                param_list = convert_params(",".join(raw_params[1:]))
        ret = "Unit" if m.group(0).startswith("public static void") else "Any"
        funs.append(
            f"fun {receiver}{fname}({param_list}) {{\n"
            f"{javaish_to_kotlinish(body, indent=4)}\n"
            f"}}"
        )
    return f"package {package}\n\n{extract_imports(text)}\n\n" + "\n\n".join(funs) + "\n"


def extract_balanced_brace(text: str, start: int) -> str:
    depth = 0
    for i in range(start, len(text)):
        if text[i] == "{":
            depth += 1
        elif text[i] == "}":
            depth -= 1
            if depth == 0:
                return text[start + 1 : i]
    return ""


def javaish_to_kotlinish(body: str, indent: int = 4) -> str:
    body = INTRINSICS.sub("", body)
    body = re.sub(r"/\* JADX INFO:[\s\S]*?\*/\s*", "", body)
    body = re.sub(r"// from class:[^\n]+\n", "", body)
    replacements = (
        ("CollectionsKt.", ""),
        ("ArraysKt.", ""),
        ("StringsKt.", ""),
        ("MapsKt.", ""),
        ("SetsKt.", ""),
        ("LazyKt.", ""),
        ("BuildersKt__Builders_commonKt.", "BuildersKt."),
        ("BuildersKt.", ""),
        ("Unit.INSTANCE", "Unit"),
        ("Boolean.TRUE", "true"),
        ("Boolean.FALSE", "false"),
        ("new ", ""),
        ("this.", ""),
        (".INSTANCE", ".INSTANCE"),  # keep companion/object refs
    )
    for old, new in replacements:
        body = body.replace(old, new)
    pad = " " * indent
    lines: list[str] = []
    for raw in body.splitlines():
        line = raw.strip()
        if not line or line in {"{", "}"}:
            continue
        if line.startswith("@") and not line.startswith("@Override"):
            continue
        line = line.replace("@Override", "override")
        line = re.sub(r"^public (?:final )?", "", line)
        line = re.sub(r"^private (?:final )?", "private ", line)
        line = re.sub(r"^protected (?:final )?", "protected ", line)
        line = re.sub(r"^final ", "val ", line)
        line = re.sub(
            r"^(val |var |private |protected )?([\w<>,\[\]?.$]+)\s+(\w+)\s*=",
            lambda m: f"{m.group(1) or 'val '}{m.group(3)}: {java_type_to_kotlin(m.group(2))} =",
            line,
        )
        line = line.replace(";", "")
        lines.append(pad + line)
    return "\n".join(lines)


def convert_method_signature(prefix: str, ret: str, name: str, params: str) -> str:
    if not ret:
        ret = "void"
    if "Continuation" in params:
        params_clean = re.sub(r",?\s*Continuation<\? super ([^>]+)>\s+\w+", "", params)
        ret_k = java_type_to_kotlin(ret)
        if ret_k == "Object":
            ret_k = "Any?"
        return f"override suspend fun {name}({convert_params(params_clean)}): {ret_k}"
    ret_k = "Unit" if ret == "void" else java_type_to_kotlin(ret)
    p = convert_params(params)
    override = "override " if prefix.strip().startswith("override") else ""
    return f"{override}fun {name}({p}): {ret_k}"


def convert_class_members(class_body: str, indent: int = 4) -> str:
    out: list[str] = []
    i = 0
    n = len(class_body)
    while i < n:
        m = re.match(
            r"(?:(?:/\*[\s\S]*?\*/\s*)*)"
            r"(?:(@Override)\s*)?"
            r"(?:(public|private|protected)\s+)?"
            r"(?:(static)\s+)?"
            r"(?:(final)\s+)?"
            r"(?:(/\* synthetic \*/)\s*)?"
            r"(void|[\w<>,\[\]?.$]+)\s+(\w+)\(([^)]*)\)\s*\{",
            class_body[i:],
        )
        if m:
            start = i + m.end() - 1
            body = extract_balanced_brace(class_body, start)
            prefix = "override " if m.group(1) else ""
            sig = convert_method_signature(prefix, m.group(6), m.group(7), m.group(8))
            out.append(" " * indent + sig + " {")
            out.append(javaish_to_kotlinish(body, indent + 4))
            out.append(" " * indent + "}")
            i = start + len(body) + 2
            continue
        field = re.match(
            r"(?:(private|public|protected)\s+)?(?:(final)\s+)?(?:(static)\s+)?"
            r"([\w<>,\[\]?.$]+)\s+(\w+)\s*(?:=\s*[^;]+)?;",
            class_body[i:],
        )
        if field and not field.group(3):
            vis = field.group(1) or "private"
            mut = "val" if field.group(2) else "var"
            out.append(
                f"{' ' * indent}{vis} {mut} {field.group(5)}: {java_type_to_kotlin(field.group(4))}"
            )
            i += field.end()
            continue
        i += 1
    return "\n".join(out)


def convert_generic(text: str, name: str, package: str) -> str:
    text = strip_java_wrapper(text)
    header = TOP_CLASS.search(text)
    kind = header.group("kind") if header else "class"
    if kind == "interface":
        return convert_interface(text, name, package)
    if re.search(rf"public static final {name} INSTANCE", text):
        return convert_object_singleton(text, name, package)

    for pattern in (
        r"public (?:final )?\w+ copy\([\s\S]*?\n    \}\n",
        r"public static \w+ copy\$default\([\s\S]*?\n    \}\n",
        r"public boolean equals\([\s\S]*?\n    \}\n",
        r"public int hashCode\([\s\S]*?\n    \}\n",
        r"public String toString\([\s\S]*?\n    \}\n",
        r"public \w+ component\d+\(\)[\s\S]*?\n    \}\n",
        r"/\* synthetic \*/\s*public static \w+ \w+\([\s\S]*?\n    \}\n",
        r"public /\* synthetic \*/ void \w+\(\)[\s\S]*?\n    \}\n",
    ):
        text = re.sub(pattern, "", text)

    super_match = re.search(
        r"class \w+(?: extends ([\w<>,\s]+))?(?: implements ([\w,\s<>]+))?\s*\{",
        text,
    )
    supers: list[str] = []
    if super_match:
        if super_match.group(1):
            supers.append(java_type_to_kotlin(super_match.group(1).strip()))
        if super_match.group(2):
            supers.extend(java_type_to_kotlin(x.strip()) for x in super_match.group(2).split(","))
    extends = (" : " + ", ".join(supers)) if supers else ""

    body = text.split("{", 1)[-1].rsplit("}", 1)[0]
    members = convert_class_members(body)
    return (
        f"package {package}\n\n{extract_imports(text)}\n\n"
        f"class {name}{extends} {{\n{members}\n}}\n"
    )


def convert_object_singleton(text: str, name: str, package: str) -> str:
    text = strip_java_wrapper(text)
    if not re.search(rf"public static final {name} INSTANCE", text):
        return convert_generic(text, name, package)
    body = text.split("{", 1)[-1].rsplit("}", 1)[0]
    body = re.sub(rf"public static final {name} INSTANCE = new {name}\(\);\s*", "", body)
    members = convert_class_members(body)
    return f"package {package}\n\n{extract_imports(text)}\n\nobject {name} {{\n{members}\n}}\n"


def convert_file(candidate: Candidate) -> str:
    text = candidate.path.read_text(encoding="utf-8", errors="replace")
    package_m = re.search(r"^package ([\w.]+);", text, re.MULTILINE)
    package = package_m.group(1) if package_m else ""
    name = candidate.class_name
    if candidate.is_kt:
        return convert_kt_file(text, name, package)
    if candidate.is_data:
        return convert_data_class(text, name, package)
    if candidate.is_enum or candidate.kind == "enum":
        return convert_enum(text, name, package)
    if candidate.kind == "interface":
        return convert_interface(text, name, package)
    return convert_generic(text, name, package)


def kotlin_out_path(java_path: Path) -> Path:
    return java_path.with_suffix(".kt")


def remove_synthetic_siblings(java_path: Path) -> list[Path]:
    removed: list[Path] = []
    stem = java_path.stem
    for sibling in java_path.parent.glob(f"{stem}$*.java"):
        sibling.unlink()
        removed.append(sibling)
    return removed


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--java-root", type=Path, default=DEFAULT_JAVA)
    parser.add_argument("--dry-run", action="store_true")
    parser.add_argument("--limit", type=int, default=0)
    parser.add_argument(
        "--scope",
        choices=("all", "lolaspeak"),
        default="lolaspeak",
        help="Convert all @Metadata Java under java-root, or only com/lolaspeak/lolaspeak",
    )
    parser.add_argument("--delete-synthetics", action="store_true", default=True)
    args = parser.parse_args()

    java_root = args.java_root.resolve()
    candidates = find_candidates(java_root)
    if args.scope == "lolaspeak":
        candidates = [
            c for c in candidates
            if "com\\lolaspeak\\lolaspeak" in str(c.path) or "com/lolaspeak/lolaspeak" in str(c.path).replace("\\", "/")
        ]
    if args.limit:
        candidates = candidates[: args.limit]

    converted = 0
    synthetics = 0
    for cand in candidates:
        kt = convert_file(cand)
        out = kotlin_out_path(cand.path)
        if args.dry_run:
            print(f"would convert {cand.path.relative_to(ROOT)} -> {out.relative_to(ROOT)}")
            converted += 1
            continue
        out.parent.mkdir(parents=True, exist_ok=True)
        out.write_text(kt, encoding="utf-8", newline="\n")
        if args.delete_synthetics:
            for s in remove_synthetic_siblings(cand.path):
                synthetics += 1
        cand.path.unlink()
        converted += 1

    print(f"Converted {converted} files under {java_root.relative_to(ROOT)}")
    if synthetics:
        print(f"Removed {synthetics} synthetic $ Java files")


if __name__ == "__main__":
    main()
