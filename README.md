# Spyglass Marking

A mod that lets you mark a mob or player through a spyglass, making it glow for your team.

## How it works

Zoom in with a spyglass and left-click a mob or player. It glows red for five seconds, for you and everyone on your scoreboard `/team`.

You can't mark through walls, and you can't mark invisible mobs or players.

Install the mod on the server and on the clients that should mark or see marks. Players without the mod can still join.

## Config

`config/spyglassmarking-common.toml` (`spyglassmarking-local.toml` on NeoForge 26.3 and later):

| Option | Default | |
|---|---|---|
| `visibleTo` | `TEAM` | Who sees a mark: `TEAM` or `ALL` |
| `glowSeconds` | `5` | How long the glow lasts, in seconds |
| `glowColor` | `#FF5555` | Glow color as a hex RGB value |
| `cooldownSeconds` | `1.0` | Time between marks, in seconds |
| `maxDistance` | `128` | How far away something can be marked, in blocks |

## Links

Join my [Discord](https://discord.gg/PHu8k32M3q) for support and updates!
- [CurseForge page](https://www.curseforge.com/minecraft/mc-mods/spyglass-marking)
- [Modrinth page](https://modrinth.com/project/spyglass-marking)

## Thanks to

- [jaredlll08](https://github.com/jaredlll08) for creating [`Multiloader-Template`](https://github.com/jaredlll08/MultiLoader-Template)
