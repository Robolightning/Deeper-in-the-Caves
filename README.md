# Deeper in the Caves — 1.12.2 source restoration

This repository restores the Java source project for the Minecraft 1.12.2 release of **Deeper in the Caves / Deeper In The Caves Remake** from its official released JAR.

## Original project

- Original author: **Linfox / LinFoxGamer**
- Mod id: `stacked_dimensions_warden`
- Released version: `1.0.0`
- Minecraft: `1.12.2`
- Original package: `com.linfox.deeperinbedrock`
- Original release file: `deeperinthecaves3.jar`
- Original JAR SHA-256: `e6bd3786a9d87ad12c9a75e460b638bc8fdb2b949f1a6c00852ec249d64d0779`
- License: MIT

This repository is **not presented as the author's original development repository**. The Java source was reconstructed from the released bytecode. Original assets and data files are preserved from the release.

## Restoration layout

`src/restoredSrg/java` is the canonical reconstructed source. It intentionally retains the SRG Minecraft member names stored in the released bytecode. This makes the restoration auditable against `javap` and avoids silently guessing names.

ForgeGradle development sources use MCP names. The `remapRestoredSources` build task therefore performs an identifier-only remap with MCP `stable_39` before Java compilation and writes generated files under `build/generated-src/mcp`. No generated source is committed.

The `restoration/` directory records the original release hash, class inventory, resource hashes, original manifest, and the list of restored source units.

## Build

Use **JDK 8** and a Gradle version compatible with ForgeGradle 2.3 (Gradle 4.10.3 is recommended):

```text
gradle clean build
```

The first build downloads Forge/Minecraft dependencies and MCP `stable_39` mappings. To build offline after downloading the MCP archive yourself:

```text
gradle clean build -PmcpMappingsZip=/path/to/mcp_stable-39-1.12.zip
```

The build fails closed if a restored SRG symbol cannot be mapped instead of compiling a partially remapped tree.

## Restoration policy

The restoration commit aims to preserve released behavior, registry names, package names, resources, structures, recipes, entity behavior, and world generation. Decompiled formatting/local variable names are not expected to reproduce the original author's source text byte-for-byte.

Behavior changes are kept in later commits so they can be reviewed independently from the source restoration.

## Continuation

Restoration/continuation maintenance: **Robolightning**.

Original authorship remains with Linfox / LinFoxGamer; continuation work should not be interpreted as claiming authorship of the original mod.
