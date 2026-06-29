#!/usr/bin/env python3
"""Stage Java->Kotlin conversions as git renames (preserves file history).

Two-step workflow (recommended):
  1. python scripts/stage_java_to_kotlin_renames.py --scope lolaspeak
  2. python scripts/stage_java_to_kotlin_renames.py --scope lolaspeak --content-only

Or one shot:
  python scripts/stage_java_to_kotlin_renames.py --scope lolaspeak --stage-content
"""

from __future__ import annotations

import argparse
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_JAVA = ROOT / "app" / "src" / "main" / "java"
CACHE_DIR = ROOT / ".git" / "kotlin-stage-cache"


def git(*args: str, check: bool = True) -> subprocess.CompletedProcess[str]:
    result = subprocess.run(
        ["git", *args],
        cwd=ROOT,
        capture_output=True,
        text=True,
        encoding="utf-8",
        errors="replace",
    )
    if check and result.returncode != 0:
        raise RuntimeError(
            f"git {' '.join(args)} failed ({result.returncode}):\n{result.stderr.strip()}"
        )
    return result


def tracked_java_in_head() -> set[str]:
    result = git("ls-tree", "-r", "--name-only", "HEAD", "--")
    return {line.strip() for line in result.stdout.splitlines() if line.strip().endswith(".java")}


def rel_posix(path: Path) -> str:
    return path.relative_to(ROOT).as_posix()


def cache_key(kt_rel: str) -> str:
    return kt_rel.replace("/", "__")


def save_cache(pairs: list[tuple[str, str, str]]) -> None:
    CACHE_DIR.mkdir(parents=True, exist_ok=True)
    manifest: list[str] = []
    for kt_rel, java_rel, content in pairs:
        path = CACHE_DIR / cache_key(kt_rel)
        path.write_text(content, encoding="utf-8", newline="\n")
        manifest.append(f"{kt_rel}\t{java_rel}\t{path.name}")
    (CACHE_DIR / "manifest.tsv").write_text("\n".join(manifest) + "\n", encoding="utf-8", newline="\n")


def load_cache() -> list[tuple[Path, str, str, str]]:
    manifest = CACHE_DIR / "manifest.tsv"
    if not manifest.is_file():
        raise RuntimeError(
            f"missing {manifest}; run rename pass first (without --content-only)"
        )
    pairs: list[tuple[Path, str, str, str]] = []
    for line in manifest.read_text(encoding="utf-8").splitlines():
        if not line.strip():
            continue
        kt_rel, java_rel, filename = line.split("\t", 2)
        content = (CACHE_DIR / filename).read_text(encoding="utf-8", errors="replace")
        pairs.append((ROOT / kt_rel, kt_rel, java_rel, content))
    return pairs


def is_staged_rename(kt_rel: str) -> bool:
    result = git("diff", "--cached", "--name-status", "--", kt_rel, check=False)
    for line in result.stdout.splitlines():
        parts = line.split("\t")
        if len(parts) >= 2 and parts[0].startswith("R") and parts[-1].strip() == kt_rel:
            return True
    return False


def stage_rename(java_rel: str, kt_path: Path, dry_run: bool) -> bool:
    kt_rel = rel_posix(kt_path)
    if dry_run:
        print(f"rename {java_rel} -> {kt_rel}")
        return True

    if is_staged_rename(kt_rel):
        return True

    if git("checkout", "HEAD", "--", java_rel, check=False).returncode != 0:
        raise RuntimeError(f"could not restore {java_rel} from HEAD")

    kt_path.unlink(missing_ok=True)
    if git("mv", java_rel, kt_rel, check=False).returncode != 0:
        raise RuntimeError(f"git mv failed for {java_rel} -> {kt_rel}")
    return True


def stage_kotlin_content(pairs: list[tuple[Path, str, str, str]], dry_run: bool) -> None:
    for kt_path, kt_rel, _java_rel, kt_content in pairs:
        if dry_run:
            print(f"stage content {kt_rel}")
            continue
        kt_path.write_text(kt_content, encoding="utf-8", newline="\n")
        git("add", "--", kt_rel, check=False)


def stage_synthetic_deletions(head_java: set[str], dry_run: bool) -> None:
    for java_rel in sorted(head_java):
        if "$" not in Path(java_rel).name:
            continue
        java_path = ROOT / java_rel
        if not java_path.is_file():
            if dry_run:
                print(f"stage delete {java_rel}")
            else:
                git("add", "-u", "--", java_rel, check=False)


def collect_pairs(java_root: Path, scope: str, limit: int) -> list[tuple[Path, str, str, str]]:
    kt_files = sorted(java_root.rglob("*.kt"))
    if scope == "lolaspeak":
        kt_files = [p for p in kt_files if "/com/lolaspeak/lolaspeak/" in rel_posix(p)]
    if limit:
        kt_files = kt_files[:limit]

    pairs: list[tuple[Path, str, str, str]] = []
    for kt_path in kt_files:
        kt_rel = rel_posix(kt_path)
        java_rel = kt_rel[:-3] + ".java"
        if not kt_path.is_file():
            continue
        pairs.append((kt_path, kt_rel, java_rel, kt_path.read_text(encoding="utf-8", errors="replace")))
    return pairs


def run_content_only(args: argparse.Namespace) -> None:
    head_java = tracked_java_in_head()
    pairs = load_cache()
    if args.limit:
        pairs = pairs[: args.limit]
    stage_kotlin_content(pairs, args.dry_run)
    stage_synthetic_deletions(head_java, args.dry_run)
    print(f"Staged Kotlin content for {len(pairs)} files")


def run_renames(args: argparse.Namespace) -> None:
    java_root = args.java_root.resolve()
    head_java = tracked_java_in_head()
    pairs = collect_pairs(java_root, args.scope, args.limit)

    if not args.dry_run:
        save_cache([(kt_rel, java_rel, content) for _p, kt_rel, java_rel, content in pairs])

    renamed = 0
    added = 0
    skipped = 0
    errors: list[str] = []

    for kt_path, kt_rel, java_rel, _content in pairs:
        if java_rel in head_java:
            try:
                if stage_rename(java_rel, kt_path, args.dry_run):
                    renamed += 1
            except RuntimeError as exc:
                errors.append(f"{kt_rel}: {exc}")
            continue

        if args.dry_run:
            print(f"add new {kt_rel}")
        else:
            git("add", "--", kt_rel)
        added += 1

    print(f"Renamed (Java->Kotlin): {renamed}")
    print(f"Added (new Kotlin only): {added}")
    print(f"Skipped: {skipped}")
    if not args.dry_run:
        stage_synthetic_deletions(head_java, args.dry_run)
    if errors:
        print(f"Errors: {len(errors)}", file=sys.stderr)
        for line in errors[:20]:
            print(f"  {line}", file=sys.stderr)
        sys.exit(1)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--java-root", type=Path, default=DEFAULT_JAVA)
    parser.add_argument("--dry-run", action="store_true")
    parser.add_argument(
        "--content-only",
        action="store_true",
        help="Phase 2 only: write cached Kotlin bodies and stage synthetic $ deletions",
    )
    parser.add_argument(
        "--stage-content",
        action="store_true",
        help="Run rename pass then --content-only (two subprocess steps)",
    )
    parser.add_argument("--limit", type=int, default=0)
    parser.add_argument(
        "--scope",
        choices=("all", "lolaspeak"),
        default="lolaspeak",
    )
    args = parser.parse_args()

    if args.stage_content and args.content_only:
        parser.error("use either --stage-content or --content-only, not both")

    if args.stage_content:
        rename_args = [
            sys.executable,
            str(Path(__file__).resolve()),
            f"--scope={args.scope}",
            f"--java-root={args.java_root}",
        ]
        if args.limit:
            rename_args.append(f"--limit={args.limit}")
        if args.dry_run:
            rename_args.append("--dry-run")
        subprocess.run(rename_args, cwd=ROOT, check=True)
        print(
            "Rename pass done. Commit those renames, then run:\n"
            f"  python {Path(__file__).name} --scope {args.scope} --content-only"
        )
        return

    if args.content_only:
        run_content_only(args)
        return

    run_renames(args)


if __name__ == "__main__":
    main()
