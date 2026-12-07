# Nova 2.0 Addons

Standalone addons targeting **Nova 2.0 (`0.25.0-alpha.10`, Paper / Purpur 26.3)**.

## Contents

- `example-addon/` — **NovaShowcase** (`1.0.0`): showcases Nova 2.0 building sets, plants, redstone blocks, projectiles, custom tridents, and shaped backing pools.
- `delight-addons/` — **DelightAddons** multi-module Gradle build:
  - `farmersdelight/` — **Farmer's Delight** (including 34 writable double-sided Canvas Signs & Hanging Canvas Signs backed by Nova's `Sign` / `HangingSign` + `SignTileEntity`)
  - `rusticdelight/` — **Rustic Delight**
  - `brewinandchewin/` — **Brewin' And Chewin'**

## Building

First publish Nova 2.0 locally from the `Nova-2.0-Dev` repository:

```powershell
# Inside Nova-2.0-Dev
.\gradlew.bat publishToMavenLocal
```

Then build the addons:

```powershell
# NovaShowcase
cd example-addon
.\gradlew.bat addonJar

# Farmer's Delight, Rustic Delight, Brewin' And Chewin'
cd ..\delight-addons
.\gradlew.bat addonJar
```
