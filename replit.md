# Sculk Plague Mod - Minecraft 1.20.1 Fabric Mod

## Project Overview
A comprehensive Minecraft Fabric modification for version 1.20.1 that introduces a dynamic Sculk plague system. The plague spreads through player block placement, transforming blocks and mobs, with a complete cleansing system to fight back.

## Current State
**Status**: Beta - Core mechanics implemented and compiling successfully

**Latest Build**: `build/libs/sculk-plague-mod-1.0.0.jar`

## Project Structure
```
├── src/main/java/com/sculkplague/
│   ├── SculkPlagueMod.java           # Main mod initializer
│   ├── block/
│   │   ├── ModBlocks.java            # Block registration
│   │   ├── SculkInfectedBlock.java   # Base infected block class
│   │   ├── InfestedWaterBlock.java   # Glowing infected water
│   │   ├── PurificationStoneBlock.java
│   │   ├── HolyBeaconBlock.java
│   │   └── CleansingAltarBlock.java
│   ├── item/
│   │   ├── ModItems.java             # Item registration
│   │   └── CleansingPotionItem.java  # Splash cleansing potion
│   ├── entity/
│   │   ├── ModEntities.java          # Entity registration
│   │   ├── InfestedCowEntity.java
│   │   ├── RagingSheepEntity.java
│   │   ├── ScreechingChickenEntity.java
│   │   └── ChargingBoarEntity.java
│   ├── infection/
│   │   ├── InfectionManager.java     # Core infection spreading logic
│   │   └── CleansingManager.java     # Cleansing system logic
│   └── mixin/
│       ├── BlockPlacementMixin.java  # Hooks block placement events
│       └── MobSpawnMixin.java        # Transforms mobs on infected blocks
├── src/main/resources/
│   ├── fabric.mod.json               # Mod metadata
│   └── sculkplague.mixins.json       # Mixin configuration
├── build.gradle                      # Build configuration
├── gradle.properties                 # Mod version and dependencies
└── README.md                         # User documentation
```

## Implemented Features

### Infection System
- **Block Conversion**: Stone → Sculk Stone, Dirt → Sculk Nylium, Sand → Sculk Sand, Wood → Infested Wood, Grass → Sculk Grass, Leaves → Sculk Leaves, Water → Infested Water
- **Spread Mechanism**: 5x5 radius around player-placed blocks
- **Visual Effects**: Green-blue sculk particles during infection
- **Immune Blocks**: Obsidian, Bedrock, Chests, Furnaces, and purification blocks

### Mob Transformations
- **Infested Cow**: 3-block vision range, 3 damage
- **Raging Sheep**: 3-block vision range, 2.5 damage  
- **Screeching Chicken**: 2-block vision range, 1.5 damage
- **Charging Boar**: 4-block vision range, 4 damage

### Cleansing System
- **Purification Stone**: 20x20 block cleansing range, golden particle effects
- **Holy Beacon**: 20x20 range with beam visual effect
- **Cleansing Altar**: 20x20 range with magical particles
- **Cleansing Potion**: 10x10 splash range, 60-second protection duration

## Technical Details
- **Minecraft Version**: 1.20.1
- **Fabric Loader**: 0.15.11+
- **Fabric API**: 0.92.2+
- **Java**: 17
- **Gradle**: 8.6
- **Build Tool**: Fabric Loom 1.6-SNAPSHOT

## Building the Mod
```bash
./gradlew build
```
Output JAR: `build/libs/sculk-plague-mod-1.0.0.jar`

## Installation
1. Install Fabric Loader for Minecraft 1.20.1
2. Install Fabric API mod
3. Copy the compiled JAR to `.minecraft/mods/`
4. Launch Minecraft with Fabric profile

## Data Storage
- Uses Minecraft's NBT (Named Binary Tag) system
- Infected block tracking stored in world save data
- Protected area information maintained in-memory per world
- Cooldown timers managed through server tick events

## Recent Changes
- Initial project setup with Fabric mod structure
- Implemented core infection spreading system with NBT persistence
- Created all infected block variants
- Added 4 infected mob types with custom AI
- Implemented purification block system
- Added cleansing potion mechanics
- Set up particle effects for infection and cleansing
- Configured Gradle build system successfully
- **Fixed critical issues identified in code review:**
  - Added `InfectionPersistentState` for NBT persistence - infection data now saves/loads with world
  - Fixed block placement mixin to only trigger on player placements (prevents performance issues)
  - Proper dimension tracking via world-specific persistent state (no cross-dimension interference)

## Next Phase Features
- Enhanced mob behaviors (Sculk Creeper explosion spreading, Enderman teleport mechanics)
- Additional block conversions
- Custom sound effects
- Smooth block transformation animations
- Configuration file for customizable parameters
- Purification block effect stacking
- Movement restriction AI for former passive mobs confined to infected territory

## Development Notes
- Mixins used for hooking into Minecraft's block placement and mob spawning
- Infection spreads automatically from each Sculk block with 1-second cooldown
- Cleansing areas can overlap and provide layered protection
- All visual effects use built-in Minecraft particles for compatibility
