# Iron's Teleport Guard v1.0.0

Server-side-only Forge 1.20.1 companion for Iron's Spellbooks `1.20.1-3.15.6`.

- Prevents the `TeleportSpell.onCast` `ClassCastException` when incompatible queued cast data reaches the host method.
- Discards only the invalid teleport cast and logs the incompatible data type.
- Leaves legitimate `TeleportData` teleports unchanged.
- Clients do not install this mod.

Install alongside the original Iron's Spellbooks JAR. This is a companion patch, not a replacement. The separate Goety BuffSystem patch is not included.

Upstream reference: https://www.curseforge.com/minecraft/mc-mods/irons-spells-n-spellbooks/files/7907340
