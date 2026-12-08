package com.example.novashowcase.registry

import com.example.novashowcase.NovaShowcase
import org.bukkit.Particle
import org.bukkit.entity.LivingEntity
import org.joml.Vector3f
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.registry.registryEntrySetOf
import xyz.xenondevs.nova.registry.tags.EnchantmentTags
import xyz.xenondevs.nova.resources.ResourcePath
import xyz.xenondevs.nova.resources.ResourceType
import xyz.xenondevs.nova.resources.builder.data.TintSource
import xyz.xenondevs.nova.resources.builder.model.Model
import xyz.xenondevs.nova.resources.builder.model.ModelBuilder
import xyz.xenondevs.nova.world.entity.projectile.ProjectileDisplay
import xyz.xenondevs.nova.world.entity.projectile.ProjectileSound
import xyz.xenondevs.nova.world.entity.projectile.ProjectileSounds
import xyz.xenondevs.nova.world.entity.projectile.ProjectileTrail
import xyz.xenondevs.nova.world.entity.projectile.ProjectileType
import xyz.xenondevs.nova.world.item.behavior.Consumable
import xyz.xenondevs.nova.world.item.behavior.Damageable
import xyz.xenondevs.nova.world.item.behavior.Enchantable
import xyz.xenondevs.nova.world.item.behavior.PlaceOnLiquid
import xyz.xenondevs.nova.world.item.behavior.Stripping
import xyz.xenondevs.nova.world.item.behavior.ThrowableProjectile
import xyz.xenondevs.nova.world.item.behavior.Tool
import xyz.xenondevs.nova.world.item.behavior.Trident
import xyz.xenondevs.nova.world.item.behavior.Weapon
import xyz.xenondevs.nova.world.item.tool.VanillaToolCategories
import xyz.xenondevs.nova.world.item.tool.VanillaToolTiers
import java.awt.Color
import io.papermc.paper.datacomponent.item.consumable.ItemUseAnimation
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.block.BlockType
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import xyz.xenondevs.nova.world.block.blockType
import org.bukkit.Sound
import org.bukkit.entity.FishHook
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.registry.entries.JukeboxSongEntries
import xyz.xenondevs.nova.registry.entries.MobEffectEntries
import xyz.xenondevs.nova.resources.builder.layout.item.ConditionItemModelProperty
import xyz.xenondevs.nova.resources.builder.layout.item.ItemModelCreationScope
import xyz.xenondevs.nova.resources.builder.layout.item.ItemModelSelectorScope
import xyz.xenondevs.nova.world.item.behavior.Brush
import xyz.xenondevs.nova.world.item.behavior.BrushLogic
import xyz.xenondevs.nova.world.item.behavior.Cooldown
import xyz.xenondevs.nova.world.item.behavior.Bundle
import xyz.xenondevs.nova.world.item.behavior.Consumable.ConsumeEffect.ApplyStatusEffects
import xyz.xenondevs.nova.world.item.behavior.Consumable.ConsumeEffect.ApplyStatusEffects.Effect
import xyz.xenondevs.nova.world.item.behavior.Consumable.ConsumeEffect.ClearAllStatusEffects
import xyz.xenondevs.nova.world.item.behavior.Consumable.ConsumeEffect.PlaySound
import xyz.xenondevs.nova.world.item.behavior.Consumable.ConsumeEffect.TeleportRandomly
import xyz.xenondevs.nova.world.item.behavior.DeathProtection
import xyz.xenondevs.nova.world.item.behavior.ElytraBooster
import xyz.xenondevs.nova.world.item.behavior.Fertilizing
import xyz.xenondevs.nova.world.item.behavior.FishingRod
import xyz.xenondevs.nova.world.item.behavior.FishingRodLogic
import xyz.xenondevs.nova.world.item.behavior.Igniting
import xyz.xenondevs.nova.world.item.behavior.Instrument
import xyz.xenondevs.nova.world.item.behavior.InstrumentLogic
import xyz.xenondevs.nova.world.item.behavior.JukeboxPlayable
import xyz.xenondevs.nova.world.item.behavior.Mace
import xyz.xenondevs.nova.world.item.behavior.Shearing
import xyz.xenondevs.nova.world.item.behavior.Spear
import xyz.xenondevs.nova.world.item.behavior.Spyglass
import kotlin.random.Random

@Init(stage = InitStage.PRE_PACK)
object Items {

    // --- Palm Wood Block Items ---
    val PALM_PLANKS = NovaShowcase.registerItem(Blocks.PALM_PLANKS)
    val PALM_LOG = NovaShowcase.registerItem(Blocks.PALM_LOG)
    val STRIPPED_PALM_LOG = NovaShowcase.registerItem(Blocks.STRIPPED_PALM_LOG)
    val PALM_SLAB = NovaShowcase.registerItem(Blocks.PALM_SLAB)
    val PALM_FENCE_GATE = NovaShowcase.registerItem(Blocks.PALM_FENCE_GATE)
    val PALM_TRAPDOOR = NovaShowcase.registerItem(Blocks.PALM_TRAPDOOR)
    val PALM_PRESSURE_PLATE = NovaShowcase.registerItem(Blocks.PALM_PRESSURE_PLATE)
    val PALM_LEAVES = NovaShowcase.item(Blocks.PALM_LEAVES) {
        modelDefinition {
            model = model {
                model = {
                    ModelBuilder(
                        Model(
                            parent = ResourcePath(ResourceType.Model, "minecraft", "block/leaves"),
                            textures = mapOf("all" to Model.Texture("novashowcase:block/palm_leaves"))
                        )
                    )
                }
                tintSource[0] = TintSource.Constant(Color(0x48B518))
            }
        }
    }

    val PALM_SAPLING: xyz.xenondevs.nova.registry.RegistryEntry.Paper<org.bukkit.inventory.ItemType> =
        NovaShowcase.item(Blocks.PALM_SAPLING) {
            modelDefinition {
                model = buildModel { createLayeredModel("block/palm_sapling") }
            }
        }

    val PALM_STAIRS = NovaShowcase.item(Blocks.PALM_STAIRS) {
        modelDefinition {
            model = buildModel { createStairsModel("block/palm_planks") }
        }
    }

    val PALM_FENCE = NovaShowcase.item(Blocks.PALM_FENCE) {
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "block/fence_inventory"),
                        textures = mapOf("texture" to Model.Texture("novashowcase:block/palm_planks"))
                    )
                )
            }
        }
    }

    val PALM_DOOR = NovaShowcase.item(Blocks.PALM_DOOR) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/palm_door") }
        }
    }

    val PALM_BUTTON = NovaShowcase.item(Blocks.PALM_BUTTON) {
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "block/button_inventory"),
                        textures = mapOf("texture" to Model.Texture("novashowcase:block/palm_planks"))
                    )
                )
            }
        }
    }

    // --- Stone, Ore, Crystal, Pane, Lantern & Soil Items ---
    val TOPAZ_ORE = NovaShowcase.registerItem(Blocks.TOPAZ_ORE)
    val DEEPSLATE_TOPAZ_ORE = NovaShowcase.registerItem(Blocks.DEEPSLATE_TOPAZ_ORE)
    val BLACK_SAND = NovaShowcase.registerItem(Blocks.BLACK_SAND)
    val BLACK_SANDSTONE = NovaShowcase.registerItem(Blocks.BLACK_SANDSTONE)
    val ROSE_QUARTZ_BLOCK = NovaShowcase.registerItem(Blocks.ROSE_QUARTZ_BLOCK)
    val SPHALERITE_LAMP = NovaShowcase.registerItem(Blocks.SPHALERITE_LAMP)
    val ORIGIN_GRASS = NovaShowcase.registerItem(Blocks.ORIGIN_GRASS)

    val BLACK_SANDSTONE_WALL = NovaShowcase.item(Blocks.BLACK_SANDSTONE_WALL) {
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "block/wall_inventory"),
                        textures = mapOf("wall" to Model.Texture("novashowcase:block/black_sandstone"))
                    )
                )
            }
        }
    }

    val ROSE_QUARTZ_CLUSTER = NovaShowcase.item(Blocks.ROSE_QUARTZ_CLUSTER) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/rose_quartz_chunk") }
        }
    }

    val REDWOOD_PANE = NovaShowcase.item(Blocks.REDWOOD_PANE) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/redwood_planks") }
        }
    }

    val GLOWING_LANTERN = NovaShowcase.item(Blocks.GLOWING_LANTERN) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/blackstone_bulb") }
        }
    }

    // --- Materials, Tools, Custom Trident & Throwable Projectile (Untouched!) ---
    val TOPAZ = NovaShowcase.item("topaz") {
        modelDefinition {
            model = buildModel { createLayeredModel("item/topaz") }
        }
    }

    val TOPAZ_SWORD = NovaShowcase.item("topaz_sword") {
        maxStackSize(1)
        behaviors(
            Weapon(attackDamage = 7.5, attackSpeed = 1.6, canSweepAttack = true),
            Tool(toolTier = VanillaToolTiers.DIAMOND, toolCategories = setOf(VanillaToolCategories.SWORD)),
            Damageable(maxDurability = 1200, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 16, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "item/handheld"),
                        textures = mapOf("layer0" to Model.Texture("novashowcase:item/topaz_sword"))
                    )
                )
            }
        }
    }

    val TOPAZ_PICKAXE = NovaShowcase.item("topaz_pickaxe") {
        maxStackSize(1)
        behaviors(
            Weapon(attackDamage = 5.0, attackSpeed = 1.2),
            Tool(
                toolTier = VanillaToolTiers.DIAMOND,
                toolCategories = setOf(VanillaToolCategories.PICKAXE),
                breakSpeed = 8.5f
            ),
            Damageable(maxDurability = 1200, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 16, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "item/handheld"),
                        textures = mapOf("layer0" to Model.Texture("novashowcase:item/topaz_pickaxe"))
                    )
                )
            }
        }
    }

    val TOPAZ_AXE = NovaShowcase.item("topaz_axe") {
        maxStackSize(1)
        behaviors(
            Weapon(attackDamage = 9.0, attackSpeed = 1.0),
            Tool(
                toolTier = VanillaToolTiers.DIAMOND,
                toolCategories = setOf(VanillaToolCategories.AXE),
                breakSpeed = 8.5f
            ),
            Stripping,
            Damageable(maxDurability = 1200, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 16, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "item/handheld"),
                        textures = mapOf("layer0" to Model.Texture("novashowcase:item/topaz_axe"))
                    )
                )
            }
        }
    }

    val TOPAZ_TRIDENT = NovaShowcase.item("topaz_trident") {
        maxStackSize(1)
        behaviors(
            Weapon(attackDamage = 9.0, attackSpeed = 1.1),
            Damageable(maxDurability = 500, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 15, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Trident {
                display = ProjectileDisplay.trident(scale = Vector3f(2.0f, 2.0f, 2.0f))
                sounds = ProjectileSounds(
                    returnSound = ProjectileSound("minecraft:item.trident.return")
                )
                trail = ProjectileTrail(
                    particle = Particle.ELECTRIC_SPARK,
                    count = 1,
                    intervalTicks = 1
                )
                events {
                    onHitEntity { _, target, _ ->
                        target.world.spawnParticle(
                            Particle.CRIT,
                            target.location.add(0.0, 1.0, 0.0),
                            10, 0.25, 0.25, 0.25, 0.05
                        )
                    }
                    onReturn { custom ->
                        custom.entity.world.spawnParticle(
                            Particle.ENCHANT,
                            custom.entity.location,
                            12, 0.2, 0.2, 0.2, 0.1
                        )
                    }
                }
            }
        )
        modelDefinition {
            model = tridentModel(
                inventoryModel = { createLayeredModel("item/topaz_trident") },
                inHandModel = { getModel("novashowcase:item/topaz_trident_in_hand") },
                throwingModel = { getModel("novashowcase:item/topaz_trident_throwing") }
            )
        }
    }

    val THROWING_PEBBLE = NovaShowcase.item("throwing_pebble") {
        maxStackSize(16)
        behaviors(
            Cooldown(cooldown = 8),
            ThrowableProjectile(
                projectileType = ProjectileType.SNOWBALL,
                baseSpeed = 1.65,
                consume = true
            ) {
                display = ProjectileDisplay(
                    scale = Vector3f(0.6f, 0.6f, 0.6f)
                )
                sounds = ProjectileSounds(
                    launchSound = ProjectileSound("minecraft:entity.snowball.throw", volume = 0.7f, pitch = 0.8f),
                    hitEntitySound = ProjectileSound("minecraft:block.stone.hit", volume = 1.0f, pitch = 1.1f),
                    hitBlockSound = ProjectileSound("minecraft:block.stone.break", volume = 0.8f, pitch = 1.2f)
                )
                trail = ProjectileTrail(Particle.CRIT, count = 1, intervalTicks = 2)
                events {
                    onHitEntity { custom, target, _ ->
                        val living = target as? LivingEntity ?: return@onHitEntity
                        val shooter = custom.entity.shooter as? LivingEntity
                        living.damage(3.0, shooter)
                        living.world.spawnParticle(Particle.CRIT, custom.entity.location, 6, 0.15, 0.15, 0.15, 0.05)
                    }
                    onHitBlock { custom, _, _, _ ->
                        custom.entity.world.spawnParticle(
                            Particle.SMOKE,
                            custom.entity.location,
                            4,
                            0.1,
                            0.1,
                            0.1,
                            0.02
                        )
                    }
                }
            }
        )
        modelDefinition {
            model = buildModel { createLayeredModel("item/pebble") }
        }
    }

    // --- Plant, Crop & Water Plant Items (Biomes O' Plenty & Flora) ---
    val GLOWFLOWER = NovaShowcase.item(Blocks.GLOWFLOWER) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/glowflower") }
        }
    }

    val ORANGE_COSMOS = NovaShowcase.item(Blocks.ORANGE_COSMOS) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/orange_cosmos") }
        }
    }

    val BLUE_HYDRANGEA = NovaShowcase.item(Blocks.BLUE_HYDRANGEA) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/blue_hydrangea_top") }
        }
    }

    val ICY_IRIS = NovaShowcase.item(Blocks.ICY_IRIS) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/icy_iris_top") }
        }
    }

    val PINEAPPLE = NovaShowcase.item(Blocks.PINEAPPLE_CROP, "pineapple") {
        behaviors(Consumable(nutrition = 4, saturation = 3.0f))
        modelDefinition {
            model = buildModel { createLayeredModel("item/pineapple") }
        }
    }

    val STRAWBERRY: xyz.xenondevs.nova.registry.RegistryEntry.Paper<org.bukkit.inventory.ItemType> =
        NovaShowcase.item(Blocks.STRAWBERRY_BUSH, "strawberry") {
            behaviors(Consumable(nutrition = 3, saturation = 2.4f))
            modelDefinition {
                model = buildModel { createLayeredModel("item/strawberry") }
            }
        }

    val WATERGRASS = NovaShowcase.item(Blocks.WATERGRASS) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/watergrass") }
        }
    }

    val TALL_WATERGRASS = NovaShowcase.item(Blocks.TALL_WATERGRASS) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/watergrass") }
        }
    }

    val WATERLILY = NovaShowcase.item(Blocks.WATERLILY) {
        behaviors(PlaceOnLiquid(Blocks.WATERLILY, onWater = true, onLava = false))
        modelDefinition {
            model = buildModel { createLayeredModel("item/waterlily") }
        }
    }

    val BURNING_LOTUS = NovaShowcase.item(Blocks.BURNING_LOTUS) {
        behaviors(PlaceOnLiquid(Blocks.BURNING_LOTUS, onWater = false, onLava = true))
        modelDefinition {
            model = buildModel { createLayeredModel("block/burning_blossom") }
        }
    }

    val CATTAIL_REED = NovaShowcase.item(Blocks.CATTAIL_REED) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/cattail") }
        }
    }

    val TINY_DESERT_CACTUS = NovaShowcase.item(Blocks.TINY_DESERT_CACTUS) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/tiny_cactus") }
        }
    }

    val SEA_OATS_KELP = NovaShowcase.item(Blocks.SEA_OATS_KELP) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/sea_oats") }
        }
    }

    val LUMALOOP_VINE = NovaShowcase.item(Blocks.LUMALOOP_VINE) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/lumaloop_lit") }
        }
    }

    val SPANISH_MOSS = NovaShowcase.item(Blocks.SPANISH_MOSS) {
        modelDefinition {
            model = buildModel { createLayeredModel("block/spanish_moss") }
        }
    }

    val BARNACLES = NovaShowcase.item(Blocks.BARNACLES) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/barnacles") }
        }
    }

    val CLOVER_PATCH = NovaShowcase.item(Blocks.CLOVER_PATCH) {
        modelDefinition {
            model = buildModel { createLayeredModel("item/clover") }
        }
    }

    // --- Real Block-Based Seating ---
    val WOODEN_CHAIR = NovaShowcase.item(Blocks.WOODEN_CHAIR) {
        modelDefinition {
            model = buildModel { getModel("novashowcase:block/wooden_chair") }
        }
    }

    val COZY_SOFA = NovaShowcase.item(Blocks.COZY_SOFA) {
        modelDefinition {
            model = buildModel { getModel("novashowcase:block/sofa") }
        }
    }


    // --- Vanilla Item Behavior Showcase Items ---

    private fun loreLine(text: String, color: NamedTextColor = NamedTextColor.GRAY): Component =
        Component.text(text, color).decoration(TextDecoration.ITALIC, false)

    private fun ItemModelCreationScope<ItemModelSelectorScope>.tintedVanillaModel(
        texture: String,
        color: Int,
        parent: String = "item/generated"
    ) = model {
        model = {
            ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                    textures = mapOf("layer0" to Model.Texture(texture))
                )
            )
        }
        tintSource[0] = TintSource.Constant(Color(color))
    }

    val ETERNAL_TOTEM = NovaShowcase.item("eternal_totem") {
        maxStackSize(1)
        lore(
            loreLine("Reusable Totem of Undying", NamedTextColor.AQUA),
            loreLine("10 uses | 10s cooldown | Buffed regen & speed")
        )
        behaviors(
            Damageable(maxDurability = 10, repairIngredient = registryEntrySetOf(TOPAZ)),
            Cooldown(cooldown = 200),
            DeathProtection(
                deathEffects = listOf(
                    ClearAllStatusEffects,
                    ApplyStatusEffects(
                        listOf(
                            Effect(MobEffectEntries.REGENERATION, duration = 600, amplifier = 2),
                            Effect(MobEffectEntries.ABSORPTION, duration = 200, amplifier = 2),
                            Effect(MobEffectEntries.SPEED, duration = 200, amplifier = 1),
                            Effect(MobEffectEntries.FIRE_RESISTANCE, duration = 800, amplifier = 0)
                        )
                    )
                ),
                consume = false,
                durabilityDamage = 1
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/totem_of_undying", 0x40E0D0)
        }
    }

    val SWIFT_FISHING_ROD = NovaShowcase.item("swift_fishing_rod") {
        maxStackSize(1)
        lore(
            loreLine("Inherent Luck +3 & Fast Bite (-3s)", NamedTextColor.GOLD),
            loreLine("Custom cast boost & sparkle trail")
        )
        behaviors(
            Damageable(maxDurability = 256, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 15, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            FishingRod(
                luckBonus = 3,
                lureSpeedBonus = 60,
                logic = object : FishingRodLogic {
                    override fun onCast(player: Player, rod: ItemStack, hand: EquipmentSlot, hook: FishHook) {
                        hook.velocity = hook.velocity.multiply(1.35)
                        hook.world.spawnParticle(
                            Particle.SPLASH,
                            hook.location,
                            10, 0.2, 0.2, 0.2, 0.1
                        )
                    }

                    override fun onReel(player: Player, rod: ItemStack, hand: EquipmentSlot, hook: FishHook, damage: Int): Int {
                        if (damage > 0) {
                            player.world.spawnParticle(
                                Particle.HAPPY_VILLAGER,
                                player.location.add(0.0, 1.2, 0.0),
                                8, 0.35, 0.35, 0.35, 0.05
                            )
                        }
                        return damage
                    }
                }
            )
        )
        modelDefinition {
            model = condition(ConditionItemModelProperty.FishingRodCast) {
                onTrue = tintedVanillaModel("minecraft:item/fishing_rod_cast", 0xFFD166, "item/handheld_rod")
                onFalse = tintedVanillaModel("minecraft:item/fishing_rod", 0xFFD166, "item/handheld_rod")
            }
        }
    }

    val ARCHAEOLOGIST_BRUSH = NovaShowcase.item("archaeologist_brush") {
        maxStackSize(1)
        lore(
            loreLine("2.5x faster brushing speed", NamedTextColor.YELLOW),
            loreLine("Brush sand/gravel for bonus pebbles & topaz")
        )
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 12, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Brush(
                useDuration = 200,
                brushInterval = 4,
                durabilityDamage = 1,
                logic = object : BrushLogic {
                    override fun brushBlock(player: Player, brush: ItemStack, block: Block, face: BlockFace): Boolean {
                        val dropLoc = block.location.add(0.5 + face.modX * 0.6, 0.5 + face.modY * 0.6, 0.5 + face.modZ * 0.6)
                        player.world.spawnParticle(Particle.WAX_ON, dropLoc, 4, 0.15, 0.15, 0.15, 0.02)
                        if (block.blockType in setOf(BlockType.SAND, BlockType.RED_SAND, BlockType.GRAVEL, Blocks.BLACK_SAND.get()) && Random.nextFloat() < 0.25f) {
                            val reward = if (Random.nextFloat() < 0.2f) TOPAZ.get().createItemStack() else THROWING_PEBBLE.get().createItemStack()
                            player.world.dropItemNaturally(dropLoc, reward)
                            player.playSound(dropLoc, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5f, 1.5f)
                            return true
                        }
                        return false
                    }
                }
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/brush", 0xFFB703, "item/handheld")
        }
    }

    val ADVENTURER_SATCHEL = NovaShowcase.item("adventurer_satchel") {
        maxStackSize(1)
        lore(
            loreLine("Large Bundle pouch (4 stacks / 256 capacity)", NamedTextColor.DARK_AQUA),
            loreLine("Scaled durability fullness bar & item preview")
        )
        behaviors(Bundle(capacity = 256, useDurabilityBar = true))
        modelDefinition {
            model = bundleModel(
                closed = tintedVanillaModel("minecraft:item/bundle", 0x2A9D8F),
                openBack = tintedVanillaModel("minecraft:item/bundle_open_back", 0x2A9D8F),
                openFront = tintedVanillaModel("minecraft:item/bundle_open_front", 0x2A9D8F)
            )
        }
    }

    val SKY_THRUSTER = NovaShowcase.item("sky_thruster") {
        maxStackSize(1)
        lore(
            loreLine("Reusable Elytra Booster (Flight 3)", NamedTextColor.AQUA),
            loreLine("3s cooldown | 1 durability per boost")
        )
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = registryEntrySetOf(TOPAZ)),
            Cooldown(cooldown = 60),
            ElytraBooster(
                flightDuration = 3,
                consume = false,
                durabilityDamage = 1,
                breakLeads = true
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/firework_rocket", 0x38BDF8)
        }
    }

    val GROWTH_WAND = NovaShowcase.item("growth_wand") {
        maxStackSize(1)
        lore(
            loreLine("Reusable 3x3 Bone Meal Wand (2x passes)", NamedTextColor.GREEN),
            loreLine("1 durability per fertilize")
        )
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = registryEntrySetOf(TOPAZ)),
            Fertilizing(consume = false, durabilityDamage = 1, radius = 1, passes = 2)
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/bone_meal", 0x22C55E)
        }
    }

    val EMBER_STRIKER = NovaShowcase.item("ember_striker") {
        maxStackSize(1)
        lore(loreLine("Lights fires, campfires, candles, TNT & creepers", NamedTextColor.GOLD))
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 10, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Igniting
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/flint_and_steel", 0xFF6B35)
        }
    }

    val STORM_HORN = NovaShowcase.item("storm_horn") {
        maxStackSize(1)
        lore(
            loreLine("4s cooldown | 1 durability per blow", NamedTextColor.AQUA)
        )
        behaviors(
            Damageable(maxDurability = 64, repairIngredient = registryEntrySetOf(TOPAZ)),
            Instrument(
                sound = Key.key("minecraft", "item.goat_horn.sound.2"),
                useDuration = 80,
                range = 256.0f,
                durabilityDamage = 1,
                description = Component.text("Call of the Storm", NamedTextColor.AQUA),
                logic = object : InstrumentLogic {
                    override fun onPlay(player: Player, instrument: ItemStack, hand: EquipmentSlot) {
                        player.world.spawnParticle(Particle.ELECTRIC_SPARK, player.location.add(0.0, 1.5, 0.0), 20, 0.5, 0.5, 0.5, 0.1)
                        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 100, 0))
                    }
                }
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/goat_horn", 0x60A5FA)
        }
    }

    val GOLDEN_DISC = NovaShowcase.item("golden_disc") {
        maxStackSize(1)
        lore(loreLine("Custom Jukebox Music Disc (Pigstep)", NamedTextColor.GOLD))
        behaviors(
            JukeboxPlayable(song = JukeboxSongEntries.PIGSTEP)
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/music_disc_pigstep", 0xFACC15)
        }
    }

    val TITAN_MACE = NovaShowcase.item("titan_mace") {
        maxStackSize(1)
        lore(
            loreLine("Heavy Mace | +6 dmg/block | 5-block AoE knockback", NamedTextColor.LIGHT_PURPLE),
            loreLine("Heavy smash triggers at 4+ blocks fallen")
        )
        behaviors(
            Weapon(attackDamage = 7.0, attackSpeed = 0.6),
            Damageable(maxDurability = 600, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 15, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Mace(
                smashFallThreshold = 1.5,
                heavySmashThreshold = 4.0,
                firstStageDamagePerBlock = 6.0,
                knockbackRadius = 5.0,
                knockbackPower = 1.0
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/mace", 0xC084FC, "item/handheld_mace")
        }
    }

    val TOPAZ_SHEARS = NovaShowcase.item("topaz_shears") {
        maxStackSize(1)
        lore(loreLine("Durable shears for mobs, pumpkins, hives & vines", NamedTextColor.GOLD))
        behaviors(
            Damageable(maxDurability = 500, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Shearing
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/shears", 0xF59E0B)
        }
    }

    val TOPAZ_SPEAR = NovaShowcase.item("topaz_spear") {
        maxStackSize(1)
        lore(
            loreLine("Extended 5.5-block reach | 1.5x charge damage", NamedTextColor.GOLD),
            loreLine("Fast 12-tick stab & kinetic jousting")
        )
        behaviors(
            Weapon(attackDamage = 7.0, attackSpeed = 1.1),
            Damageable(maxDurability = 600, repairIngredient = registryEntrySetOf(TOPAZ)),
            Enchantable(enchantmentValue = 15, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Spear(
                damageMultiplier = 1.5f,
                maxReach = 5.5f,
                maxCreativeReach = 7.5f,
                swingDuration = 12
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/diamond_spear", 0xF59E0B, "item/handheld")
        }
    }

    val EAGLE_SPYGLASS = NovaShowcase.item("eagle_spyglass") {
        maxStackSize(1)
        lore(
            loreLine("15x Ultra-Zoom Spyglass", NamedTextColor.GREEN),
            loreLine("Custom emerald rangefinder scope overlay")
        )
        behaviors(
            Spyglass(
                useDuration = 1200,
                zoom = 15.0f,
                overlay = Key.key("novashowcase", "misc/eagle_scope")
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/spyglass", 0x34D399)
        }
    }

    val WARP_SMOOTHIE = NovaShowcase.item("warp_smoothie") {
        maxStackSize(16)
        lore(
            loreLine("Fast drink | Speed II + Jump II + Random Teleport", NamedTextColor.LIGHT_PURPLE)
        )
        behaviors(
            Consumable(
                nutrition = 6,
                saturation = 6.0f,
                canAlwaysEat = true,
                consumeTime = 20,
                animation = ItemUseAnimation.DRINK,
                sound = Key.key("minecraft", "entity.generic.drink"),
                consumeEffects = listOf(
                    ApplyStatusEffects(
                        listOf(
                            Effect(MobEffectEntries.SPEED, duration = 300, amplifier = 1),
                            Effect(MobEffectEntries.JUMP_BOOST, duration = 300, amplifier = 1)
                        )
                    ),
                    TeleportRandomly(diameter = 12f),
                    PlaySound(Key.key("minecraft", "entity.enderman.teleport"))
                )
            )
        )
        modelDefinition {
            model = tintedVanillaModel("minecraft:item/honey_bottle", 0xE879F9)
        }
    }

}