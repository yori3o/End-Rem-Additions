End Remastered Additions is an addon for the [End Remastered](https://modrinth.com/mod/endrem) mod, expanding it by adding new eyes.


[Modrinth link](https://modrinth.com/mod/end-remastered-additions)

[Curseforge link](https://www.curseforge.com/minecraft/mc-mods/end-remastered-additions)

## Eye sources

The Ominous Eye is a repeatable reward for players who earn Hero of the Village. The Aether Eye can appear in bronze, silver and gold dungeon rewards or in ruined portal chests if those are enabled. The Blossom Eye requires Bosses of Mass Destruction.

## Building

Use JDK 25 and a Java 21 toolchain. Run `./gradlew buildAndCollect` or `gradlew.bat buildAndCollect` on Windows. The 26.4 targets compile against the End Remastered 26.3 API. Wait for a compatible End Remastered build and test both loaders before distributing those targets.

## Optional analytics

Analytics are **off by default**. Open **Options → Yori3o** in Minecraft to enable or disable them for all participating yori3o mods in this game directory. Only the client sends data, once per session across the installed mods.

If enabled, yori3o.com receives random installation and session IDs, the launch time, Minecraft and loader versions, the IDs and versions of supported yori3o mods, game language, session length and time with a world loaded. The report excludes hardware identifiers, account names, server addresses and other mods. Session details expire after 30 days and activity days after 61 days.

Turning analytics off clears queued sessions and keeps your local deletion credentials. **Delete my data** also requests removal of your session and activity records. The request retries after reconnecting or restarting the game. A hash of the old installation ID blocks late requests for eight days. Totals without installation IDs remain.

Do not share or distribute the `config/yori3o-telemetry` directory. It contains private deletion credentials, queued events and your consent setting.
