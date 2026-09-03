# Forge Foundation

> A professional foundation mod for Minecraft Java Edition built with Minecraft Forge 1.20.2

Forge Foundation is a Minecraft Java Edition mod created as a portfolio and learning project focused on understanding the architecture and development workflow of mods using the Forge ecosystem.

The project demonstrates custom content registration, configuration, creative tabs, custom blocks and items, and modern world generation using Forge's data generation system.

## 🚀 Features

### Ruby Ore

Forge Foundation adds a custom Ruby Ore to the Overworld.

The ore is integrated into Minecraft's world generation through:

- Configured Features
- Placed Features
- Biome Modifiers
- Data Generation

### Current Generation Settings

| Property | Value |
|---|---:|
| Vein size | 9 |
| Attempts per chunk | 4 |
| Minimum Y | -64 |
| Maximum Y | 80 |
| Dimension | Overworld |

## 🛠️ Technologies

- **Java 21**
- **Minecraft 1.20.2**
- **Minecraft Forge 48.1.0**
- **ForgeGradle 6**
- **Gradle**
- **Official Mojang Mappings**

## 📁 Project Structure

    src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── nemhh25/
    │   │           └── forgefoundation/
    │   │               ├── config/
    │   │               ├── registry/
    │   │               ├── worldgen/
    │   │               ├── datagen/
    │   │               └── ForgeFoundationMod.java
    │   │
    │   └── resources/
    │
    └── generated/
        └── resources/
            └── data/
                └── forgefoundation/
                    ├── worldgen/
                    │   ├── configured_feature/
                    │   └── placed_feature/
                    │
                    └── forge/
                        └── biome_modifier/

## 🌎 World Generation

The Ruby Ore generation follows Minecraft's modern data-driven world generation architecture.

    Configured Feature
            ↓
    Placed Feature
            ↓
    Biome Modifier
            ↓
    Overworld

### Configured Feature

Defines the actual Ruby Ore generation configuration, including the ore target and vein size.

### Placed Feature

Defines how frequently and at which heights the ore generates.

### Biome Modifier

Connects the Placed Feature to Overworld biomes during world generation.

### Data Generation

The world generation resources are generated using Forge's `DatapackBuiltinEntriesProvider` and `RegistrySetBuilder`.

## ⚙️ Configuration

Forge Foundation includes a Forge configuration system for mod settings.

Current configuration options include:

- Ruby Ore generation toggle
- Ruby Ore vein size
- Ruby Ore drop amount

Configuration files are generated automatically by Forge and can be found in the Minecraft configuration directory.

## 🔨 Building

Clone the repository:

    git clone https://github.com/YOUR_USERNAME/ForgeFoundation.git
    cd ForgeFoundation

Build the mod:

    ./gradlew build

On Windows:

    .\gradlew.bat build

The compiled `.jar` will be generated in:

    build/libs/

## 🧪 Development

To launch the Minecraft client during development:

    ./gradlew runClient

To generate data:

    ./gradlew runData

To compile the project:

    ./gradlew compileJava

## 📚 What I Learned

This project was developed as part of my study of Minecraft mod development and Java.

Through Forge Foundation, I practiced:

- Java project organization
- Object-oriented programming
- Minecraft Forge architecture
- Forge registries
- Custom item registration
- Custom block registration
- Creative tabs
- Mod configuration
- Resource Keys
- Dynamic registries
- Configured Features
- Placed Features
- Biome Modifiers
- Data Generation
- Datapack-based world generation
- Gradle and ForgeGradle
- Minecraft development environments
- Debugging version-specific Minecraft APIs

## 🎯 Project Goals

Forge Foundation was created primarily as a learning and portfolio project.

The goal was to understand how a Minecraft Forge mod is structured and how Minecraft's modern data-driven systems can be integrated into a clean Java project.

The project intentionally focuses on implementing systems correctly rather than adding a large amount of gameplay content.

## 📌 Version

**Forge Foundation 1.0.0**

| Component | Version |
|---|---|
| Minecraft | 1.20.2 |
| Forge | 48.1.0 |
| Java | 21 |

## 📄 License

This project is licensed under the MIT License.

## 👤 Author

**Nemhh25**

Minecraft Java Edition mod development project focused on learning Java, Forge and Minecraft's internal architecture.