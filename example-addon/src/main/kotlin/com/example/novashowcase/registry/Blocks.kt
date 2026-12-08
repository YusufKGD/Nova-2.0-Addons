package com.example.novashowcase.registry

import com.example.novashowcase.NovaShowcase
import com.example.novashowcase.behavior.PathwayBehavior
import net.kyori.adventure.key.Key
import net.minecraft.tags.BlockTags
import net.minecraft.world.level.block.state.properties.SideChainPart
import org.bukkit.TreeType
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.block.BlockType
import org.bukkit.block.data.Bisected
import org.bukkit.block.data.FaceAttachable
import org.bukkit.block.data.type.Door as BukkitDoor
import org.bukkit.block.data.type.Wall as BukkitWall
import org.bukkit.enchantments.Enchantment
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.ItemType
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.BlockBreak
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.registry.RegistryEntry
import xyz.xenondevs.nova.registry.entries.BlockTypeEntries
import xyz.xenondevs.nova.registry.tags.BlockTypeTags
import xyz.xenondevs.nova.resources.ResourcePath
import xyz.xenondevs.nova.resources.ResourceType
import xyz.xenondevs.nova.resources.builder.layout.block.BackingStateCategory
import xyz.xenondevs.nova.resources.builder.layout.block.ShapedBackingPool
import xyz.xenondevs.nova.resources.builder.model.Model
import xyz.xenondevs.nova.resources.builder.model.ModelBuilder
import xyz.xenondevs.nova.world.block.NovaBlockState
import xyz.xenondevs.nova.world.block.behavior.BerryBush
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.behavior.BlockDrops
import xyz.xenondevs.nova.world.block.behavior.Budding
import xyz.xenondevs.nova.world.block.behavior.Bush
import xyz.xenondevs.nova.world.block.behavior.Button
import xyz.xenondevs.nova.world.block.behavior.Crop
import xyz.xenondevs.nova.world.block.behavior.DirectionalAttached
import xyz.xenondevs.nova.world.block.behavior.Door
import xyz.xenondevs.nova.world.block.behavior.DoublePlant
import xyz.xenondevs.nova.world.block.behavior.DoubleWaterPlant
import xyz.xenondevs.nova.world.block.behavior.Fence
import xyz.xenondevs.nova.world.block.behavior.FenceGate
import xyz.xenondevs.nova.world.block.behavior.FloatingPlant
import xyz.xenondevs.nova.world.block.behavior.Gravity
import xyz.xenondevs.nova.world.block.behavior.GrowingPlantBody
import xyz.xenondevs.nova.world.block.behavior.GrowingPlantHead
import xyz.xenondevs.nova.world.block.behavior.HangingSign
import xyz.xenondevs.nova.world.block.behavior.Leaves
import xyz.xenondevs.nova.world.block.behavior.LiquidSolidifiable
import xyz.xenondevs.nova.world.block.behavior.Multiface
import xyz.xenondevs.nova.world.block.behavior.NearLiquid
import xyz.xenondevs.nova.world.block.behavior.Pillar
import xyz.xenondevs.nova.world.block.behavior.PressurePlate
import xyz.xenondevs.nova.world.block.behavior.Sapling
import xyz.xenondevs.nova.world.block.behavior.Shelf
import xyz.xenondevs.nova.world.block.behavior.Sign
import xyz.xenondevs.nova.world.block.behavior.SignHostWood
import xyz.xenondevs.nova.world.block.behavior.Sittable
import xyz.xenondevs.nova.world.block.behavior.Slab
import xyz.xenondevs.nova.world.block.behavior.Sofa
import xyz.xenondevs.nova.world.block.behavior.SofaShape
import xyz.xenondevs.nova.world.block.behavior.SpreadingSoil
import xyz.xenondevs.nova.world.block.behavior.Stackable
import xyz.xenondevs.nova.world.block.behavior.Stairs
import xyz.xenondevs.nova.world.block.behavior.Strippable
import xyz.xenondevs.nova.world.block.behavior.TallCrop
import xyz.xenondevs.nova.world.block.behavior.TileEntityInteractive
import xyz.xenondevs.nova.world.block.behavior.Trapdoor
import xyz.xenondevs.nova.world.block.behavior.VerticalCrop
import xyz.xenondevs.nova.world.block.behavior.Wall
import xyz.xenondevs.nova.world.block.behavior.WaterPlant
import xyz.xenondevs.nova.world.block.blockType
import xyz.xenondevs.nova.world.block.itemTypeOrNull
import xyz.xenondevs.nova.world.block.sound.SoundGroup
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_3
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_4
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_7
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.ATTACHED
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.ATTACH_FACE
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.DISTANCE
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.DOOR_HINGE
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.DOUBLE_BLOCK_HALF
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.DOWN
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.EAST
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.FACING_CARTESIAN
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.FACING_HORIZONTAL
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.FACING_ROTATION
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.FLOWER_AMOUNT
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.HALF
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.IN_WALL
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.NORTH
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.OPEN
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.PERSISTENT
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.POWERED
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.SIDE_CHAIN_PART
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.SOUTH
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.UP
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.WALL_EAST
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.WALL_NORTH
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.WALL_SOUTH
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.WALL_WEST
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.WEST
import xyz.xenondevs.nova.world.block.state.property.IntProperty
import xyz.xenondevs.nova.world.block.tileentity.ShelfTileEntity
import xyz.xenondevs.nova.world.block.tileentity.SignTileEntity
import xyz.xenondevs.nova.world.item.tool.VanillaToolCategories
import xyz.xenondevs.nova.world.item.tool.VanillaToolTiers
import kotlin.random.Random

@Init(stage = InitStage.PRE_PACK)
object Blocks {
    
    private const val MAPLE_PLANKS_TEX = "novashowcase:block/maple_planks"
    private const val BLACK_SANDSTONE_TEX = "novashowcase:block/black_sandstone"
    
    // =========================================================================
    // 1. COMPLETE MAPLE WOOD SET (Biomes O' Plenty — ALL 18 Block Types + 2 Boats in Items.kt)
    // =========================================================================
    
    val STRIPPED_MAPLE_LOG = NovaShowcase.block("stripped_maple_log") {
        behaviors(Pillar, BlockDrops)
        tags(BlockTypeTags.LOGS, BlockTypeTags.LOGS_THAT_BURN)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(2.0f)
        flammable(5, 5, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createPillarModel(end = "block/stripped_maple_log_top", side = "block/stripped_maple_log")
        }
    }
    
    val MAPLE_LOG = NovaShowcase.block("maple_log") {
        behaviors(Pillar, Strippable(STRIPPED_MAPLE_LOG), BlockDrops)
        tags(BlockTypeTags.LOGS, BlockTypeTags.LOGS_THAT_BURN)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(2.0f)
        flammable(5, 5, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createPillarModel(end = "block/maple_log_top", side = "block/maple_log")
        }
    }
    
    val STRIPPED_MAPLE_WOOD = NovaShowcase.block("stripped_maple_wood") {
        behaviors(Pillar, BlockDrops)
        tags(BlockTypeTags.LOGS, BlockTypeTags.LOGS_THAT_BURN)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(2.0f)
        flammable(5, 5, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createPillarModel(end = "block/stripped_maple_log", side = "block/stripped_maple_log")
        }
    }
    
    val MAPLE_WOOD = NovaShowcase.block("maple_wood") {
        behaviors(Pillar, Strippable(STRIPPED_MAPLE_WOOD), BlockDrops)
        tags(BlockTypeTags.LOGS, BlockTypeTags.LOGS_THAT_BURN)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(2.0f)
        flammable(5, 5, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createPillarModel(end = "block/maple_log", side = "block/maple_log")
        }
    }
    
    val MAPLE_PLANKS = NovaShowcase.block("maple_planks") {
        behaviors(BlockDrops)
        tags(BlockTypeTags.PLANKS)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        flammable(5, 20, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createCubeModel("block/maple_planks")
        }
    }
    
    val MAPLE_STAIRS = NovaShowcase.block("maple_stairs") {
        behaviors(Stairs, BlockDrops)
        tags(BlockTypeTags.WOODEN_STAIRS, BlockTypeTags.STAIRS)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        flammable(5, 20, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        shapedBacked(ShapedBackingPool.STAIRS) {
            createStairsModel("block/maple_planks")
        }
    }
    
    val MAPLE_SLAB = NovaShowcase.block("maple_slab") {
        behaviors(Slab, BlockDrops)
        tags(BlockTypeTags.WOODEN_SLABS, BlockTypeTags.SLABS)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        flammable(5, 20, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        shapedBacked(ShapedBackingPool.SLAB) {
            createSlabModel("block/maple_planks")
        }
    }
    
    val MAPLE_FENCE = NovaShowcase.block("maple_fence") {
        behaviors(Fence, BlockDrops)
        tags(BlockTypeTags.WOODEN_FENCES, BlockTypeTags.FENCES)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        flammable(5, 20, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        entityBacked(
            stateSelector = Fence.collider(),
            eraseSelectedVanillaModels = true
        ) {
            val builder = ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", "block/fence_post"),
                    textures = mapOf("texture" to Model.Texture(MAPLE_PLANKS_TEX))
                )
            )
            
            fun addSide(rotY: Double) {
                val side = ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "novashowcase", "block/fence_side"),
                        textures = mapOf("texture" to Model.Texture(MAPLE_PLANKS_TEX))
                    )
                )
                if (rotY != 0.0) side.rotateY(rotY, uvLock = true)
                builder.add(side)
            }
            
            if (getPropertyValueOrNull(NORTH) == true) addSide(0.0)
            if (getPropertyValueOrNull(EAST) == true) addSide(270.0)
            if (getPropertyValueOrNull(SOUTH) == true) addSide(180.0)
            if (getPropertyValueOrNull(WEST) == true) addSide(90.0)
            builder
        }
    }
    
    val MAPLE_FENCE_GATE = NovaShowcase.block("maple_fence_gate") {
        behaviors(FenceGate, BlockDrops)
        tags(BlockTypeTags.FENCE_GATES)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        flammable(5, 20, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        shapedBacked(ShapedBackingPool.FENCE_GATE) {
            val facing = getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH
            val open = getPropertyValueOrNull(OPEN) == true
            val inWall = getPropertyValueOrNull(IN_WALL) == true
            val parent = when {
                inWall && open -> "block/template_fence_gate_wall_open"
                inWall -> "block/template_fence_gate_wall"
                open -> "block/template_fence_gate_open"
                else -> "block/template_fence_gate"
            }
            val model = ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                    textures = mapOf("texture" to Model.Texture(MAPLE_PLANKS_TEX))
                )
            )
            val rotY = when (facing) {
                BlockFace.SOUTH -> 0.0
                BlockFace.WEST -> 270.0
                BlockFace.NORTH -> 180.0
                BlockFace.EAST -> 90.0
                else -> 0.0
            }
            if (rotY != 0.0) model.rotateY(rotY, uvLock = true)
            model
        }
    }
    
    val MAPLE_DOOR = NovaShowcase.block("maple_door") {
        behaviors(Door, BlockDrops)
        tags(BlockTypeTags.WOODEN_DOORS, BlockTypeTags.DOORS)
        breakable(hardness = 3.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        sounds(SoundGroup.WOOD)
        shapedBacked(ShapedBackingPool.DOOR) {
            val facing = getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.EAST
            val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
            val hinge = getPropertyValueOrNull(DOOR_HINGE) ?: BukkitDoor.Hinge.LEFT
            val open = getPropertyValueOrNull(OPEN) == true
            
            val halfKey = if (half == Bisected.Half.TOP) "top" else "bottom"
            val hingeKey = if (hinge == BukkitDoor.Hinge.RIGHT) "right" else "left"
            val openSuffix = if (open) "_open" else ""
            val parent = "block/door_${halfKey}_${hingeKey}${openSuffix}"
            
            val baseMcY = when (facing) {
                BlockFace.EAST -> 0
                BlockFace.SOUTH -> 90
                BlockFace.WEST -> 180
                BlockFace.NORTH -> 270
                else -> 0
            }
            val openOffset = when {
                !open -> 0
                hinge == BukkitDoor.Hinge.LEFT -> 90
                else -> 270
            }
            val mcY = (baseMcY + openOffset) % 360
            
            val model = ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                    textures = mapOf(
                        "bottom" to Model.Texture("novashowcase:block/maple_door_bottom"),
                        "top" to Model.Texture("novashowcase:block/maple_door_top")
                    )
                )
            )
            if (mcY != 0) model.rotateY(-mcY.toDouble(), uvLock = false)
            model
        }
    }
    
    val MAPLE_TRAPDOOR = NovaShowcase.block("maple_trapdoor") {
        behaviors(Trapdoor, BlockDrops)
        tags(BlockTypeTags.WOODEN_TRAPDOORS, BlockTypeTags.TRAPDOORS)
        breakable(hardness = 3.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        sounds(SoundGroup.WOOD)
        shapedBacked(ShapedBackingPool.TRAPDOOR) {
            val facing = getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH
            val half = getPropertyValueOrNull(HALF) ?: Bisected.Half.BOTTOM
            val open = getPropertyValueOrNull(OPEN) == true
            val parent = when {
                open -> "block/template_orientable_trapdoor_open"
                half == Bisected.Half.TOP -> "block/template_orientable_trapdoor_top"
                else -> "block/template_orientable_trapdoor_bottom"
            }
            val model = ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                    textures = mapOf("texture" to Model.Texture("novashowcase:block/maple_trapdoor"))
                )
            )
            val rotY = when (facing) {
                BlockFace.NORTH -> 0.0
                BlockFace.EAST -> 270.0
                BlockFace.SOUTH -> 180.0
                BlockFace.WEST -> 90.0
                else -> 0.0
            }
            if (rotY != 0.0) model.rotateY(rotY, uvLock = false)
            model
        }
    }
    
    val MAPLE_PRESSURE_PLATE = NovaShowcase.block("maple_pressure_plate") {
        behaviors(PressurePlate, BlockDrops)
        tags(BlockTypeTags.WOODEN_PRESSURE_PLATES, BlockTypeTags.PRESSURE_PLATES)
        breakable(hardness = 0.5, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(0.5f)
        sounds(SoundGroup.WOOD)
        entityBacked(
            stateSelector = PressurePlate.collider(),
            eraseSelectedVanillaModels = true
        ) {
            val powered = getPropertyValueOrNull(POWERED) == true
            val parent = if (powered) "block/pressure_plate_down" else "block/pressure_plate_up"
            ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                    textures = mapOf("texture" to Model.Texture(MAPLE_PLANKS_TEX))
                )
            )
        }
    }
    
    val MAPLE_BUTTON = NovaShowcase.block("maple_button") {
        behaviors(Button, BlockDrops)
        tags(BlockTypeTags.WOODEN_BUTTONS, BlockTypeTags.BUTTONS)
        breakable(hardness = 0.5, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(0.5f)
        sounds(SoundGroup.WOOD)
        entityBacked(
            stateSelector = Button.collider(),
            eraseSelectedVanillaModels = true
        ) {
            val attachFace = getPropertyValueOrNull(ATTACH_FACE) ?: FaceAttachable.AttachedFace.WALL
            val facing = getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH
            val powered = getPropertyValueOrNull(POWERED) == true
            val parent = if (powered) "block/button_pressed" else "block/button"
            
            val model = ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                    textures = mapOf("texture" to Model.Texture(MAPLE_PLANKS_TEX))
                )
            )
            val xRot = when (attachFace) {
                FaceAttachable.AttachedFace.FLOOR -> 0.0
                FaceAttachable.AttachedFace.WALL -> 90.0
                FaceAttachable.AttachedFace.CEILING -> 180.0
            }
            val effectiveFacing = if (attachFace == FaceAttachable.AttachedFace.CEILING) facing.oppositeFace else facing
            val rotY = when (effectiveFacing) {
                BlockFace.NORTH -> 0.0
                BlockFace.EAST -> 270.0
                BlockFace.SOUTH -> 180.0
                BlockFace.WEST -> 90.0
                else -> 0.0
            }
            if (xRot != 0.0) model.rotateX(xRot, uvLock = true)
            if (rotY != 0.0) model.rotateY(rotY, uvLock = true)
            model
        }
    }
    
    // First-class MC 26.3 Shelf: 3 visual item slots, redstone 3/6/9-slot hotbar swap, comparator 0..7!
    val MAPLE_SHELF = NovaShowcase.tileEntity("maple_shelf", ::ShelfTileEntity) {
        tickrate(0)
        behaviors(Shelf, TileEntityInteractive, BlockDrops)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(3.0f)
        flammable(5, 20, ignitedByLava = true)
        sounds(SoundGroup.WOOD)
        shapedBacked(ShapedBackingPool.SHELF) {
            val facing = getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH
            val powered = getPropertyValueOrNull(POWERED) == true
            val sideChain = getPropertyValueOrNull(SIDE_CHAIN_PART) ?: SideChainPart.UNCONNECTED
            val frontModel = when {
                !powered -> "novashowcase:block/maple_shelf_unpowered"
                sideChain == SideChainPart.LEFT -> "novashowcase:block/maple_shelf_left"
                sideChain == SideChainPart.CENTER -> "novashowcase:block/maple_shelf_center"
                sideChain == SideChainPart.RIGHT -> "novashowcase:block/maple_shelf_right"
                else -> "novashowcase:block/maple_shelf_unconnected"
            }
            val model = getModel("novashowcase:block/maple_shelf").add(getModel(frontModel))
            val mcY = when (facing) {
                BlockFace.NORTH -> 0
                BlockFace.EAST -> 90
                BlockFace.SOUTH -> 180
                BlockFace.WEST -> 270
                else -> 0
            }
            if (mcY != 0) model.rotateY(-mcY.toDouble(), uvLock = false)
            model
        }
    }
    
    // First-class 16-Angle Standing + Wall Sign: real vanilla sign backing, native SignBlockEntity double-sided text,
    // warm acacia editor silhouette so vanilla warped_sign keeps its own model and GUI texture untouched!
    val MAPLE_SIGN = NovaShowcase.tileEntity("maple_sign", ::SignTileEntity) {
        tickrate(0)
        behaviors(
            Sign(
                rotation16 = true,
                hostWood = SignHostWood.WARPED,
                editorWood = SignHostWood.ACACIA,
                editorGuiTexture = Key.key("novashowcase", "gui/signs/maple"),
                overwriteHostGuiTexture = false
            ),
            TileEntityInteractive,
            BlockDrops
        )
        breakable(hardness = 1.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(1.0f)
        sounds(SoundGroup.WOOD)
        entityBacked(
            stateSelector = Sign.collider(SignHostWood.WARPED),
            eraseSelectedVanillaModels = true
        ) {
            val attachFace = getPropertyValueOrNull(ATTACH_FACE) ?: FaceAttachable.AttachedFace.FLOOR
            val facing = getPropertyValueOrNull(FACING_ROTATION) ?: BlockFace.SOUTH
            if (attachFace == FaceAttachable.AttachedFace.WALL) {
                val model = getModel("novashowcase:block/maple_wall_sign")
                val mcY = when (facing) {
                    BlockFace.SOUTH -> 0
                    BlockFace.WEST -> 90
                    BlockFace.NORTH -> 180
                    BlockFace.EAST -> 270
                    else -> 0
                }
                if (mcY != 0) model.rotateY(-mcY.toDouble(), uvLock = false)
                model
            } else {
                val rot16 = Sign.faceToRotation16(facing)
                val model = getModel("novashowcase:block/maple_sign_rot_${rot16 % 4}")
                val mcY = (rot16 / 4) * 90
                if (mcY != 0) model.rotateY(-mcY.toDouble(), uvLock = false)
                model
            }
        }
    }
    
    // First-class 16-Angle Ceiling + Wall Hanging Sign: real vanilla hanging sign backing, native SignBlockEntity text,
    // warm acacia editor silhouette so vanilla warped_hanging_sign keeps its own model and GUI texture untouched!
    val MAPLE_HANGING_SIGN = NovaShowcase.tileEntity("maple_hanging_sign", ::SignTileEntity) {
        tickrate(0)
        behaviors(
            HangingSign(
                rotation16 = true,
                hostWood = SignHostWood.WARPED,
                editorWood = SignHostWood.ACACIA,
                editorGuiTexture = Key.key("novashowcase", "gui/hanging_signs/maple"),
                overwriteHostGuiTexture = false
            ),
            TileEntityInteractive,
            BlockDrops
        )
        breakable(hardness = 1.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(1.0f)
        sounds(SoundGroup.HANGING_SIGN)
        entityBacked(
            stateSelector = HangingSign.collider(SignHostWood.WARPED),
            eraseSelectedVanillaModels = true
        ) {
            val attachFace = getPropertyValueOrNull(ATTACH_FACE) ?: FaceAttachable.AttachedFace.CEILING
            val facing = getPropertyValueOrNull(FACING_ROTATION) ?: BlockFace.SOUTH
            if (attachFace == FaceAttachable.AttachedFace.WALL) {
                val model = getModel("novashowcase:block/maple_wall_hanging_sign")
                val mcY = when (facing) {
                    BlockFace.SOUTH -> 0
                    BlockFace.WEST -> 90
                    BlockFace.NORTH -> 180
                    BlockFace.EAST -> 270
                    else -> 0
                }
                if (mcY != 0) model.rotateY(-mcY.toDouble(), uvLock = false)
                model
            } else {
                val attached = getPropertyValueOrNull(ATTACHED) == true
                val rot16 = Sign.faceToRotation16(facing)
                val prefix = if (attached) "maple_hanging_sign_attached_rot_" else "maple_hanging_sign_rot_"
                val model = getModel("novashowcase:block/${prefix}${rot16 % 4}")
                val mcY = (rot16 / 4) * 90
                if (mcY != 0) model.rotateY(-mcY.toDouble(), uvLock = false)
                model
            }
        }
    }
    
    val MAPLE_LEAVES: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("maple_leaves") {
            behaviors(Leaves.withLazyDrops(saplingProvider = { Items.MAPLE_SAPLING }, saplingChance = 0.05))
            tags(BlockTypeTags.LEAVES)
            breakable(hardness = 0.2, toolCategories = setOf(VanillaToolCategories.HOE, VanillaToolCategories.SHEARS))
            explosionResistance(0.2f)
            flammable(30, 60, ignitedByLava = true)
            sounds(SoundGroup.GRASS)
            stateBacked(BackingStateCategory.LEAVES) {
                createCubeModel("block/maple_leaves")
            }
        }
    
    val MAPLE_SAPLING: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("maple_sapling") {
            behaviors(
                Sapling.ofCustomTree(eventTreeType = TreeType.TREE) {
                    val trunkHeight = random.nextInt(5, 8)
                    for (y in 1..trunkHeight + 1) {
                        if (!canReplace(0, y, 0)) return@ofCustomTree false
                    }
                    val logData = MAPLE_LOG.get().createBlockData()
                    val leafData = (MAPLE_LEAVES.get().createBlockData() as NovaBlockState).clone().apply {
                        this[PERSISTENT] = false
                        this[DISTANCE] = 1
                    }
                    // Rounded autumn maple crown
                    for (y in 0 until trunkHeight) {
                        set(0, y, 0, logData, onlyIfReplaceable = (y > 0))
                    }
                    for (dy in -2..0) {
                        val y = trunkHeight + dy
                        val radius = if (dy == 0) 1 else 2
                        for (dx in -radius..radius) {
                            for (dz in -radius..radius) {
                                if (dx == 0 && dz == 0 && dy < 0) continue
                                if (kotlin.math.abs(dx) == radius && kotlin.math.abs(dz) == radius && (dy == 0 || random.nextBoolean()))
                                    continue
                                set(dx, y, dz, leafData)
                            }
                        }
                    }
                    set(0, trunkHeight + 1, 0, leafData)
                    for ([dx, dz] in listOf(1 to 0, -1 to 0, 0 to 1, 0 to -1)) {
                        set(dx, trunkHeight + 1, dz, leafData)
                    }
                    true
                },
                BlockDrops
            )
            tags(BlockTypeTags.SAPLINGS)
            breakable(hardness = 0.0)
            sounds(SoundGroup.GRASS)
            stateBacked(BackingStateCategory.SAPLING) {
                createCrossModel("block/maple_sapling")
            }
        }
    
    // Stackable 1..4 directional ground leaf litter (vanilla leaf_litter facing orientation!)
    val MAPLE_LEAF_LITTER = NovaShowcase.block("maple_leaf_litter") {
        behaviors(Stackable(countPropertyProvider = { FLOWER_AMOUNT }, directional = true), BlockDrops)
        breakable(hardness = 0.0)
        sounds(SoundGroup.GRASS)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED) {
            val model = when ((getPropertyValueOrNull(FLOWER_AMOUNT) ?: 1).coerceIn(1, 4)) {
                1 -> getModel("novashowcase:block/maple_leaf_litter_1")
                2 -> getModel("novashowcase:block/maple_leaf_litter_2")
                3 -> getModel("novashowcase:block/maple_leaf_litter_2").add(getModel("novashowcase:block/maple_leaf_litter_3"))
                else -> getModel("novashowcase:block/maple_leaf_litter_4")
            }
            val rotY = when (getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH) {
                BlockFace.NORTH -> 0.0
                BlockFace.EAST -> 270.0
                BlockFace.SOUTH -> 180.0
                BlockFace.WEST -> 90.0
                else -> 0.0
            }
            if (rotY != 0.0) model.rotateY(rotY, uvLock = false)
            model
        }
    }
    
    // =========================================================================
    // 2. GEOLOGY, GRAVITY, WALLS, SPREADING SOIL, 4-STAGE CRYSTALS & WITHERED BONE BLOCK
    // =========================================================================
    
    val BLACK_SANDSTONE = NovaShowcase.block("black_sandstone") {
        behaviors(BlockDrops)
        breakable(hardness = 0.8, toolCategories = setOf(VanillaToolCategories.PICKAXE), requiresToolForDrops = true)
        explosionResistance(0.8f)
        sounds(SoundGroup.STONE)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", "block/cube_bottom_top"),
                    textures = mapOf(
                        "top" to Model.Texture("novashowcase:block/black_sandstone_top"),
                        "bottom" to Model.Texture("novashowcase:block/black_sandstone_bottom"),
                        "side" to Model.Texture(BLACK_SANDSTONE_TEX)
                    )
                )
            )
        }
    }
    
    val BLACK_SAND = NovaShowcase.block("black_sand") {
        behaviors(Gravity(), LiquidSolidifiable(BLACK_SANDSTONE), BlockDrops)
        tags(BlockTypeTags.SAND)
        breakable(hardness = 0.5, toolCategories = setOf(VanillaToolCategories.SHOVEL))
        explosionResistance(0.5f)
        sounds(SoundGroup.SAND)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createCubeModel("block/black_sand")
        }
    }
    
    val BLACK_SANDSTONE_WALL = NovaShowcase.block("black_sandstone_wall") {
        behaviors(Wall, BlockDrops)
        tags(BlockTypeTags.WALLS)
        breakable(
            hardness = 0.8,
            toolCategories = setOf(VanillaToolCategories.PICKAXE),
            toolTier = VanillaToolTiers.WOOD,
            requiresToolForDrops = true
        )
        explosionResistance(0.8f)
        sounds(SoundGroup.STONE)
        entityBacked(
            stateSelector = Wall.collider(),
            eraseSelectedVanillaModels = true
        ) {
            val parts = ArrayList<ModelBuilder>()
            
            if (getPropertyValueOrNull(UP) != false) {
                parts += ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", "block/template_wall_post"),
                        textures = mapOf("wall" to Model.Texture(BLACK_SANDSTONE_TEX))
                    )
                )
            }
            
            fun addSide(height: BukkitWall.Height?, rotY: Double) {
                val parent = when (height) {
                    BukkitWall.Height.LOW -> "block/template_wall_side"
                    BukkitWall.Height.TALL -> "block/template_wall_side_tall"
                    else -> return
                }
                val part = ModelBuilder(
                    Model(
                        parent = ResourcePath(ResourceType.Model, "minecraft", parent),
                        textures = mapOf("wall" to Model.Texture(BLACK_SANDSTONE_TEX))
                    )
                )
                if (rotY != 0.0) part.rotateY(rotY, uvLock = true)
                parts += part
            }
            
            addSide(getPropertyValueOrNull(WALL_NORTH), 0.0)
            addSide(getPropertyValueOrNull(WALL_EAST), 270.0)
            addSide(getPropertyValueOrNull(WALL_SOUTH), 180.0)
            addSide(getPropertyValueOrNull(WALL_WEST), 90.0)
            
            val first = parts.firstOrNull() ?: ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", "block/template_wall_post"),
                    textures = mapOf("wall" to Model.Texture(BLACK_SANDSTONE_TEX))
                )
            )
            for (i in 1..<parts.size) {
                first.add(parts[i])
            }
            first
        }
    }
    
    val ORIGIN_GRASS_BLOCK = NovaShowcase.block("origin_grass_block") {
        behaviors(SpreadingSoil(baseBlock = BlockTypeEntries.DIRT), BlockDrops)
        breakable(hardness = 0.6, toolCategories = setOf(VanillaToolCategories.SHOVEL))
        sounds(SoundGroup.GRASS)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "minecraft", "block/cube_bottom_top"),
                    textures = mapOf(
                        "top" to Model.Texture("novashowcase:block/origin_grass_block_top"),
                        "bottom" to Model.Texture("minecraft:block/dirt"),
                        "side" to Model.Texture("novashowcase:block/origin_grass_block_side")
                    )
                )
            )
        }
    }
    
    private fun roseQuartzCrystal(
        name: String,
        texture: String,
        light: Int,
        pool: ShapedBackingPool,
        dropChunks: Boolean = false
    ): RegistryEntry.Paper<BlockType> = NovaShowcase.block(name) {
        val dropBehavior = if (dropChunks) {
            object : BlockBehavior {
                override fun getDrops(block: Block, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> {
                    val tool = ctx[BlockBreak.TOOL_ITEM_STACK]
                    if (tool.containsEnchantment(Enchantment.SILK_TOUCH)) {
                        return block.blockType.itemTypeOrNull?.createItemStack()?.let(::listOf) ?: emptyList()
                    }
                    val fortune = tool.getEnchantmentLevel(Enchantment.FORTUNE)
                    val count = 4 + if (fortune > 0) Random.nextInt(fortune + 1) else 0
                    return listOf(Items.ROSE_QUARTZ_CHUNK.get().createItemStack(count))
                }
            }
        } else {
            object : BlockBehavior {
                override fun getDrops(block: Block, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> {
                    val tool = ctx[BlockBreak.TOOL_ITEM_STACK]
                    return if (tool.containsEnchantment(Enchantment.SILK_TOUCH)) {
                        block.blockType.itemTypeOrNull?.createItemStack()?.let(::listOf) ?: emptyList()
                    } else {
                        emptyList()
                    }
                }
            }
        }
        behaviors(DirectionalAttached(sixDirections = true, waterloggable = true), dropBehavior)
        breakable(hardness = 1.5, toolCategories = setOf(VanillaToolCategories.PICKAXE))
        lightEmission(light)
        sounds(SoundGroup.AMETHYST_CLUSTER)
        shapedBacked(pool) {
            val model = createCrossModel(texture)
            when (getPropertyValueOrNull(FACING_CARTESIAN) ?: BlockFace.UP) {
                BlockFace.DOWN -> model.rotateX(180.0, uvLock = false)
                BlockFace.NORTH -> model.rotateX(90.0, uvLock = false)
                BlockFace.SOUTH -> {
                    model.rotateX(90.0, uvLock = false)
                    model.rotateY(180.0, uvLock = false)
                }
                BlockFace.EAST -> {
                    model.rotateX(90.0, uvLock = false)
                    model.rotateY(270.0, uvLock = false)
                }
                BlockFace.WEST -> {
                    model.rotateX(90.0, uvLock = false)
                    model.rotateY(90.0, uvLock = false)
                }
                else -> Unit
            }
            model
        }
    }
    
    val SMALL_ROSE_QUARTZ_BUD = roseQuartzCrystal("small_rose_quartz_bud", "block/small_rose_quartz_bud", light = 1, pool = ShapedBackingPool.SMALL_BUD)
    val MEDIUM_ROSE_QUARTZ_BUD = roseQuartzCrystal("medium_rose_quartz_bud", "block/medium_rose_quartz_bud", light = 2, pool = ShapedBackingPool.MEDIUM_BUD)
    val LARGE_ROSE_QUARTZ_BUD = roseQuartzCrystal("large_rose_quartz_bud", "block/large_rose_quartz_bud", light = 4, pool = ShapedBackingPool.LARGE_BUD)
    val ROSE_QUARTZ_CLUSTER = roseQuartzCrystal("rose_quartz_cluster", "block/rose_quartz_cluster", light = 5, pool = ShapedBackingPool.CLUSTER, dropChunks = true)
    
    // Budding Rose Quartz Block: actively grows small -> medium -> large -> cluster on all 6 faces!
    val ROSE_QUARTZ_BLOCK = NovaShowcase.block("rose_quartz_block") {
        behaviors(
            Budding(stages = listOf(SMALL_ROSE_QUARTZ_BUD, MEDIUM_ROSE_QUARTZ_BUD, LARGE_ROSE_QUARTZ_BUD, ROSE_QUARTZ_CLUSTER)),
            BlockDrops
        )
        breakable(hardness = 1.5, toolCategories = setOf(VanillaToolCategories.PICKAXE), requiresToolForDrops = true)
        explosionResistance(1.5f)
        sounds(SoundGroup.AMETHYST)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createCubeModel("block/rose_quartz_block")
        }
    }
    
    // Withered Bone Block (from Withered Bone Meal mod)
    val WITHERED_BONE_BLOCK = NovaShowcase.block("withered_bone_block") {
        behaviors(Pillar, BlockDrops)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.PICKAXE), requiresToolForDrops = true)
        explosionResistance(2.0f)
        sounds(SoundGroup.BONE_BLOCK)
        stateBacked(BackingStateCategory.NOTE_BLOCK) {
            createPillarModel(end = "block/withered_bone_block_top", side = "block/withered_bone_block_side")
        }
    }
    
    // =========================================================================
    // 3. DIVERSE PLANT HITBOXES & MECHANICS (Biomes O' Plenty)
    // =========================================================================
    
    // Short flower -> shared torchflower_crop[age=1] collider
    val GLOWFLOWER = NovaShowcase.block("glowflower") {
        behaviors(Bush, BlockDrops)
        tags(BlockTypeTags.FLOWERS)
        breakable(hardness = 0.0)
        lightEmission(8)
        sounds(SoundGroup.GRASS)
        entityBacked(
            stateSelector = Bush.collider(),
            eraseSelectedVanillaModels = true
        ) {
            createCrossModel("block/glowflower")
        }
    }
    
    // Tall 2-block flower (bonemeal clones!) -> real SUGAR_CANE (12x16x12 tall hitbox, zero entities!)
    val TALL_LAVENDER = NovaShowcase.block("tall_lavender") {
        behaviors(DoublePlant(bonemealClone = true), BlockDrops)
        tags(BlockTypeTags.FLOWERS)
        breakable(hardness = 0.0)
        sounds(SoundGroup.GRASS)
        stateBacked(BackingStateCategory.SUGAR_CANE) {
            val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
            createCrossModel(if (half == Bisected.Half.TOP) "block/tall_lavender_top" else "block/tall_lavender_bottom")
        }
    }
    
    // Desert Cactus -> real CACTUS / pitcher_crop top collider, contact damage
    val TINY_CACTUS = NovaShowcase.block("tiny_cactus") {
        behaviors(
            NearLiquid(
                onWater = false,
                onLava = false,
                allowIce = false,
                stackable = true,
                allowedSoilTags = setOf(BlockTags.SAND)
            ),
            VerticalCrop(maxHeight = 2, bonemealGrow = true, contactDamage = 1.0),
            BlockDrops
        )
        breakable(hardness = 0.4)
        sounds(SoundGroup.WOOL)
        stateBacked(BackingStateCategory.CACTUS) {
            createCrossModel("block/tiny_cactus")
        }
    }
    
    // Waterloggable 2-block Shoreline Cattail: bottom half can sit underwater (KELP) or dry on shore (SUGAR_CANE)!
    val CATTAIL = NovaShowcase.block("cattail") {
        behaviors(
            DoublePlant(
                allowedSoilTags = setOf(BlockTags.SUPPORTS_VEGETATION, BlockTags.SUPPORTS_SUGAR_CANE),
                allowedSoilBlocks = setOf(BlockTypeEntries.CLAY, BlockTypeEntries.FARMLAND),
                bonemealClone = true,
                waterloggable = true
            ),
            BlockDrops
        )
        breakable(hardness = 0.0)
        sounds(SoundGroup.GRASS)
        stateBacked(categorySelector = DoublePlant.waterloggableBackingCategories()) {
            val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
            createCrossModel(if (half == Bisected.Half.TOP) "block/cattail_top" else "block/cattail_bottom")
        }
    }
    
    // Tall 2-block Shoreline Reed -> real SUGAR_CANE (12x16x12 tall hitbox, zero entities!)
    val REED = NovaShowcase.block("reed") {
        behaviors(DoublePlant(bonemealClone = true), BlockDrops)
        breakable(hardness = 0.0)
        sounds(SoundGroup.GRASS)
        stateBacked(BackingStateCategory.SUGAR_CANE) {
            val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
            createCrossModel(if (half == Bisected.Half.TOP) "block/reed_top" else "block/reed_bottom")
        }
    }
    
    // Underwater Plants -> real KELP backing states (zero entities!)
    val TALL_WATERGRASS = NovaShowcase.block("tall_watergrass") {
        behaviors(DoubleWaterPlant, BlockDrops)
        breakable(hardness = 0.0)
        sounds(SoundGroup.WET_GRASS)
        stateBacked(BackingStateCategory.KELP) {
            val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
            createCrossModel(if (half == Bisected.Half.TOP) "block/watergrass_top" else "block/watergrass_bottom")
        }
    }
    
    val WATERGRASS = NovaShowcase.block("watergrass") {
        behaviors(WaterPlant(bonemealGrowInto = TALL_WATERGRASS), BlockDrops)
        breakable(hardness = 0.0)
        sounds(SoundGroup.WET_GRASS)
        stateBacked(BackingStateCategory.KELP) {
            createCrossModel("block/watergrass_bottom")
        }
    }
    
    // Floating 3D Waterlily (authentic BOP 3D waterlily model!)
    val WATERLILY = NovaShowcase.block("waterlily") {
        behaviors(FloatingPlant(onWater = true, onLava = false), BlockDrops)
        breakable(hardness = 0.0)
        sounds(SoundGroup.LILY_PAD)
        entityBacked(
            stateSelector = FloatingPlant.collider(),
            eraseSelectedVanillaModels = true
        ) {
            getModel("novashowcase:block/waterlily")
        }
    }
    
    // Downward-Growing Hanging Moss (Head + Body) -> real WEEPING_VINES backing states (zero entities!)
    val SPANISH_MOSS: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("spanish_moss") {
            behaviors(
                GrowingPlantHead(
                    bodyBlockProvider = { SPANISH_MOSS_PLANT },
                    direction = BlockFace.DOWN,
                    underwaterOnly = false,
                    climbable = true,
                    maxHeight = 12,
                    bonemealMode = GrowingPlantHead.BonemealMode.GROW_STEM
                ),
                BlockDrops
            )
            breakable(hardness = 0.0)
            sounds(SoundGroup.HANGING_ROOTS)
            stateBacked(BackingStateCategory.WEEPING_VINES) {
                createCrossModel("block/spanish_moss")
            }
        }
    
    val SPANISH_MOSS_PLANT = NovaShowcase.block("spanish_moss_plant") {
        behaviors(
            GrowingPlantBody(
                headBlockProvider = { SPANISH_MOSS },
                direction = BlockFace.DOWN,
                underwaterOnly = false,
                climbable = true,
                bonemealMode = GrowingPlantHead.BonemealMode.GROW_STEM
            ),
            object : BlockBehavior {
                override fun getDrops(block: Block, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> =
                    listOf(Items.SPANISH_MOSS.get().createItemStack())
            }
        )
        breakable(hardness = 0.0)
        sounds(SoundGroup.HANGING_ROOTS)
        stateBacked(BackingStateCategory.WEEPING_VINES) {
            createCrossModel("block/spanish_moss_plant")
        }
    }
    
    // 6-Face Multiface Block (authentic BOP 3D barnacles model rotated to every active face!)
    val BARNACLES = NovaShowcase.block("barnacles") {
        behaviors(
            Multiface(allowVerticalFaces = true, climbable = false, waterloggable = true, bonemealSpread = true),
            BlockDrops
        )
        breakable(hardness = 0.2)
        sounds(SoundGroup.GLOW_LICHEN)
        entityBacked(
            stateSelector = Multiface.collider(),
            eraseSelectedVanillaModels = true
        ) {
            val parts = ArrayList<ModelBuilder>()
            if (getPropertyValueOrNull(NORTH) == true) parts += getModel("novashowcase:block/barnacles")
            if (getPropertyValueOrNull(EAST) == true) parts += getModel("novashowcase:block/barnacles").rotateY(-90.0, uvLock = false)
            if (getPropertyValueOrNull(SOUTH) == true) parts += getModel("novashowcase:block/barnacles").rotateY(180.0, uvLock = false)
            if (getPropertyValueOrNull(WEST) == true) parts += getModel("novashowcase:block/barnacles").rotateY(90.0, uvLock = false)
            if (getPropertyValueOrNull(UP) == true) parts += getModel("novashowcase:block/barnacles").rotateX(-90.0, uvLock = false)
            if (getPropertyValueOrNull(DOWN) == true) parts += getModel("novashowcase:block/barnacles").rotateX(90.0, uvLock = false)
            
            val first = parts.firstOrNull() ?: getModel("novashowcase:block/barnacles")
            for (i in 1..<parts.size) {
                first.add(parts[i])
            }
            first
        }
    }
    
    // =========================================================================
    // 4. GROWABLE CROPS & ACTIVE FRUIT-BEARING PLANTS (Flora & Brazilian Delight)
    //    Young stages -> TRIPWIRE_ATTACHED, grown stages -> TRIPWIRE_UNATTACHED (zero entities!)
    // =========================================================================
    
    private fun cropDropsBehavior(
        ageProp: () -> IntProperty,
        maxAge: Int,
        seedProvider: () -> RegistryEntry.Paper<ItemType>,
        produceProvider: () -> RegistryEntry.Paper<ItemType>,
        matureProduceCount: IntRange
    ): BlockBehavior = object : BlockBehavior {
        override fun getDrops(block: Block, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> {
            val age = state[ageProp()] ?: 0
            val drops = ArrayList<ItemStack>()
            drops += seedProvider().get().createItemStack(1)
            if (age >= maxAge) {
                val count = Random.nextInt(matureProduceCount.first, matureProduceCount.last + 1)
                drops += produceProvider().get().createItemStack(count)
            }
            return drops
        }
    }
    
    // Flora Strawberry Bush: zero-entity progressive backing (TRIPWIRE_ATTACHED -> TRIPWIRE_UNATTACHED -> SUGAR_CANE),
    // client-predicted slowdown & vanilla-faithful movement pricking without stealing sweet_berry_bush!
    val STRAWBERRY_BUSH: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("strawberry_bush") {
            behaviors(
                BerryBush(
                    agePropertyProvider = { AGE_3 },
                    harvestMinAge = 2,
                    replantAge = 1,
                    damageAmount = 1.0
                ) { _, state ->
                    val count = if ((state[AGE_3] ?: 0) >= 3) 3 else 1
                    listOf(Items.STRAWBERRY.get().createItemStack(count))
                },
                object : BlockBehavior {
                    override fun getDrops(block: Block, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> {
                        val age = state[AGE_3] ?: 0
                        val count = when {
                            age >= 3 -> 3
                            age == 2 -> 2
                            else -> 1
                        }
                        return listOf(Items.STRAWBERRY.get().createItemStack(count))
                    }
                }
            )
            breakable(hardness = 0.0)
            sounds(SoundGroup.SWEET_BERRY_BUSH)
            stateBacked(categorySelector = BerryBush.backingCategories(ageProperty = { AGE_3 })) {
                val age = (getPropertyValueOrNull(AGE_3) ?: 0).coerceIn(0, 3)
                createCrossModel("block/strawberry_bush_stage$age")
            }
        }
    
    // Flora Pineapple Crop: 5-stage farmland crop with 3D fruit models on ripe stages 4..5!
    val PINEAPPLE_CROP: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("pineapple_crop") {
            behaviors(
                Crop(agePropertyProvider = { AGE_4 }, bonemealGrowthRange = 1..2),
                cropDropsBehavior(
                    ageProp = { AGE_4 },
                    maxAge = 4,
                    seedProvider = { Items.PINEAPPLE },
                    produceProvider = { Items.PINEAPPLE },
                    matureProduceCount = 1..2
                )
            )
            breakable(hardness = 0.0)
            sounds(SoundGroup.CROP)
            stateBacked(categorySelector = Crop.backingCategories(ageProperty = { AGE_4 })) {
                val stage = ((getPropertyValueOrNull(AGE_4) ?: 0) + 1).coerceIn(1, 5)
                if (stage <= 3) {
                    createCrossModel("block/pineapple_plant_stage$stage")
                } else {
                    getModel("novashowcase:block/pineapple_plant_stage$stage")
                }
            }
        }
    
    // Flora Green Grapes: authentic 2-block-tall fruiting grape vine (grows 1-block ages 0..3 -> 2-block ages 4..7!)
    val GREEN_GRAPES_CROP: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("green_grapes_crop") {
            behaviors(
                TallCrop(
                    agePropertyProvider = { AGE_7 },
                    splitAtAge = 4,
                    bonemealGrowthRange = 1..2,
                    harvestMinAge = 7,
                    replantAge = 5,
                    harvestOnRightClick = { _, _ ->
                        listOf(Items.GREEN_GRAPES.get().createItemStack(Random.nextInt(2, 4)))
                    }
                ),
                cropDropsBehavior(
                    ageProp = { AGE_7 },
                    maxAge = 7,
                    seedProvider = { Items.GREEN_GRAPES_SEED },
                    produceProvider = { Items.GREEN_GRAPES },
                    matureProduceCount = 2..3
                )
            )
            breakable(hardness = 0.0)
            sounds(SoundGroup.CROP)
            stateBacked(categorySelector = TallCrop.backingCategories(ageProperty = { AGE_7 })) {
                val age = (getPropertyValueOrNull(AGE_7) ?: 0).coerceIn(0, 7)
                val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
                val stage = if (half == Bisected.Half.TOP) {
                    when {
                        age <= 4 -> 4
                        age <= 6 -> 5
                        else -> 6
                    }
                } else {
                    when {
                        age <= 1 -> 1
                        age == 2 -> 2
                        age == 3 -> 3
                        else -> 4
                    }
                }
                createCrossModel("block/green_grapes_stage$stage")
            }
        }
    
    // Brazilian Delight Coffee Crop: authentic 2-block-tall coffee bush (bottom + top models across stages 0..7!)
    val COFFEE_CROP: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("coffee_crop") {
            behaviors(
                TallCrop(
                    agePropertyProvider = { AGE_7 },
                    splitAtAge = 2,
                    bonemealGrowthRange = 1..2,
                    harvestMinAge = 7,
                    replantAge = 4,
                    harvestOnRightClick = { _, _ ->
                        listOf(Items.COFFEE_BERRIES.get().createItemStack(Random.nextInt(2, 4)))
                    }
                ),
                cropDropsBehavior(
                    ageProp = { AGE_7 },
                    maxAge = 7,
                    seedProvider = { Items.COFFEE_SEEDS },
                    produceProvider = { Items.COFFEE_BERRIES },
                    matureProduceCount = 2..4
                )
            )
            breakable(hardness = 0.0)
            sounds(SoundGroup.CROP)
            stateBacked(categorySelector = TallCrop.backingCategories(ageProperty = { AGE_7 })) {
                val stage = (getPropertyValueOrNull(AGE_7) ?: 0).coerceIn(0, 7)
                val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
                val part = if (half == Bisected.Half.TOP) "top" else "bottom"
                createCrossModel("block/coffee_crop_${part}_stage$stage")
            }
        }
    
    // Brazilian Delight Guarana Crop: authentic 2-block-tall guarana bush (bottom + top models across stages 0..7!)
    val GUARANA_CROP: RegistryEntry.Paper<BlockType> =
        NovaShowcase.block("guarana_crop") {
            behaviors(
                TallCrop(
                    agePropertyProvider = { AGE_7 },
                    splitAtAge = 2,
                    bonemealGrowthRange = 1..2,
                    harvestMinAge = 7,
                    replantAge = 4,
                    harvestOnRightClick = { _, _ ->
                        listOf(Items.GUARANA_FRUIT.get().createItemStack(Random.nextInt(2, 4)))
                    }
                ),
                cropDropsBehavior(
                    ageProp = { AGE_7 },
                    maxAge = 7,
                    seedProvider = { Items.GUARANA_SEEDS },
                    produceProvider = { Items.GUARANA_FRUIT },
                    matureProduceCount = 2..4
                )
            )
            breakable(hardness = 0.0)
            sounds(SoundGroup.CROP)
            stateBacked(categorySelector = TallCrop.backingCategories(ageProperty = { AGE_7 })) {
                val stage = (getPropertyValueOrNull(AGE_7) ?: 0).coerceIn(0, 7)
                val half = getPropertyValueOrNull(DOUBLE_BLOCK_HALF) ?: Bisected.Half.BOTTOM
                val part = if (half == Bisected.Half.TOP) "top" else "bottom"
                createCrossModel("block/guarana_crop_${part}_stage$stage")
            }
        }
    
    // =========================================================================
    // 5. REAL BLOCK-BASED SEATING FURNITURE (Non-Occluding Colliders & Calibrated Seat Height)
    // =========================================================================
    
    val WOODEN_CHAIR = NovaShowcase.block("wooden_chair") {
        stateProperties(FACING_HORIZONTAL)
        behaviors(Sittable(seatHeight = 9.0 / 16.0), BlockDrops)
        breakable(hardness = 2.0, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(2.0f)
        sounds(SoundGroup.WOOD)
        entityBacked(
            stateSelector = Sittable.collider(),
            eraseSelectedVanillaModels = true
        ) {
            val model = getModel("novashowcase:block/wooden_chair")
            val rotY = when (getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH) {
                BlockFace.NORTH -> 0.0
                BlockFace.EAST -> 270.0
                BlockFace.SOUTH -> 180.0
                BlockFace.WEST -> 90.0
                else -> 0.0
            }
            if (rotY != 0.0) model.rotateY(rotY, uvLock = false)
            model
        }
    }
    
    val COZY_SOFA = NovaShowcase.block("cozy_sofa") {
        behaviors(Sofa, Sittable(seatHeight = 9.0 / 16.0), BlockDrops)
        breakable(hardness = 1.5, toolCategories = setOf(VanillaToolCategories.AXE))
        explosionResistance(1.5f)
        sounds(SoundGroup.WOOL)
        entityBacked(
            stateSelector = Sofa.collider(),
            eraseSelectedVanillaModels = true
        ) {
            val shape = getPropertyValueOrNull(Sofa.SHAPE) ?: SofaShape.STRAIGHT
            val model = getModel(
                if (shape == SofaShape.STRAIGHT) "novashowcase:block/sofa" else "novashowcase:block/sofa_inner"
            )
            val baseRot = when (getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH) {
                BlockFace.NORTH -> 0.0
                BlockFace.EAST -> 270.0
                BlockFace.SOUTH -> 180.0
                BlockFace.WEST -> 90.0
                else -> 0.0
            }
            val extra = if (shape == SofaShape.INNER_LEFT) 90.0 else 0.0
            val rotY = (baseRot + extra) % 360.0
            if (rotY != 0.0) model.rotateY(rotY, uvLock = false)
            model
        }
    }
    
    // =========================================================================
    // 6. PATHWAY & STEPPING STONE SHOWCASE (Macaw's Paths — 4 Tasteful Varied Examples)
    // =========================================================================
    
    private fun pathwayBlock(
        name: String,
        parentModel: String,
        texture: String,
        soundGroup: SoundGroup,
        toolCategory: Key
    ): RegistryEntry.Paper<BlockType> = NovaShowcase.block(name) {
        behaviors(PathwayBehavior, BlockDrops)
        breakable(hardness = 0.8, toolCategories = setOf(toolCategory))
        explosionResistance(1.5f)
        sounds(soundGroup)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED) {
            val model = ModelBuilder(
                Model(
                    parent = ResourcePath(ResourceType.Model, "novashowcase", parentModel),
                    textures = mapOf(
                        "0" to Model.Texture(texture),
                        "particle" to Model.Texture(texture)
                    )
                )
            )
            val rotY = when (getPropertyValueOrNull(FACING_HORIZONTAL) ?: BlockFace.NORTH) {
                BlockFace.NORTH -> 0.0
                BlockFace.EAST -> 270.0
                BlockFace.SOUTH -> 180.0
                BlockFace.WEST -> 90.0
                else -> 0.0
            }
            if (rotY != 0.0) model.rotateY(rotY, uvLock = false)
            model
        }
    }
    
    val ANDESITE_CLOVER_PAVING = pathwayBlock(
        name = "andesite_clover_paving",
        parentModel = "block/path_clover",
        texture = "novashowcase:block/andesite_clover_paving",
        soundGroup = SoundGroup.STONE,
        toolCategory = VanillaToolCategories.PICKAXE
    )
    
    val MOSSY_CLOVER_PAVING = pathwayBlock(
        name = "mossy_clover_paving",
        parentModel = "block/path_clover",
        texture = "novashowcase:block/mossy_cobblestone_clover_paving",
        soundGroup = SoundGroup.STONE,
        toolCategory = VanillaToolCategories.PICKAXE
    )
    
    val OAK_WOODEN_PATH = pathwayBlock(
        name = "oak_wooden_path",
        parentModel = "block/path_wooden",
        texture = "novashowcase:block/oak_planks_path",
        soundGroup = SoundGroup.WOOD,
        toolCategory = VanillaToolCategories.AXE
    )
    
    val BRICK_BASKET_WEAVE_PAVING = pathwayBlock(
        name = "brick_basket_weave_paving",
        parentModel = "block/path_basket_weave",
        texture = "novashowcase:block/brick_basket_weave_paving",
        soundGroup = SoundGroup.STONE,
        toolCategory = VanillaToolCategories.PICKAXE
    )
    
}
