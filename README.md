# Nova 2.0 Addons — NovaShowcase

Official reference & test showcase addon targeting **[Nova 2.0-Dev](https://github.com/YusufKGD/Nova-2.0-Dev)** (`0.25.0-alpha.10`, Paper / Purpur `26.3`, Java 25).

## Contents

- `example-addon/` — **NovaShowcase** (`1.0.0`): a single comprehensive flagship addon exercising Nova 2.0's block, item, vehicle, plant, redstone, audio, and resource-pack systems so addon developers have a working end-to-end reference.

### Highlighted Features in `NovaShowcase`

- **Complete Maple Wood Set**: sapling, leaves, log, wood, stripped log/wood, planks, stairs, slab, fence, fence gate, trapdoor, door, pressure plate, button, 3-slot MC 26.3 shelf, 16-angle double-sided writable sign & hanging sign (with custom editor GUI textures), boat, and chest boat.
- **Building & Decorative Sets**: Black Sandstone set (including smooth/cut/chiseled, stairs, slab, wall), Rose Quartz block + budding crystal + 4-stage directional crystal clusters, Macaw-style wooden & stone pathways, sittable chair & modular sofa.
- **Plants & Crops**: Strawberry Bush (vanilla `SweetBerryBushBlock` slowdown & damage), Pineapple Crop, 2-block Green Grapes / Coffee / Guarana crops, Tall Lavender, Reed, waterloggable Cattail, Waterlily, Spanish Moss, and 6-face Barnacles (`Multiface`).
- **Tools, Weapons & Utilities**: Emerald armor & tools, Hammer, Paxel, Spear, Void Totem, Resonating Mace, Stormseeker Trident, Ender Bundle, Echo Rod, Withered Bone Meal, Custom Jukebox Disc, and more.

## Building

1. Publish **Nova 2.0-Dev** to Maven Local first:

```powershell
# Inside Nova-2.0-Dev
.\gradlew.bat :nova:loaderJar publishToMavenLocal
```

2. Build **NovaShowcase**:

```powershell
# Inside Nova-2.0-Addons/example-addon
.\gradlew.bat clean addonJar
```

Output JAR: `example-addon/build/libs/NovaShowcase-1.0.0+Nova-0.25.jar`

## WAILA Textures

Nova 2.0 replaces the legacy `generateWailaTextures` Gradle task with automatic server-side rendering via **`WailaTask` (`TesseraRenderer`)** during resource pack generation. Simply place both the Nova plugin JAR and `NovaShowcase-1.0.0+Nova-0.25.jar` in your server's `plugins/` folder and rebuild/generate the resource pack — all custom block and crop stage WAILA icons are rendered automatically.
