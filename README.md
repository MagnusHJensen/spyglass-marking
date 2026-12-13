# Spyglass Marking

Look at a mob or player through a spyglass and left-click to make it glow for your team. Like [Ping Wheel](https://modrinth.com/mod/ping-wheel), but you have to scout it out with a spyglass first.

## How it works

Zoom in with a spyglass (hold right-click) and left-click a mob or player. It glows red for five seconds, for you and everyone on your scoreboard `/team`. If you aren't on a team, only you see it.

- You can't mark through walls, and you can't mark invisible players or mobs.
- The glow is drawn on each client, so the target itself is never changed and other players never see it unless they're meant to.
- There's a short cooldown between marks.

## Installing

Install the mod on the server and on every client that should mark or see marks. Players without the mod can still join; they just can't mark or see marks. Fabric also needs Fabric API and Forge Config API Port.

## Config

A TOML file in the `config/` folder on the server, using NeoForge's config system ([Forge Config API Port](https://modrinth.com/mod/forge-config-api-port) on Fabric). It's `spyglassmarking-common.toml` (`spyglassmarking-local.toml` on NeoForge 26.3 and later).

| Option | Default | |
|---|---|---|
| `visibleTo` | `TEAM` | Who sees a mark: `TEAM` (the marker and their `/team` mates) or `ALL` |
| `glowSeconds` | `5` | How long the glow lasts, in seconds |
| `glowColor` | `#FF5555` | Glow color as a hex RGB value |
| `cooldownSeconds` | `1.0` | Time between marks, in seconds. `0` turns it off |
| `maxDistance` | `128` | How far away something can be marked, in blocks |

## Versions

| Minecraft | Loaders |
|---|---|
| 1.20.1 | Fabric, Forge |
| 1.21.1 | Fabric, NeoForge |
| 26.1 | Fabric, NeoForge |
| 26.2 | Fabric, NeoForge |
| 26.3 | Fabric, NeoForge |

Each Minecraft version lives on its own branch.

## Releasing

Pushing a tag (e.g. `1.0.0-26.3`) on a version branch runs the release workflow, which builds and uploads to Modrinth and CurseForge. Set `modrinth_id` and `curseforge_id` in `gradle.properties`, and the `MODRINTH_TOKEN` and `CURSEFORGE_TOKEN` repository secrets, first.

## Links

Join my [Discord](https://discord.gg/PHu8k32M3q) for support and updates!

## Thanks to

- [jaredlll08](https://github.com/jaredlll08) for creating [`MultiLoader-Template`](https://github.com/jaredlll08/MultiLoader-Template)
