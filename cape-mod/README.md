# Swexity Capes Mod

Minecraft Fabric Mod - Custom animated Capes with in-game selection menu.

## Features

- Press **C** to open the cape selection menu in-game
- 13 unique capes with preview thumbnails
- Click to equip/unequip capes
- Cape rendering through vanilla cape system (works like normal capes)
- UUID whitelist - only authorized players can use capes

## Whitelisted Players

| Player       | UUID                                   |
|-------------|----------------------------------------|
| swexity     | a0b6f7bb-458c-48e9-b649-ce15f635bea4 |
| doctoaxolotl | da2ef042-b12c-4da4-9605-17a17bb89ae3 |
| 3fjm        | 3b04c5e7-d33b-4cb5-b744-91579a6e57ee |

## Available Capes (1 EUR each)

1. Gem Cape
2. Gold Cloak
3. Code Cloak
4. Amethyst Cloak
5. Don't Touch My Life (Black)
6. Diamond Cloak
7. Silver Cloak
8. Demon 2024 Dead
9. Don't Touch My Life (White)
10. Nebula Cape
11. Goated Cloak
12. End Crystal Cape
13. Rocket Cloak (Jan 2025)

## Requirements

- Java 21 or higher
- Minecraft 1.21.1 - 1.21.4
- Fabric Loader 0.15.0+
- Fabric API

## Building

### Single version (default: 1.21.1)

```bash
gradlew.bat build
```

The JAR will be in `build/libs/`.

### All versions at once

```bash
build-all.bat
```

Built JARs for all versions will be in the `output/` folder.

### Specific version

Copy the version-specific `gradle.properties` from `versions/<version>/` to the root, then build:

```bash
copy versions\1.21.3\gradle.properties gradle.properties
gradlew.bat build
```

## First-time setup

If `gradle-wrapper.jar` is missing from `gradle/wrapper/`, you need to generate it:

1. Install Gradle 8.8+ on your system
2. Run: `gradle wrapper --gradle-version 8.8`
3. This creates the wrapper JAR

Or download it manually from https://services.gradle.org/distributions/gradle-8.8-bin.zip

## Installation

1. Build the mod (see above)
2. Copy the resulting JAR from `build/libs/` to your Minecraft `mods/` folder
3. Make sure Fabric Loader and Fabric API are installed
4. Launch Minecraft
5. Press **C** in-game to open the cape menu

## Adding animated capes

To make a cape animated:

1. Create individual frame PNGs (64x32 each, standard Minecraft cape format)
2. Place them in `src/main/resources/assets/swexity-capes/textures/capes/<cape_id>/`
3. Name them `frame_0.png`, `frame_1.png`, `frame_2.png`, etc.
4. In `CapeManager.java`, change the frame count for that cape:
   ```java
   registerCape(new CapeData("cape_id", "Cape Name", 8, 3));
   // 8 = number of frames, 3 = ticks per frame (lower = faster)
   ```

For static capes (single frame), place the PNG directly as:
`src/main/resources/assets/swexity-capes/textures/capes/<cape_id>.png`
