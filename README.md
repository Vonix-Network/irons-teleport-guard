# Iron's Teleport Guard

A small **server-side-only** Forge companion mod for the Iron's Spellbooks TeleportSpell crash on Minecraft 1.20.1.

## What it fixes

Iron's Spellbooks `1.20.1-3.15.6` can reach `TeleportSpell.onCast` with a queued `ICastData` value that is not `TeleportSpell.TeleportData`. The host method performs an unchecked cast, producing a `ClassCastException` on the server tick loop.

Iron's Teleport Guard checks that boundary first. When the queued value is incompatible, it clears that invalid cast data, logs a warning, and skips that teleport cast. Legitimate `TeleportData` teleports are left unchanged.

## Requirements

- Minecraft **1.20.1**
- Forge **47.x**
- Iron's Spellbooks **1.20.1-3.15.6**
- Java **17 or newer**

The original Iron's Spellbooks mod remains required. This project is a companion patch, not a replacement or fork, and does not bundle the upstream mod.

## Installation

1. Install the required Iron's Spellbooks and its dependencies as usual.
2. Put `irons-teleport-guard-1.0.0.jar` in the server's `mods/` directory.
3. Do **not** install this companion on clients. Players can join with vanilla clients.

This release is intentionally scoped to the exact `1.20.1-3.15.6` host build. Do not assume compatibility with another Iron's Spellbooks version.

## Build

The CI workflow downloads the exact upstream compile pin and verifies its SHA-256 before building:

```text
./gradlew clean build --no-daemon
```

The distributable artifact is `build/libs/irons-teleport-guard-1.0.0.jar`. The GitHub release is produced by GitHub Actions from the `v1.0.0` tag; local builds are not the release deliverable.

## Upstream reference

- [Iron's Spellbooks 1.20.1-3.15.6 on CurseForge](https://www.curseforge.com/minecraft/mc-mods/irons-spells-n-spellbooks/files/7907340)
- [Iron's Spellbooks source](https://github.com/iron431/Irons-Spells-n-Spellbooks)

## License

This companion mod is licensed under the GNU Lesser General Public License v3.0 only. See [LICENSE](LICENSE).

The upstream Iron's Spellbooks artifact remains third-party software under its own license.
