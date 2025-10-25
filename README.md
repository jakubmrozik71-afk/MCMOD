# Sculk Plague Mod for Minecraft 1.20.1

A Fabric mod that introduces a dynamic Sculk plague system that spreads through player block placement, with infection mechanics, mob transformations, and cleansing systems.

## Features

### Infection System
- **Automatic Spread**: Every block you place triggers infection in a 5x5 area around it
- **Block Conversion**: Regular blocks transform into Sculk variants:
  - Stone → Sculk Stone
  - Dirt → Sculk Nylium
  - Sand → Sculk Sand
  - Wood → Infested Wood
  - Grass → Sculk Grass
  - Leaves → Sculk Leaves
  - Water → Infested Water (glowing green)

### Infected Mobs
Passive mobs that spawn on infected blocks become hostile:
- **Infested Cow** - Attacks with 3 block vision range
- **Raging Sheep** - Attacks with 3 block vision range
- **Screeching Chicken** - Attacks with 2 block vision range
- **Charging Boar** - Attacks with 4 block vision range

### Cleansing System
Fight back against the plague with:
- **Purification Stone** - Creates a 20x20 cleansing zone
- **Holy Beacon** - Emits powerful cleansing light (20x20 range)
- **Cleansing Altar** - Ritual block for cleansing (20x20 range)
- **Cleansing Potion** - Splash potion that cleanses 10x10 area for 60 seconds

## Building the Mod

To build this mod, run:

```bash
./gradlew build
```

The compiled mod JAR will be located in `build/libs/sculk-plague-mod-1.0.0.jar`

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) for Minecraft 1.20.1
2. Install [Fabric API](https://modrinth.com/mod/fabric-api)
3. Place the compiled JAR file in your `.minecraft/mods` folder
4. Launch Minecraft with the Fabric profile

## Requirements

- Minecraft 1.20.1
- Fabric Loader 0.15.11 or higher
- Fabric API 0.92.2 or higher
- Java 17 or higher

## Gameplay Tips

- The infection spreads continuously from every Sculk block
- Infected blocks create visual particle effects (green-blue)
- Cleansing blocks emit golden particles
- Some blocks are immune: Obsidian, Bedrock, Chests, Furnaces
- Former passive mobs cannot leave infected territory
- Use Cleansing Potions strategically to protect important areas

## License

MIT License
