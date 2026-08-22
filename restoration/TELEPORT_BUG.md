# Deep Dark block-teleport bug

The released bytecode passes the correct destination dimension ID but constructs the `Teleporter` with the player's **current** `WorldServer`:

```java
transferPlayerToDimension(player, dimensionID, new TeleporterDirect(player.getServerWorld()));
```

When the special entry block is broken in the Overworld, this supplies an Overworld-bound teleporter together with the Deep Dark dimension ID. The reverse block contains the same defect in the opposite direction.

The fix resolves/loads the target `WorldServer` first, constructs `TeleporterDirect` with that target world, reuses the same target world for its spawn position, and skips the transfer rather than dereferencing `null` if Forge still cannot load the registered dimension.

This is intentionally a separate commit from the binary source restoration.
