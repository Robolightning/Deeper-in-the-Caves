#!/usr/bin/env python3
from __future__ import annotations
import argparse, csv, hashlib, re, sys, zipfile
from pathlib import Path

ORIGINAL_SHA256 = 'e6bd3786a9d87ad12c9a75e460b638bc8fdb2b949f1a6c00852ec249d64d0779'
EXPECTED_SOURCE_UNITS = 123
EXPECTED_CLASS_ENTRIES = 264

def sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()

def load_csv(path: Path) -> dict[str, tuple[int, str]]:
    out = {}
    with path.open(newline='', encoding='utf-8') as f:
        for row in csv.DictReader(f):
            out[row['path']] = (int(row['size']), row['sha256'])
    return out

def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument('--original-jar', type=Path, help='Optional official deeperinthecaves3.jar for byte-for-byte topology verification')
    ns = ap.parse_args()
    root = Path(__file__).resolve().parents[1]

    sources = sorted((root/'src/restoredSrg/java').rglob('*.java'))
    if len(sources) != EXPECTED_SOURCE_UNITS:
        raise SystemExit(f'FAIL: expected {EXPECTED_SOURCE_UNITS} source units, got {len(sources)}')
    bad = []
    for p in sources:
        text = p.read_text(encoding='utf-8')
        if 'Decompilation failed' in text or 'Could not decompile' in text or 'goto Label' in text:
            bad.append(str(p.relative_to(root)))
    if bad:
        raise SystemExit('FAIL: decompiler failure markers remain: ' + ', '.join(bad))

    resources = load_csv(root/'restoration/resource-hashes.csv')
    classes = load_csv(root/'restoration/class-inventory.csv')
    if len(classes) != EXPECTED_CLASS_ENTRIES:
        raise SystemExit(f'FAIL: expected {EXPECTED_CLASS_ENTRIES} released class entries, inventory has {len(classes)}')

    expected_resources = {k:v for k,v in resources.items() if k.upper() != 'META-INF/MANIFEST.MF'}
    actual_resources = {}
    for p in (root/'src/main/resources').rglob('*'):
        if p.is_file():
            rel=p.relative_to(root/'src/main/resources').as_posix()
            data=p.read_bytes()
            actual_resources[rel]=(len(data),sha256_bytes(data))
    if actual_resources != expected_resources:
        missing=sorted(set(expected_resources)-set(actual_resources))
        extra=sorted(set(actual_resources)-set(expected_resources))
        changed=sorted(k for k in expected_resources.keys() & actual_resources.keys() if expected_resources[k] != actual_resources[k])
        raise SystemExit(f'FAIL: resource drift: missing={missing} extra={extra} changed={changed}')

    manifest = root/'restoration/original-manifest.mf'
    exp_manifest = resources.get('META-INF/MANIFEST.MF')
    if exp_manifest:
        data=manifest.read_bytes()
        if (len(data), sha256_bytes(data)) != exp_manifest:
            raise SystemExit('FAIL: original manifest evidence drifted')

    if ns.original_jar:
        jar_data=ns.original_jar.read_bytes()
        got=sha256_bytes(jar_data)
        if got != ORIGINAL_SHA256:
            raise SystemExit(f'FAIL: original JAR hash mismatch: {got}')
        with zipfile.ZipFile(ns.original_jar) as zf:
            jar_classes = {n:(len(zf.read(n)),sha256_bytes(zf.read(n))) for n in zf.namelist() if n.endswith('.class')}
            jar_resources = {n:(len(zf.read(n)),sha256_bytes(zf.read(n))) for n in zf.namelist() if not n.endswith('/') and not n.endswith('.class')}
        if jar_classes != classes:
            raise SystemExit('FAIL: class inventory does not match original JAR')
        if jar_resources != resources:
            raise SystemExit('FAIL: resource inventory does not match original JAR')

    print(f'PASS: {len(sources)} restored source units, {len(classes)} released class entries, {len(resources)} released resources')
    if ns.original_jar:
        print(f'PASS: original JAR SHA-256 {ORIGINAL_SHA256} and all inventory hashes verified')
    return 0

if __name__ == '__main__':
    raise SystemExit(main())
