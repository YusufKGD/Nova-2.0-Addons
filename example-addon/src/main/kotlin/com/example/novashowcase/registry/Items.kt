package com.example.novashowcase.registry

import com.example.novashowcase.NovaShowcase
import com.example.novashowcase.behavior.EchoRodLogic
import com.example.novashowcase.behavior.EmeraldHammerBehavior
import com.example.novashowcase.behavior.ResonatingMaceLogic
import com.example.novashowcase.behavior.VoidTotemLogic
import com.example.novashowcase.behavior.WitheredBoneMealLogic
import com.example.novashowcase.behavior.WoodenElytraLogic
import io.papermc.paper.registry.keys.SoundEventKeys
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.block.BlockType
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ItemType
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.joml.Vector3f
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.registry.RegistryEntry
import xyz.xenondevs.nova.registry.entries.ItemTypeEntries
import xyz.xenondevs.nova.registry.entries.MobEffectEntries
import xyz.xenondevs.nova.registry.registryEntrySetOf
import xyz.xenondevs.nova.registry.tags.EnchantmentTags
import xyz.xenondevs.nova.registry.tags.ItemTypeTags
import xyz.xenondevs.nova.resources.ResourcePath
import xyz.xenondevs.nova.resources.ResourceType
import xyz.xenondevs.nova.resources.builder.data.TintSource
import xyz.xenondevs.nova.resources.builder.layout.item.ConditionItemModelProperty
import xyz.xenondevs.nova.resources.builder.layout.item.ItemModelCreationScope
import xyz.xenondevs.nova.resources.builder.layout.item.ItemModelSelectorScope
import xyz.xenondevs.nova.resources.builder.model.Model
import xyz.xenondevs.nova.resources.builder.model.ModelBuilder
import xyz.xenondevs.nova.world.block.blockType
import xyz.xenondevs.nova.world.entity.projectile.ProjectileDisplay
import xyz.xenondevs.nova.world.entity.projectile.ProjectileSound
import xyz.xenondevs.nova.world.entity.projectile.ProjectileSounds
import xyz.xenondevs.nova.world.entity.projectile.ProjectileTrail
import xyz.xenondevs.nova.world.entity.projectile.ProjectileType
import xyz.xenondevs.nova.world.item.behavior.Boat
import xyz.xenondevs.nova.world.item.behavior.Brush
import xyz.xenondevs.nova.world.item.behavior.BrushLogic
import xyz.xenondevs.nova.world.item.behavior.Bundle
import xyz.xenondevs.nova.world.item.behavior.ChestBoat
import xyz.xenondevs.nova.world.item.behavior.Consumable
import xyz.xenondevs.nova.world.item.behavior.Consumable.ConsumeEffect.ApplyStatusEffects
import xyz.xenondevs.nova.world.item.behavior.Consumable.ConsumeEffect.ApplyStatusEffects.Effect
import xyz.xenondevs.nova.world.item.behavior.Cooldown
import xyz.xenondevs.nova.world.item.behavior.Damageable
import xyz.xenondevs.nova.world.item.behavior.DeathProtection
import xyz.xenondevs.nova.world.item.behavior.ElytraBooster
import xyz.xenondevs.nova.world.item.behavior.Enchantable
import xyz.xenondevs.nova.world.item.behavior.Equippable
import xyz.xenondevs.nova.world.item.behavior.Extinguishing
import xyz.xenondevs.nova.world.item.behavior.Fertilizing
import xyz.xenondevs.nova.world.item.behavior.FishingRod
import xyz.xenondevs.nova.world.item.behavior.Flattening
import xyz.xenondevs.nova.world.item.behavior.Fuel
import xyz.xenondevs.nova.world.item.behavior.Glider
import xyz.xenondevs.nova.world.item.behavior.Igniting
import xyz.xenondevs.nova.world.item.behavior.Instrument
import xyz.xenondevs.nova.world.item.behavior.InstrumentLogic
import xyz.xenondevs.nova.world.item.behavior.JukeboxPlayable
import xyz.xenondevs.nova.world.item.behavior.Mace
import xyz.xenondevs.nova.world.item.behavior.PlaceOnLiquid
import xyz.xenondevs.nova.world.item.behavior.Shearing
import xyz.xenondevs.nova.world.item.behavior.Spear
import xyz.xenondevs.nova.world.item.behavior.Spyglass
import xyz.xenondevs.nova.world.item.behavior.Stripping
import xyz.xenondevs.nova.world.item.behavior.ThrowableProjectile
import xyz.xenondevs.nova.world.item.behavior.Tilling
import xyz.xenondevs.nova.world.item.behavior.Tool
import xyz.xenondevs.nova.world.item.behavior.Trident
import xyz.xenondevs.nova.world.item.behavior.Weapon
import xyz.xenondevs.nova.world.item.tool.VanillaToolCategories
import xyz.xenondevs.nova.world.item.tool.VanillaToolTiers
import java.awt.Color
import kotlin.random.Random

@Init(stage = InitStage.PRE_PACK)
object Items {
    
    private fun loreLine(text: String, color: NamedTextColor = NamedTextColor.GRAY): Component =
        Component.text(text, color).decoration(TextDecoration.ITALIC, false)
    
    private fun handheldModel(texture: String, parent: String = "item/handheld"): ModelBuilder =
        ModelBuilder(
            Model(
                parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                textures = mapOf("layer0" to Model.Texture(texture))
            )
        )
    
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
    
    // =========================================================================
    // 1. COMPLETE MAPLE WOOD SET ITEMS (ALL 20 Pieces + Leaf Litter, Fuel & Tags!)
    // =========================================================================
    
    val MAPLE_LOG = NovaShowcase.item(Blocks.MAPLE_LOG) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.LOGS, ItemTypeTags.LOGS_THAT_BURN)
    }
    
    val MAPLE_WOOD = NovaShowcase.item(Blocks.MAPLE_WOOD) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.LOGS, ItemTypeTags.LOGS_THAT_BURN)
    }
    
    val STRIPPED_MAPLE_LOG = NovaShowcase.item(Blocks.STRIPPED_MAPLE_LOG) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.LOGS, ItemTypeTags.LOGS_THAT_BURN)
    }
    
    val STRIPPED_MAPLE_WOOD = NovaShowcase.item(Blocks.STRIPPED_MAPLE_WOOD) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.LOGS, ItemTypeTags.LOGS_THAT_BURN)
    }
    
    val MAPLE_PLANKS = NovaShowcase.item(Blocks.MAPLE_PLANKS) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.PLANKS)
    }
    
    val MAPLE_STAIRS = NovaShowcase.item(Blocks.MAPLE_STAIRS) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.WOODEN_STAIRS, ItemTypeTags.STAIRS)
        modelDefinition {
            model = buildModel { createStairsModel("block/maple_planks") }
        }
    }
    
    val MAPLE_SLAB = NovaShowcase.item(Blocks.MAPLE_SLAB) {
        behaviors(Fuel(burnTime = 150))
        tags(ItemTypeTags.WOODEN_SLABS, ItemTypeTags.SLABS)
    }
    
    val MAPLE_FENCE = NovaShowcase.item(Blocks.MAPLE_FENCE) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.WOODEN_FENCES, ItemTypeTags.FENCES)
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "block/fence_inventory"),
                        textures = mapOf("texture" to Model.Texture("novashowcase:block/maple_planks"))
                    )
                )
            }
        }
    }
    
    val MAPLE_FENCE_GATE = NovaShowcase.item(Blocks.MAPLE_FENCE_GATE) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.FENCE_GATES)
    }
    
    val MAPLE_DOOR = NovaShowcase.item(Blocks.MAPLE_DOOR) {
        behaviors(Fuel(burnTime = 200))
        tags(ItemTypeTags.WOODEN_DOORS, ItemTypeTags.DOORS)
        modelDefinition {
            model = buildModel { createLayeredModel("item/maple_door") }
        }
    }
    
    val MAPLE_TRAPDOOR = NovaShowcase.item(Blocks.MAPLE_TRAPDOOR) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.WOODEN_TRAPDOORS, ItemTypeTags.TRAPDOORS)
    }
    
    val MAPLE_PRESSURE_PLATE = NovaShowcase.item(Blocks.MAPLE_PRESSURE_PLATE) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.WOODEN_PRESSURE_PLATES)
    }
    
    val MAPLE_BUTTON = NovaShowcase.item(Blocks.MAPLE_BUTTON) {
        behaviors(Fuel(burnTime = 100))
        tags(ItemTypeTags.WOODEN_BUTTONS, ItemTypeTags.BUTTONS)
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "block/button_inventory"),
                        textures = mapOf("texture" to Model.Texture("novashowcase:block/maple_planks"))
                    )
                )
            }
        }
    }
    
    val MAPLE_SHELF = NovaShowcase.item(Blocks.MAPLE_SHELF) {
        behaviors(Fuel(burnTime = 300))
        tags(ItemTypeTags.WOODEN_SHELVES)
        modelDefinition {
            model = buildModel { getModel("novashowcase:block/maple_shelf_inventory") }
        }
    }
    
    val MAPLE_SIGN = NovaShowcase.item(Blocks.MAPLE_SIGN) {
        maxStackSize(16)
        behaviors(Fuel(burnTime = 200))
        tags(ItemTypeTags.SIGNS)
        modelDefinition {
            model = buildModel { createLayeredModel("item/maple_sign") }
        }
    }
    
    val MAPLE_HANGING_SIGN = NovaShowcase.item(Blocks.MAPLE_HANGING_SIGN) {
        maxStackSize(16)
        behaviors(Fuel(burnTime = 200))
        tags(ItemTypeTags.HANGING_SIGNS)
        modelDefinition {
            model = buildModel { createLayeredModel("item/maple_hanging_sign") }
        }
    }
    
    val MAPLE_BOAT = NovaShowcase.item("maple_boat") {
        maxStackSize(1)
        behaviors(
            Boat(texture = Key.key("novashowcase", "entity/boat/maple")),
            Fuel(burnTime = 1200)
        )
        modelDefinition {
            model = buildModel { createLayeredModel("item/maple_boat") }
        }
    }
    
    val MAPLE_CHEST_BOAT = NovaShowcase.item("maple_chest_boat") {
        maxStackSize(1)
        behaviors(
            ChestBoat(texture = Key.key("novashowcase", "entity/chest_boat/maple")),
            Fuel(burnTime = 1200)
        )
        modelDefinition {
            model = buildModel { createLayeredModel("item/maple_chest_boat") }
        }
    }
    
    val MAPLE_LEAVES = NovaShowcase.item(Blocks.MAPLE_LEAVES) {
        tags(ItemTypeTags.LEAVES)
    }
    
    val MAPLE_SAPLING: RegistryEntry.Paper<ItemType> = NovaShowcase.item(Blocks.MAPLE_SAPLING) {
        behaviors(Fuel(burnTime = 100))
        tags(ItemTypeTags.SAPLINGS)
        modelDefinition {
            model = buildModel { createLayeredModel("block/maple_sapling") }
        }
    }
    
    val MAPLE_LEAF_LITTER = NovaShowcase.item(Blocks.MAPLE_LEAF_LITTER) {
        behaviors(Fuel(burnTime = 100))
        modelDefinition {
            model = buildModel { createLayeredModel("block/maple_leaf_litter") }
        }
    }
    
    // =========================================================================
    // 2. GEOLOGY, CRYSTALS, WALLS, SPREADING SOIL & WITHERED BONE BLOCK ITEMS
    // =========================================================================
    
    val BLACK_SAND = NovaShowcase.item(Blocks.BLACK_SAND) {
        tags(ItemTypeTags.SAND)
    }
    
    val BLACK_SANDSTONE = NovaShowcase.registerItem(Blocks.BLACK_SANDSTONE)
    
    val BLACK_SANDSTONE_WALL = NovaShowcase.item(Blocks.BLACK_SANDSTONE_WALL) {
        tags(ItemTypeTags.WALLS)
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
    
    val ORIGIN_GRASS_BLOCK = NovaShowcase.registerItem(Blocks.ORIGIN_GRASS_BLOCK)
    
    val ROSE_QUARTZ_CHUNK: RegistryEntry.Paper<ItemType> = NovaShowcase.item("rose_quartz_chunk") {
        modelDefinition {
            model = buildModel { createLayeredModel("item/rose_quartz_chunk") }
        }
    }
    
    val ROSE_QUARTZ_BLOCK = NovaShowcase.registerItem(Blocks.ROSE_QUARTZ_BLOCK)
    
    val SMALL_ROSE_QUARTZ_BUD = NovaShowcase.item(Blocks.SMALL_ROSE_QUARTZ_BUD) {
        modelDefinition { model = buildModel { createLayeredModel("block/small_rose_quartz_bud") } }
    }
    
    val MEDIUM_ROSE_QUARTZ_BUD = NovaShowcase.item(Blocks.MEDIUM_ROSE_QUARTZ_BUD) {
        modelDefinition { model = buildModel { createLayeredModel("block/medium_rose_quartz_bud") } }
    }
    
    val LARGE_ROSE_QUARTZ_BUD = NovaShowcase.item(Blocks.LARGE_ROSE_QUARTZ_BUD) {
        modelDefinition { model = buildModel { createLayeredModel("block/large_rose_quartz_bud") } }
    }
    
    val ROSE_QUARTZ_CLUSTER = NovaShowcase.item(Blocks.ROSE_QUARTZ_CLUSTER) {
        modelDefinition { model = buildModel { createLayeredModel("block/rose_quartz_cluster") } }
    }
    
    val WITHERED_BONE_BLOCK = NovaShowcase.registerItem(Blocks.WITHERED_BONE_BLOCK)
    
    // =========================================================================
    // 3. DIVERSE PLANT, CROP, SEED, FRUIT & FURNITURE ITEMS
    // =========================================================================
    
    val GLOWFLOWER = NovaShowcase.item(Blocks.GLOWFLOWER) {
        tags(ItemTypeTags.FLOWERS)
        modelDefinition { model = buildModel { createLayeredModel("block/glowflower") } }
    }
    
    val TALL_LAVENDER = NovaShowcase.item(Blocks.TALL_LAVENDER) {
        tags(ItemTypeTags.FLOWERS)
        modelDefinition { model = buildModel { createLayeredModel("block/tall_lavender_top") } }
    }
    
    val TINY_CACTUS = NovaShowcase.item(Blocks.TINY_CACTUS) {
        modelDefinition { model = buildModel { createLayeredModel("block/tiny_cactus") } }
    }
    
    val CATTAIL = NovaShowcase.item(Blocks.CATTAIL) {
        modelDefinition { model = buildModel { createLayeredModel("item/cattail") } }
    }
    
    val REED = NovaShowcase.item(Blocks.REED) {
        modelDefinition { model = buildModel { createLayeredModel("item/reed") } }
    }
    
    val WATERGRASS = NovaShowcase.item(Blocks.WATERGRASS) {
        modelDefinition { model = buildModel { createLayeredModel("item/watergrass") } }
    }
    
    val TALL_WATERGRASS = NovaShowcase.item(Blocks.TALL_WATERGRASS) {
        modelDefinition { model = buildModel { createLayeredModel("item/watergrass") } }
    }
    
    val WATERLILY = NovaShowcase.item(Blocks.WATERLILY) {
        behaviors(PlaceOnLiquid(Blocks.WATERLILY, onWater = true, onLava = false))
        modelDefinition { model = buildModel { createLayeredModel("item/waterlily") } }
    }
    
    val SPANISH_MOSS: RegistryEntry.Paper<ItemType> = NovaShowcase.item(Blocks.SPANISH_MOSS) {
        modelDefinition { model = buildModel { createLayeredModel("block/spanish_moss") } }
    }
    
    val BARNACLES = NovaShowcase.item(Blocks.BARNACLES) {
        modelDefinition { model = buildModel { createLayeredModel("item/barnacles") } }
    }
    
    // Flora & Brazilian Delight Crops, Seeds & Consumable Fruits
    val STRAWBERRY: RegistryEntry.Paper<ItemType> = NovaShowcase.item(Blocks.STRAWBERRY_BUSH, "strawberry") {
        behaviors(Consumable(nutrition = 3, saturation = 2.4f))
        modelDefinition { model = buildModel { createLayeredModel("item/strawberry") } }
    }
    
    val PINEAPPLE: RegistryEntry.Paper<ItemType> = NovaShowcase.item(Blocks.PINEAPPLE_CROP, "pineapple") {
        behaviors(Consumable(nutrition = 4, saturation = 3.2f))
        modelDefinition { model = buildModel { createLayeredModel("item/pineapple") } }
    }
    
    val GREEN_GRAPES_SEED: RegistryEntry.Paper<ItemType> = NovaShowcase.item(Blocks.GREEN_GRAPES_CROP, "green_grapes_seed") {
        modelDefinition { model = buildModel { createLayeredModel("item/green_grapes_seed") } }
    }
    
    val GREEN_GRAPES: RegistryEntry.Paper<ItemType> = NovaShowcase.item("green_grapes") {
        behaviors(Consumable(nutrition = 3, saturation = 2.0f, consumeTime = 16))
        modelDefinition { model = buildModel { createLayeredModel("item/green_grapes") } }
    }
    
    val COFFEE_SEEDS: RegistryEntry.Paper<ItemType> = NovaShowcase.item(Blocks.COFFEE_CROP, "coffee_seeds") {
        modelDefinition { model = buildModel { createLayeredModel("item/coffee_seeds") } }
    }
    
    val COFFEE_BERRIES: RegistryEntry.Paper<ItemType> = NovaShowcase.item("coffee_berries") {
        behaviors(Consumable(nutrition = 2, saturation = 1.2f, consumeTime = 16))
        modelDefinition { model = buildModel { createLayeredModel("item/coffee_berries") } }
    }
    
    val COFFEE_BEANS: RegistryEntry.Paper<ItemType> = NovaShowcase.item("coffee_beans") {
        lore(loreLine("Roasted caffeine beans | Speed I (10s)", NamedTextColor.GOLD))
        behaviors(
            Consumable(
                nutrition = 2,
                saturation = 2.0f,
                canAlwaysEat = true,
                consumeTime = 16,
                consumeEffects = listOf(
                    ApplyStatusEffects(listOf(Effect(MobEffectEntries.SPEED, duration = 200, amplifier = 0)))
                )
            )
        )
        modelDefinition { model = buildModel { createLayeredModel("item/coffee_beans") } }
    }
    
    val GUARANA_SEEDS: RegistryEntry.Paper<ItemType> = NovaShowcase.item(Blocks.GUARANA_CROP, "guarana_seeds") {
        modelDefinition { model = buildModel { createLayeredModel("item/guarana_seeds") } }
    }
    
    val GUARANA_FRUIT: RegistryEntry.Paper<ItemType> = NovaShowcase.item("guarana_fruit") {
        lore(loreLine("Natural Amazonian boost | Speed II + Haste I (12s)", NamedTextColor.RED))
        behaviors(
            Consumable(
                nutrition = 3,
                saturation = 2.6f,
                canAlwaysEat = true,
                consumeTime = 20,
                consumeEffects = listOf(
                    ApplyStatusEffects(
                        listOf(
                            Effect(MobEffectEntries.SPEED, duration = 240, amplifier = 1),
                            Effect(MobEffectEntries.HASTE, duration = 240, amplifier = 0)
                        )
                    )
                )
            )
        )
        modelDefinition { model = buildModel { createLayeredModel("item/guarana_fruit") } }
    }
    
    val WOODEN_CHAIR = NovaShowcase.item(Blocks.WOODEN_CHAIR) {
        behaviors(Fuel(burnTime = 300))
        modelDefinition { model = buildModel { getModel("novashowcase:block/wooden_chair") } }
    }
    
    val COZY_SOFA = NovaShowcase.item(Blocks.COZY_SOFA) {
        behaviors(Fuel(burnTime = 300))
        modelDefinition { model = buildModel { getModel("novashowcase:block/sofa") } }
    }
    
    // Macaw's Paths — 4 Tasteful Stepping Stone & Pathway Items
    val ANDESITE_CLOVER_PAVING = NovaShowcase.item(Blocks.ANDESITE_CLOVER_PAVING) {
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "novashowcase", "block/path_clover"),
                        textures = mapOf("0" to Model.Texture("novashowcase:block/andesite_clover_paving"))
                    )
                )
            }
        }
    }
    
    val MOSSY_CLOVER_PAVING = NovaShowcase.item(Blocks.MOSSY_CLOVER_PAVING) {
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "novashowcase", "block/path_clover"),
                        textures = mapOf("0" to Model.Texture("novashowcase:block/mossy_cobblestone_clover_paving"))
                    )
                )
            }
        }
    }
    
    val OAK_WOODEN_PATH = NovaShowcase.item(Blocks.OAK_WOODEN_PATH) {
        behaviors(Fuel(burnTime = 150))
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "novashowcase", "block/path_wooden"),
                        textures = mapOf("0" to Model.Texture("novashowcase:block/oak_planks_path"))
                    )
                )
            }
        }
    }
    
    val BRICK_BASKET_WEAVE_PAVING = NovaShowcase.item(Blocks.BRICK_BASKET_WEAVE_PAVING) {
        modelDefinition {
            model = buildModel {
                ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "novashowcase", "block/path_basket_weave"),
                        textures = mapOf("0" to Model.Texture("novashowcase:block/brick_basket_weave_paving"))
                    )
                )
            }
        }
    }
    
    // =========================================================================
    // 4. COMPLETE EMERALD ARMOR, TOOLS & WEAPONS (More Tools and Armor + MC 26.3 Spear!)
    //    Stats: ToolMaterial EMERALD (durability 375, speed 6.5, enchant 14, repair: emerald)
    //           ArmorMaterial EMERALD (defense 3/6/5/2, durability 231/336/315/273, enchant 14)
    // =========================================================================
    
    private val EMERALD_REPAIR = registryEntrySetOf(ItemTypeEntries.EMERALD)
    
    val EMERALD_HELMET = NovaShowcase.item("emerald_helmet") {
        maxStackSize(1)
        tags(ItemTypeTags.HEAD_ARMOR)
        behaviors(
            Equippable(
                equipment = Equipments.EMERALD,
                slot = EquipmentSlot.HEAD,
                armor = 3.0,
                equipSound = SoundEventKeys.ITEM_ARMOR_EQUIP_DIAMOND.key()
            ),
            Damageable(maxDurability = 231, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { createLayeredModel("item/emerald_helmet") } }
    }
    
    val EMERALD_CHESTPLATE = NovaShowcase.item("emerald_chestplate") {
        maxStackSize(1)
        tags(ItemTypeTags.CHEST_ARMOR)
        behaviors(
            Equippable(
                equipment = Equipments.EMERALD,
                slot = EquipmentSlot.CHEST,
                armor = 6.0,
                equipSound = SoundEventKeys.ITEM_ARMOR_EQUIP_DIAMOND.key()
            ),
            Damageable(maxDurability = 336, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { createLayeredModel("item/emerald_chestplate") } }
    }
    
    val EMERALD_LEGGINGS = NovaShowcase.item("emerald_leggings") {
        maxStackSize(1)
        tags(ItemTypeTags.LEG_ARMOR)
        behaviors(
            Equippable(
                equipment = Equipments.EMERALD,
                slot = EquipmentSlot.LEGS,
                armor = 5.0,
                equipSound = SoundEventKeys.ITEM_ARMOR_EQUIP_DIAMOND.key()
            ),
            Damageable(maxDurability = 315, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { createLayeredModel("item/emerald_leggings") } }
    }
    
    val EMERALD_BOOTS = NovaShowcase.item("emerald_boots") {
        maxStackSize(1)
        tags(ItemTypeTags.FOOT_ARMOR)
        behaviors(
            Equippable(
                equipment = Equipments.EMERALD,
                slot = EquipmentSlot.FEET,
                armor = 2.0,
                equipSound = SoundEventKeys.ITEM_ARMOR_EQUIP_DIAMOND.key()
            ),
            Damageable(maxDurability = 273, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { createLayeredModel("item/emerald_boots") } }
    }
    
    val EMERALD_SWORD = NovaShowcase.item("emerald_sword") {
        maxStackSize(1)
        tags(ItemTypeTags.SWORDS)
        behaviors(
            Weapon(attackDamage = 6.5, attackSpeed = 1.6, canSweepAttack = true),
            Tool(toolTier = VanillaToolTiers.IRON, toolCategories = setOf(VanillaToolCategories.SWORD), breakSpeed = 6.5f),
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_sword") } }
    }
    
    val EMERALD_PICKAXE = NovaShowcase.item("emerald_pickaxe") {
        maxStackSize(1)
        tags(ItemTypeTags.PICKAXES)
        behaviors(
            Weapon(attackDamage = 4.5, attackSpeed = 1.2),
            Tool(toolTier = VanillaToolTiers.IRON, toolCategories = setOf(VanillaToolCategories.PICKAXE), breakSpeed = 6.5f),
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_pickaxe") } }
    }
    
    val EMERALD_AXE = NovaShowcase.item("emerald_axe") {
        maxStackSize(1)
        tags(ItemTypeTags.AXES)
        behaviors(
            Weapon(attackDamage = 9.0, attackSpeed = 0.95),
            Tool(toolTier = VanillaToolTiers.IRON, toolCategories = setOf(VanillaToolCategories.AXE), breakSpeed = 6.5f),
            Stripping,
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_axe") } }
    }
    
    val EMERALD_SHOVEL = NovaShowcase.item("emerald_shovel") {
        maxStackSize(1)
        tags(ItemTypeTags.SHOVELS)
        behaviors(
            Weapon(attackDamage = 5.0, attackSpeed = 1.0),
            Tool(toolTier = VanillaToolTiers.IRON, toolCategories = setOf(VanillaToolCategories.SHOVEL), breakSpeed = 6.5f),
            Flattening,
            Extinguishing,
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_shovel") } }
    }
    
    val EMERALD_HOE = NovaShowcase.item("emerald_hoe") {
        maxStackSize(1)
        tags(ItemTypeTags.HOES)
        behaviors(
            Weapon(attackDamage = 1.0, attackSpeed = 3.0),
            Tool(toolTier = VanillaToolTiers.IRON, toolCategories = setOf(VanillaToolCategories.HOE), breakSpeed = 6.5f),
            Tilling,
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_hoe") } }
    }
    
    val EMERALD_HAMMER = NovaShowcase.item("emerald_hammer") {
        maxStackSize(1)
        tags(ItemTypeTags.PICKAXES)
        lore(
            loreLine("Mines a 3x3 area of stone & ores", NamedTextColor.GREEN),
            loreLine("Hold Shift to mine a single block")
        )
        behaviors(
            Weapon(attackDamage = 8.5, attackSpeed = 0.85),
            Tool(toolTier = VanillaToolTiers.IRON, toolCategories = setOf(VanillaToolCategories.PICKAXE), breakSpeed = 5.0f),
            EmeraldHammerBehavior,
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_hammer") } }
    }
    
    val EMERALD_PAXEL = NovaShowcase.item("emerald_paxel") {
        maxStackSize(1)
        tags(ItemTypeTags.PICKAXES, ItemTypeTags.AXES, ItemTypeTags.SHOVELS, ItemTypeTags.HOES)
        lore(loreLine("All-in-One Pickaxe, Axe, Shovel & Hoe", NamedTextColor.GREEN))
        behaviors(
            Weapon(attackDamage = 7.5, attackSpeed = 1.0),
            Tool(
                toolTier = VanillaToolTiers.IRON,
                toolCategories = setOf(
                    VanillaToolCategories.PICKAXE,
                    VanillaToolCategories.AXE,
                    VanillaToolCategories.SHOVEL,
                    VanillaToolCategories.HOE
                ),
                breakSpeed = 7.0f
            ),
            Stripping,
            Flattening,
            Tilling,
            Extinguishing,
            Damageable(maxDurability = 750, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE)
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_paxel") } }
    }
    
    val EMERALD_SPEAR = NovaShowcase.item("emerald_spear") {
        maxStackSize(1)
        lore(
            loreLine("MC 26.3 Kinetic Spear | 5.0-block reach", NamedTextColor.GREEN),
            loreLine("Charge at full walk speed for 1.35x piercing damage")
        )
        behaviors(
            Weapon(attackDamage = 6.0, attackSpeed = 1.15),
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Spear(
                damageMultiplier = 1.35f,
                maxReach = 5.0f,
                maxCreativeReach = 7.0f,
                swingDuration = 13
            )
        )
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/emerald_spear") } }
    }
    
    val EMERALD_SHEARS = NovaShowcase.item("emerald_shears") {
        maxStackSize(1)
        lore(loreLine("Durable emerald shears for sheep, hives, pumpkins & vines", NamedTextColor.GREEN))
        behaviors(
            Damageable(maxDurability = 375, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 14, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Shearing
        )
        modelDefinition { model = tintedVanillaModel("minecraft:item/shears", 0x10B981) }
    }
    
    // =========================================================================
    // 5. MOD FLAGSHIP SPECIALTY ITEMS
    //    (Void Totem, Resonating Mace, Stormseeker Trident, Ender Bundle,
    //     Ancient Ruins Music Disc, Echo Rod, Withered Bone Meal)
    // =========================================================================
    
    // Void Totem (voidtotem): rescues from the Void (even from inventory!) + normal lethal protection
    val TOTEM_OF_VOID_UNDYING = NovaShowcase.item("totem_of_void_undying") {
        maxStackSize(1)
        lore(
            loreLine("Saves you from falling into the Void", NamedTextColor.LIGHT_PURPLE),
            loreLine("Triggers from hand or inventory | Grants Slow Falling")
        )
        behaviors(
            DeathProtection(
                consume = true,
                protectFromVoid = true,
                allowFromInventory = true,
                voidTeleportOffset = 64.0,
                logic = VoidTotemLogic
            )
        )
        modelDefinition { model = buildModel { createLayeredModel("item/totem_of_void_undying") } }
    }
    
    // Elemental Maces: Resonating Rod + Resonating Mace (Warden Sonic Boom smash!)
    val RESONATING_ROD = NovaShowcase.item("resonating_rod") {
        lore(loreLine("Sculk-infused conduit for forging the Resonating Mace", NamedTextColor.DARK_AQUA))
        modelDefinition { model = buildModel { handheldModel("novashowcase:item/resonating_rod") } }
    }
    
    val RESONATING_MACE = NovaShowcase.item("resonating_mace") {
        maxStackSize(1)
        lore(
            loreLine("Unleashes a Sonic Boom shockwave on smash", NamedTextColor.DARK_AQUA),
            loreLine("4-block AoE sonic damage + Blindness")
        )
        behaviors(
            Weapon(attackDamage = 7.0, attackSpeed = 0.6),
            Damageable(maxDurability = 500, repairIngredient = registryEntrySetOf(ItemTypeEntries.ECHO_SHARD)),
            Enchantable(enchantmentValue = 15, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Mace(
                smashFallThreshold = 1.5,
                heavySmashThreshold = 5.0,
                firstStageDamagePerBlock = 4.5,
                knockbackRadius = 4.0,
                knockbackPower = 0.8,
                logic = ResonatingMaceLogic
            )
        )
        modelDefinition {
            model = buildModel { handheldModel("novashowcase:item/resonating_mace", "item/handheld_mace") }
        }
    }
    
    // Tridents N' Stuff: Stormseeker (3-state 3D Trident + lightning strike on distant targets!)
    val STORMSEEKER = NovaShowcase.item("stormseeker") {
        maxStackSize(1)
        lore(
            loreLine("Crackling storm trident | 3D thrown display", NamedTextColor.AQUA),
            loreLine("Calls down lightning on distant hits (10+ blocks)")
        )
        behaviors(
            Weapon(attackDamage = 9.0, attackSpeed = 1.1),
            Damageable(maxDurability = 400, repairIngredient = registryEntrySetOf(ItemTypeEntries.NETHERITE_INGOT)),
            Enchantable(enchantmentValue = 15, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Trident {
                display = ProjectileDisplay.trident(scale = Vector3f(2.0f, 2.0f, 2.0f))
                sounds = ProjectileSounds(
                    returnSound = ProjectileSound("minecraft:item.trident.return")
                )
                trail = ProjectileTrail(
                    particle = Particle.ELECTRIC_SPARK,
                    count = 2,
                    intervalTicks = 1
                )
                events {
                    onHitEntity { custom, target, _ ->
                        val world = target.world
                        world.spawnParticle(
                            Particle.ELECTRIC_SPARK,
                            target.location.add(0.0, 1.0, 0.0),
                            16, 0.35, 0.45, 0.35, 0.08
                        )
                        val shooter = custom.entity.shooter as? LivingEntity
                        val distSq = shooter?.location?.takeIf { it.world == world }?.distanceSquared(target.location) ?: 0.0
                        if (distSq >= 100.0 || world.isThundering) {
                            world.strikeLightning(target.location)
                        }
                    }
                    onReturn { custom ->
                        custom.entity.world.spawnParticle(
                            Particle.ELECTRIC_SPARK,
                            custom.entity.location,
                            10, 0.2, 0.2, 0.2, 0.1
                        )
                    }
                }
            }
        )
        modelDefinition {
            model = tridentModel(
                inventoryModel = { createLayeredModel("item/stormseeker") },
                inHandModel = { getModel("novashowcase:item/stormseeker_in_hand") },
                throwingModel = { getModel("novashowcase:item/stormseeker_throwing") }
            )
        }
    }
    
    // Ender Bundles: Ender Bundle (native 4x3 Bundle UI, scroll selection, fullness bar)
    val ENDER_BUNDLE = NovaShowcase.item("ender_bundle") {
        maxStackSize(1)
        lore(loreLine("Void-woven bundle pouch (64 weight capacity)", NamedTextColor.DARK_PURPLE))
        behaviors(Bundle(capacity = 64, useDurabilityBar = false))
        modelDefinition {
            model = bundleModel(
                closed = buildModel { createLayeredModel("item/ender_bundle") },
                openBack = tintedVanillaModel("minecraft:item/bundle_open_back", 0x6D28D9),
                openFront = tintedVanillaModel("minecraft:item/bundle_open_front", 0x6D28D9)
            )
        }
    }
    
    // More Discs: Music Disc - Ancient Ruins (real custom .ogg playable in vanilla Jukeboxes!)
    val MUSIC_DISC_ANCIENT_RUINS = NovaShowcase.item("music_disc_ancient_ruins") {
        maxStackSize(1)
        behaviors(JukeboxPlayable(song = JukeboxSongs.ANCIENT_RUINS))
        modelDefinition {
            model = buildModel { createLayeredModel("item/music_disc_ancient_ruins") }
        }
    }
    
    // Echo Rod: Auto-reels & auto-recasts hands-free whenever a fish bites!
    val ECHO_ROD = NovaShowcase.item("echo_rod") {
        maxStackSize(1)
        lore(
            loreLine("Sculk-attuned rod | Automatically reels & re-casts on bite", NamedTextColor.DARK_AQUA),
            loreLine("Inherent Luck +1 | Faster bite speed")
        )
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = registryEntrySetOf(ItemTypeEntries.ECHO_SHARD)),
            Enchantable(enchantmentValue = 15, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            FishingRod(
                luckBonus = 1,
                lureSpeedBonus = 20,
                logic = EchoRodLogic
            )
        )
        modelDefinition {
            model = fishingRodModel(
                uncastModel = { handheldModel("novashowcase:item/echo_rod", "item/handheld_rod") },
                castModel = { handheldModel("novashowcase:item/echo_rod_cast", "item/handheld_rod") }
            )
        }
    }
    
    // Withered Bone Meal: reverses crop growth, withers saplings/grass/flowers/live coral
    val WITHERED_BONE = NovaShowcase.item("withered_bone") {
        modelDefinition { model = buildModel { createLayeredModel("item/withered_bone") } }
    }
    
    val WITHERED_BONE_MEAL = NovaShowcase.item("withered_bone_meal") {
        lore(
            loreLine("Reverses growth on vanilla & custom crops", NamedTextColor.DARK_GRAY),
            loreLine("Withers saplings, grass, flowers & live coral")
        )
        behaviors(
            Fertilizing(
                consume = true,
                overrideVanilla = true,
                logic = WitheredBoneMealLogic
            )
        )
        modelDefinition { model = buildModel { createLayeredModel("item/withered_bone_meal") } }
    }
    
    // Wooden Elytra: early-game wooden wings with 3 dynamic wear textures & Icarus altitude overheat!
    val WOODEN_ELYTRA = NovaShowcase.item("wooden_elytra") {
        maxStackSize(1)
        lore(
            loreLine("Craftable early-game wooden glider wings", NamedTextColor.GOLD),
            loreLine("3 visual wear stages | Overheats above Y=230 or in the Nether")
        )
        behaviors(
            Equippable(
                equipment = Equipments.WOODEN_ELYTRA_0,
                slot = EquipmentSlot.CHEST,
                equipSound = SoundEventKeys.ITEM_ARMOR_EQUIP_ELYTRA.key(),
                damageOnHurt = false
            ),
            Glider(WoodenElytraLogic),
            Damageable(
                maxDurability = 80,
                repairIngredient = registryEntrySetOf(ItemTypeEntries.PHANTOM_MEMBRANE)
            ),
            Enchantable(enchantmentValue = 10, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Fuel(burnTime = 300)
        )
        modelDefinition {
            model = condition(ConditionItemModelProperty.Broken) {
                onTrue = tintedVanillaModel("minecraft:item/broken_elytra", 0x9C6B3B)
                onFalse = buildModel { createLayeredModel("item/wooden_elytra") }
            }
        }
    }
    
    // =========================================================================
    // 6. REMAINING CORE NOVA ITEM BEHAVIOR SHOWCASES
    //    (ThrowableProjectile, Spyglass, Brush, ElytraBooster, Igniting, Instrument)
    // =========================================================================
    
    val THROWING_PEBBLE = NovaShowcase.item("throwing_pebble") {
        maxStackSize(16)
        behaviors(
            Cooldown(cooldown = 8),
            ThrowableProjectile(
                projectileType = ProjectileType.SNOWBALL,
                baseSpeed = 1.5,
                consume = true
            ) {
                sounds = ProjectileSounds(
                    launchSound = ProjectileSound("minecraft:entity.snowball.throw", volume = 0.5f, pitch = 0.8f),
                    hitEntitySound = ProjectileSound("minecraft:block.stone.hit", volume = 1.0f, pitch = 1.1f),
                    hitBlockSound = ProjectileSound("minecraft:block.stone.break", volume = 0.8f, pitch = 1.2f)
                )
                events {
                    onHitEntity { custom, target, _ ->
                        val living = target as? LivingEntity ?: return@onHitEntity
                        val shooter = custom.entity.shooter as? LivingEntity
                        living.damage(3.0, shooter)
                        living.world.spawnParticle(Particle.CRIT, custom.entity.location, 6, 0.15, 0.15, 0.15, 0.05)
                    }
                    onHitBlock { custom, _, _, _ ->
                        custom.entity.world.spawnParticle(Particle.SMOKE, custom.entity.location, 4, 0.1, 0.1, 0.1, 0.02)
                    }
                }
            }
        )
        modelDefinition { model = buildModel { createLayeredModel("item/pebble") } }
    }
    
    val EAGLE_SPYGLASS = NovaShowcase.item("eagle_spyglass") {
        maxStackSize(1)
        lore(loreLine("15x Ultra-Zoom Spyglass with custom scope overlay", NamedTextColor.GREEN))
        behaviors(
            Spyglass(
                useDuration = 1200,
                zoom = 15.0f,
                overlay = Key.key("novashowcase", "misc/eagle_scope")
            )
        )
        modelDefinition { model = tintedVanillaModel("minecraft:item/spyglass", 0x34D399) }
    }
    
    val ARCHAEOLOGIST_BRUSH = NovaShowcase.item("archaeologist_brush") {
        maxStackSize(1)
        lore(
            loreLine("2.5x faster brushing | Finds pebbles & rose quartz in sand", NamedTextColor.YELLOW)
        )
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = EMERALD_REPAIR),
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
                            val reward = if (Random.nextFloat() < 0.25f) ROSE_QUARTZ_CHUNK.get().createItemStack() else THROWING_PEBBLE.get().createItemStack()
                            player.world.dropItemNaturally(dropLoc, reward)
                            player.playSound(dropLoc, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.5f, 1.5f)
                            return true
                        }
                        return false
                    }
                }
            )
        )
        modelDefinition { model = tintedVanillaModel("minecraft:item/brush", 0xFFB703, "item/handheld") }
    }
    
    val SKY_THRUSTER = NovaShowcase.item("sky_thruster") {
        maxStackSize(1)
        lore(loreLine("Reusable Elytra Booster (Flight 3 | 3s cooldown)", NamedTextColor.AQUA))
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = EMERALD_REPAIR),
            Cooldown(cooldown = 60),
            ElytraBooster(flightDuration = 3, consume = false, durabilityDamage = 1, breakLeads = true)
        )
        modelDefinition { model = tintedVanillaModel("minecraft:item/firework_rocket", 0x38BDF8) }
    }
    
    val EMBER_STRIKER = NovaShowcase.item("ember_striker") {
        maxStackSize(1)
        lore(loreLine("Lights fires, campfires, candles, TNT & creepers", NamedTextColor.GOLD))
        behaviors(
            Damageable(maxDurability = 128, repairIngredient = EMERALD_REPAIR),
            Enchantable(enchantmentValue = 10, supportedEnchantments = EnchantmentTags.IN_ENCHANTING_TABLE),
            Igniting
        )
        modelDefinition { model = tintedVanillaModel("minecraft:item/flint_and_steel", 0xFF6B35) }
    }
    
    val STORM_HORN = NovaShowcase.item("storm_horn") {
        maxStackSize(1)
        lore(loreLine("4s cooldown | Grants Speed I burst", NamedTextColor.AQUA))
        behaviors(
            Damageable(maxDurability = 64, repairIngredient = EMERALD_REPAIR),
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
        modelDefinition { model = tintedVanillaModel("minecraft:item/goat_horn", 0x60A5FA) }
    }
    
}
