#!/usr/bin/env python3
"""Deterministically remap restored SRG member names to MCP names.

This is the standalone equivalent of the Gradle remapRestoredSources task.
It changes whole identifier tokens only and fails if any func_*/field_* token is
not present in fields.csv or methods.csv from the supplied MCP mapping ZIP.
"""
from __future__ import annotations
import argparse, csv, re, shutil, sys, zipfile
from pathlib import Path

TOKEN = re.compile(r"\b(?:func|field)_\d+_[A-Za-z0-9_]+\b")

def load_names(zip_path: Path) -> dict[str, str]:
    names: dict[str, str] = {}
    with zipfile.ZipFile(zip_path) as zf:
        for entry in ("fields.csv", "methods.csv"):
            with zf.open(entry) as raw:
                import io
                reader = csv.reader(io.TextIOWrapper(raw, encoding="utf-8", newline=""))
                next(reader, None)
                for row in reader:
                    if len(row) >= 2:
                        names[row[0]] = row[1]
    return names

def main() -> int:
    p = argparse.ArgumentParser()
    p.add_argument("mapping_zip", type=Path)
    p.add_argument("source_dir", type=Path)
    p.add_argument("output_dir", type=Path)
    ns = p.parse_args()
    names = load_names(ns.mapping_zip)
    if ns.output_dir.exists():
        shutil.rmtree(ns.output_dir)
    unresolved: set[str] = set()
    for src in sorted(ns.source_dir.rglob("*.java")):
        rel = src.relative_to(ns.source_dir)
        text = src.read_text(encoding="utf-8")
        def repl(m: re.Match[str]) -> str:
            token = m.group(0)
            if token not in names:
                unresolved.add(token)
                return token
            return names[token]
        out = TOKEN.sub(repl, text)
        dst = ns.output_dir / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        dst.write_text(out, encoding="utf-8", newline="\n")
    if unresolved:
        print("Unresolved SRG names:", file=sys.stderr)
        for token in sorted(unresolved): print("  " + token, file=sys.stderr)
        return 2
    print(f"Remapped {sum(1 for _ in ns.source_dir.rglob('*.java'))} Java source units")
    return 0

if __name__ == "__main__":
    raise SystemExit(main())
