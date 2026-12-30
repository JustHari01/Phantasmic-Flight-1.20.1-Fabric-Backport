# Phantasmic Flight (UNOFFICIAL)

A phantom can carry you into the sky. Defeat it while it is carrying you to turn its wings into a temporary glider. Leave your elytra unequipped and aim for a safe landing. Fireworks cannot boost these wings.

## Sleep and spawning

Leaving a bed at night under open sky can summon phantoms. Sleeping with Bad Omen converts it to Insomnia Omen. New worlds default to `doInsomnia false`. The configuration controls spawn chance, cooldown, size and automatic third-person view.

## Installation

Install on both the client and server with Minecraft 1.20.1, Java 17, Fabric Loader 0.16.14 and Fabric API 0.92.2+1.20.1. Kaleido Config is bundled.

## Alpha testing

A dedicated server test used command-driven combat to check pickup, gliding and wing removal on landing. Client visuals and Better Combat compatibility remain untested.

## Credits

Unofficial backport of [Phantasmic Flight](https://modrinth.com/mod/phantasmic-flight) by ThePotatoArchivist. [Original source](https://github.com/ThePotatoArchivist/PhantasmicFlight/tree/8afb4998d960a392bcc9bcc069fc20a8061ec341) · [Backport source](https://github.com/JustHari01/Phantasmic-Flight-1.20.1-Fabric-Backport) · LGPL-3.0-or-later.

AI tools assisted with porting, testing, icon preparation and documentation.

## Changes by JustHari01, 2026-12-30

Adapted the Fabric build, Java 17 metadata, damage handling, player synchronization and save data, omen effects, bed interaction and rendering for 1.20.1. Build with Gradle 8.14.3 using a JDK 21 build environment and Java 17 compilation target. Run `gradle build`. See LICENSE and COPYING.
