# Restoration evidence

The source tree was reconstructed from `deeperinthecaves3.jar` (SHA-256 recorded in `original-jar.sha256`).

- `class-inventory.csv`: every released `.class` entry and its SHA-256.
- `resource-hashes.csv`: every released non-class file and its SHA-256. `META-INF/MANIFEST.MF` is preserved as `original-manifest.mf`; all other non-class resources are copied byte-for-byte into `src/main/resources`.
- `source-units.txt`: the 123 reconstructed outer Java source units corresponding to 264 released class files including inner/anonymous classes.

The checked-in Java source keeps SRG member names as an audit-friendly intermediate representation. The build performs only deterministic SRG-to-MCP identifier substitution before compilation.
