# Changelog

All notable changes to Iron's Teleport Guard are recorded here.

## [1.0.0] - 2026-12-04

### Added

- Server-side-only Forge 1.20.1 companion for Iron's Spellbooks `1.20.1-3.15.6`.
- A guarded `TeleportSpell.onCast` entry point that rejects incompatible queued cast data before the upstream unchecked cast.
- A warning log identifying the discarded incompatible cast-data type.
- Exact upstream host-JAR checksum verification in the Gradle build and GitHub Actions workflow.
- CI-built GitHub release automation for the `v1.0.0` tag.

### Scope

This release does not include the separate Goety BuffSystem patch and does not deploy to Linggango.
