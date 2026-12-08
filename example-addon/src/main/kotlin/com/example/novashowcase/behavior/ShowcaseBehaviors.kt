package com.example.novashowcase.behavior

import com.example.novashowcase.registry.Blocks
import com.example.novashowcase.registry.Equipments
import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.datacomponent.item.Equippable as PaperEquippable
import io.papermc.paper.registry.keys.SoundEventKeys
import org.bukkit.FluidCollisionMode
import org.bukkit.GameMode
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.World
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.block.BlockType
import org.bukkit.block.data.Ageable
import org.bukkit.block.data.Bisected
import org.bukkit.entity.Entity
import org.bukkit.entity.FishHook
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.block.BlockBreakEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.bukkit.util.Vector
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.ContextParamResolver
import xyz.xenondevs.nova.context.intention.BlockPlace
import xyz.xenondevs.nova.registry.tags.BlockTypeTags
import xyz.xenondevs.nova.util.BlockFaceUtils
import xyz.xenondevs.nova.util.calculateYaw
import xyz.xenondevs.nova.world.block.NovaBlockState
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.behavior.Crop
import xyz.xenondevs.nova.world.block.behavior.DoublePlant
import xyz.xenondevs.nova.world.block.behavior.Sapling
import xyz.xenondevs.nova.world.block.behavior.TallCrop
import xyz.xenondevs.nova.world.block.blockType
import xyz.xenondevs.nova.world.block.getBehaviorOrNull
import xyz.xenondevs.nova.world.block.hasBehavior
import xyz.xenondevs.nova.world.block.isNova
import xyz.xenondevs.nova.world.block.state.property.BlockStateProperty
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_1
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_2
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_3
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_4
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_5
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.AGE_7
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.DOUBLE_BLOCK_HALF
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties.FACING_HORIZONTAL
import org.bukkit.block.BlockSupport
import org.bukkit.block.data.BlockData
import xyz.xenondevs.nova.world.item.behavior.DeathProtectionLogic
import xyz.xenondevs.nova.world.item.behavior.FertilizingLogic
import xyz.xenondevs.nova.world.item.behavior.FishingRod
import xyz.xenondevs.nova.world.item.behavior.FishingRodLogic
import xyz.xenondevs.nova.world.item.behavior.GliderLogic
import xyz.xenondevs.nova.world.item.behavior.ItemBehavior
import xyz.xenondevs.nova.world.item.behavior.MaceLogic
import java.util.UUID

/**
 * Custom [ItemBehavior] implementing authentic 3x3 mining for the Emerald Hammer (More Tools and Armor).
 * Mines a 3x3 plane perpendicular to the block face the player mined, respecting pickaxe mineability
 * and sneaking (hold Shift to mine a single block cleanly).
 */
object EmeraldHammerBehavior : ItemBehavior {
    
    private val activeMiners = HashSet<UUID>()
    
    private val PICKAXE_NOVA_BLOCKS by lazy {
        setOf(
            Blocks.BLACK_SANDSTONE.get(),
            Blocks.BLACK_SANDSTONE_WALL.get(),
            Blocks.ROSE_QUARTZ_BLOCK.get(),
            Blocks.SMALL_ROSE_QUARTZ_BUD.get(),
            Blocks.MEDIUM_ROSE_QUARTZ_BUD.get(),
            Blocks.LARGE_ROSE_QUARTZ_BUD.get(),
            Blocks.ROSE_QUARTZ_CLUSTER.get(),
            Blocks.WITHERED_BONE_BLOCK.get()
        )
    }
    
    override fun handleBreakBlock(player: Player, itemStack: ItemStack, event: BlockBreakEvent) {
        if (event.isCancelled || player.isSneaking || !activeMiners.add(player.uniqueId))
            return
        try {
            val origin = event.block
            val originType = origin.blockType
            if (!isPickaxeBlock(originType))
                return
            
            val hit = player.rayTraceBlocks(6.0, FluidCollisionMode.NEVER)
            val face = hit?.hitBlockFace ?: inferFaceFromLook(player)
            val offsets = planeOffsets(face)
            
            for ([dx, dy, dz] in offsets) {
                val neighbor = origin.getRelative(dx, dy, dz)
                val neighborType = neighbor.blockType
                if (neighbor.isEmpty || neighbor.isLiquid || neighborType.hardness < 0f)
                    continue
                if (!isPickaxeBlock(neighborType))
                    continue
                if (neighborType.hardness > originType.hardness + 4.0f)
                    continue
                player.breakBlock(neighbor)
            }
        } finally {
            activeMiners.remove(player.uniqueId)
        }
    }
    
    private fun isPickaxeBlock(type: BlockType): Boolean {
        if (type in BlockTypeTags.MINEABLE_PICKAXE)
            return true
        return type.isNova && type in PICKAXE_NOVA_BLOCKS
    }
    
    private fun inferFaceFromLook(player: Player): BlockFace {
        val pitch = player.location.pitch
        if (pitch > 50f || pitch < -50f) return BlockFace.UP
        return when (player.facing) {
            BlockFace.NORTH, BlockFace.SOUTH -> BlockFace.NORTH
            else -> BlockFace.EAST
        }
    }
    
    private fun planeOffsets(face: BlockFace): List<Triple<Int, Int, Int>> = buildList {
        for (a in -1..1) {
            for (b in -1..1) {
                if (a == 0 && b == 0) continue
                when (face) {
                    BlockFace.UP, BlockFace.DOWN -> add(Triple(a, 0, b))
                    BlockFace.NORTH, BlockFace.SOUTH -> add(Triple(a, b, 0))
                    BlockFace.EAST, BlockFace.WEST -> add(Triple(0, b, a))
                    else -> add(Triple(a, b, 0))
                }
            }
        }
    }
    
}

/**
 * Custom [MaceLogic] implementing Elemental Maces' **Resonating Mace**:
 * Smash impacts unleash a Warden Sonic Boom shockwave across a 4-block radius, dealing bonus sonic
 * damage, radial knockback, and brief Blindness while spawning `SONIC_BOOM` particles.
 */
object ResonatingMaceLogic : MaceLogic {
    
    override fun onSmash(
        attacker: LivingEntity,
        target: LivingEntity,
        mace: ItemStack,
        fallDistance: Double,
        heavy: Boolean
    ) {
        val center = target.location.add(0.0, target.height * 0.5, 0.0)
        val world = center.world ?: return
        
        world.spawnParticle(Particle.SONIC_BOOM, center, 1)
        world.spawnParticle(Particle.SCULK_SOUL, center, if (heavy) 24 else 14, 1.2, 0.6, 1.2, 0.08)
        world.playSound(center, Sound.ENTITY_WARDEN_SONIC_BOOM, SoundCategory.PLAYERS, 1.2f, if (heavy) 0.9f else 1.15f)
        
        val radius = if (heavy) 5.0 else 4.0
        val bonusSonicDamage = if (heavy) 6.0 else 3.0
        for (nearby in world.getNearbyLivingEntities(center, radius)) {
            if (nearby.uniqueId == attacker.uniqueId) continue
            if (nearby.uniqueId != target.uniqueId) {
                nearby.damage(bonusSonicDamage, attacker)
            }
            val push = nearby.location.toVector().subtract(center.toVector())
            if (push.lengthSquared() > 0.001) {
                push.normalize().multiply(if (heavy) 1.15 else 0.75).setY(0.45)
                nearby.velocity = nearby.velocity.add(push)
            } else {
                nearby.velocity = nearby.velocity.add(Vector(0.0, 0.45, 0.0))
            }
            nearby.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, if (heavy) 60 else 35, 0))
        }
    }
    
}

/**
 * Custom [FishingRodLogic] implementing **Echo Rod**:
 * Plays sculk resonance particles on cast and automatically reels in the catch + re-casts
 * hands-free whenever a fish bites (`onBite` -> [FishingRod.autoReel]).
 */
object EchoRodLogic : FishingRodLogic {
    
    override fun onCast(player: Player, rod: ItemStack, hand: EquipmentSlot, hook: FishHook) {
        hook.world.spawnParticle(Particle.SCULK_CHARGE_POP, hook.location, 6, 0.15, 0.15, 0.15, 0.02)
        player.world.playSound(player.location, Sound.BLOCK_SCULK_SENSOR_CLICKING, SoundCategory.PLAYERS, 0.5f, 1.4f)
    }
    
    override fun onBite(player: Player, rod: ItemStack, hand: EquipmentSlot, hook: FishHook) {
        val loc = hook.location
        loc.world?.spawnParticle(Particle.SONIC_BOOM, loc, 1)
        loc.world?.playSound(loc, Sound.BLOCK_SCULK_SHRIEKER_SHRIEK, SoundCategory.PLAYERS, 0.35f, 1.8f)
        FishingRod.autoReel(player, hand, recastDelayTicks = 10L, hook = hook)
    }
    
    override fun onCatch(player: Player, rod: ItemStack, hand: EquipmentSlot, hook: FishHook, caught: Entity?) {
        player.world.spawnParticle(Particle.SCULK_SOUL, player.location.add(0.0, 1.2, 0.0), 8, 0.3, 0.3, 0.3, 0.04)
    }
    
}

/**
 * Custom [DeathProtectionLogic] implementing **Void Totem**:
 * Emits chorus/portal rescue particles and Ender teleport audio whenever the totem pulls the
 * player out of the void.
 */
object VoidTotemLogic : DeathProtectionLogic {
    
    override fun onVoidProtect(entity: LivingEntity, totem: ItemStack, hand: EquipmentSlot?) {
        val loc = entity.location.add(0.0, 1.0, 0.0)
        entity.world.spawnParticle(Particle.REVERSE_PORTAL, loc, 45, 0.6, 0.8, 0.6, 0.15)
        entity.world.spawnParticle(Particle.END_ROD, loc, 20, 0.5, 0.7, 0.5, 0.08)
        entity.world.playSound(loc, Sound.ITEM_CHORUS_FRUIT_TELEPORT, SoundCategory.PLAYERS, 1.0f, 0.85f)
    }
    
}

/**
 * Custom [FertilizingLogic] implementing **Withered Bone Meal** (`Fertilizing(overrideVanilla = true)`):
 * Reverses plant life on both vanilla AND Nova blocks using pure [BlockType] APIs:
 * - Decrements growth age on vanilla [Ageable] crops/saplings/berries & Nova [Crop] / `BerryBush` blocks
 * - Withers vanilla & Nova saplings into `DEAD_BUSH`
 * - Withers grass, mycelium, podzol, moss & `origin_grass_block` into `DIRT`
 * - Withers flowers & tall grass into air
 * - Withers live coral blocks/fans into dead coral variants
 */
object WitheredBoneMealLogic : FertilizingLogic {
    
    private val AGE_PROPERTIES by lazy { listOf(AGE_7, AGE_5, AGE_4, AGE_3, AGE_2, AGE_1) }
    
    private val LIVE_TO_DEAD_CORAL: Map<BlockType, BlockType> by lazy {
        mapOf(
            BlockType.TUBE_CORAL_BLOCK to BlockType.DEAD_TUBE_CORAL_BLOCK,
            BlockType.BRAIN_CORAL_BLOCK to BlockType.DEAD_BRAIN_CORAL_BLOCK,
            BlockType.BUBBLE_CORAL_BLOCK to BlockType.DEAD_BUBBLE_CORAL_BLOCK,
            BlockType.FIRE_CORAL_BLOCK to BlockType.DEAD_FIRE_CORAL_BLOCK,
            BlockType.HORN_CORAL_BLOCK to BlockType.DEAD_HORN_CORAL_BLOCK,
            BlockType.TUBE_CORAL to BlockType.DEAD_TUBE_CORAL,
            BlockType.BRAIN_CORAL to BlockType.DEAD_BRAIN_CORAL,
            BlockType.BUBBLE_CORAL to BlockType.DEAD_BUBBLE_CORAL,
            BlockType.FIRE_CORAL to BlockType.DEAD_FIRE_CORAL,
            BlockType.HORN_CORAL to BlockType.DEAD_HORN_CORAL,
            BlockType.TUBE_CORAL_FAN to BlockType.DEAD_TUBE_CORAL_FAN,
            BlockType.BRAIN_CORAL_FAN to BlockType.DEAD_BRAIN_CORAL_FAN,
            BlockType.BUBBLE_CORAL_FAN to BlockType.DEAD_BUBBLE_CORAL_FAN,
            BlockType.FIRE_CORAL_FAN to BlockType.DEAD_FIRE_CORAL_FAN,
            BlockType.HORN_CORAL_FAN to BlockType.DEAD_HORN_CORAL_FAN
        )
    }
    
    private val WITHERABLE_SOILS by lazy {
        setOf(
            BlockType.GRASS_BLOCK,
            BlockType.PODZOL,
            BlockType.MYCELIUM,
            BlockType.MOSS_BLOCK
        )
    }
    
    private val WITHERABLE_FOLIAGE by lazy {
        setOf(
            BlockType.SHORT_GRASS,
            BlockType.TALL_GRASS,
            BlockType.FERN,
            BlockType.LARGE_FERN
        )
    }
    
    override fun fertilizeBlock(player: Player, itemStack: ItemStack, block: Block, face: BlockFace): Boolean {
        val novaState = block.blockData as? NovaBlockState
        if (novaState != null) {
            return witherNovaBlock(block, novaState)
        }
        return witherVanillaBlock(block)
    }
    
    private fun setBlockType(block: Block, target: BlockType) {
        block.setBlockData(target.createBlockData(), true)
    }
    
    private fun witherNovaBlock(block: Block, state: NovaBlockState): Boolean {
        val type = block.blockType
        if (!type.isNova) return false
        
        // 1. Nova Sapling -> Dead Bush
        if (type.hasBehavior<Sapling>()) {
            setBlockType(block, BlockType.DEAD_BUSH)
            playWitherFx(block)
            return true
        }
        
        // 2. Nova Origin Grass -> Dirt
        if (type == Blocks.ORIGIN_GRASS_BLOCK.get()) {
            setBlockType(block, BlockType.DIRT)
            playWitherFx(block)
            return true
        }
        
        // 3. Nova 2-block-tall crops (Green Grapes, Coffee, Guarana) -> wither BOTH halves in sync!
        val tallCrop = type.getBehaviorOrNull<TallCrop>()
        if (tallCrop != null) {
            val bottom = tallCrop.resolveBottomBlock(block, state) ?: block
            val top = bottom.getRelative(BlockFace.UP)
            val topState = top.blockData as? NovaBlockState
            val hadTop = topState != null && topState.blockType == type && topState[DOUBLE_BLOCK_HALF] == Bisected.Half.TOP
            if (tallCrop.wither(block, state)) {
                playWitherFx(bottom)
                if (hadTop) playWitherFx(top)
                return true
            }
            return false
        }
        
        // 4. Nova single-block Crop / BerryBush -> decrement age (or wither to air at age 0)
        if (type.hasBehavior<Crop>()) {
            val ageProp = AGE_PROPERTIES.firstOrNull { state[it] != null }
            if (ageProp != null) {
                val age = state[ageProp] ?: 0
                if (age > 0) {
                    val regressed = state.clone().apply { this[ageProp] = age - 1 }
                    block.setBlockData(regressed, true)
                } else {
                    setBlockType(block, BlockType.AIR)
                }
                playWitherFx(block)
                return true
            }
        }
        
        // 5. Nova 2-block-tall flowers/plants (Tall Lavender, Reed, Cattail) -> wither BOTH halves cleanly!
        if (type.hasBehavior<DoublePlant>()) {
            val half = state[DOUBLE_BLOCK_HALF]
            val partner = when (half) {
                Bisected.Half.BOTTOM -> block.getRelative(BlockFace.UP)
                Bisected.Half.TOP -> block.getRelative(BlockFace.DOWN)
                null -> null
            }
            val partnerState = partner?.blockData as? NovaBlockState
            if (partner != null && partnerState != null && partnerState.blockType == type && partnerState[DOUBLE_BLOCK_HALF] != half) {
                partner.setBlockData(BlockType.AIR.createBlockData(), false)
                playWitherFx(partner)
            }
            setBlockType(block, BlockType.AIR)
            playWitherFx(block)
            return true
        }
        
        // 6. Nova Flowers -> wither away
        if (type == Blocks.GLOWFLOWER.get()) {
            setBlockType(block, BlockType.AIR)
            playWitherFx(block)
            return true
        }
        
        return false
    }
    
    private fun witherVanillaBlock(block: Block): Boolean {
        val type = block.blockType
        
        // 1. Vanilla Saplings -> Dead Bush
        if (type in BlockTypeTags.SAPLINGS) {
            setBlockType(block, BlockType.DEAD_BUSH)
            playWitherFx(block)
            return true
        }
        
        // 2. Grass / Podzol / Mycelium / Moss -> Dirt
        if (type in WITHERABLE_SOILS) {
            setBlockType(block, BlockType.DIRT)
            playWitherFx(block)
            return true
        }
        
        // 3. Live Coral -> Dead Coral
        val deadCoral = LIVE_TO_DEAD_CORAL[type]
        if (deadCoral != null) {
            setBlockType(block, deadCoral)
            playWitherFx(block)
            return true
        }
        
        // 4. Flowers / Grass / Ferns -> wither away (clearing both halves for 2-block-tall Bisected plants)
        if (type in BlockTypeTags.FLOWERS || type in WITHERABLE_FOLIAGE) {
            val data = block.blockData
            if (data is Bisected) {
                val partner = block.getRelative(if (data.half == Bisected.Half.BOTTOM) BlockFace.UP else BlockFace.DOWN)
                val partnerData = partner.blockData
                if (partner.blockType == type && partnerData is Bisected && partnerData.half != data.half) {
                    partner.setBlockData(BlockType.AIR.createBlockData(), false)
                    playWitherFx(partner)
                }
            }
            setBlockType(block, BlockType.AIR)
            playWitherFx(block)
            return true
        }
        
        // 5. Vanilla Ageable crops / sweet berry bushes / nether wart -> decrement age (syncing 2-block Bisected crops like Pitcher Crop)
        val data = block.blockData
        if (data is Ageable && data.age > 0) {
            val newAge = data.age - 1
            if (data is Bisected) {
                val isTop = data.half == Bisected.Half.TOP
                val bottomBlock = if (isTop) block.getRelative(BlockFace.DOWN) else block
                val topBlock = if (isTop) block else block.getRelative(BlockFace.UP)
                val bottomData = bottomBlock.blockData
                val topData = topBlock.blockData
                val hasValidBottom = bottomBlock.blockType == type && bottomData is Bisected && bottomData is Ageable && bottomData.half == Bisected.Half.BOTTOM
                val hasValidTop = topBlock.blockType == type && topData is Bisected && topData is Ageable && topData.half == Bisected.Half.TOP
                
                // Vanilla Pitcher Crop is 2 blocks tall only for age >= 3; remove the upper half cleanly when shrinking below 3.
                if (type == BlockType.PITCHER_CROP && newAge < 3) {
                    if (hasValidTop) {
                        topBlock.setBlockData(BlockType.AIR.createBlockData(), false)
                        playWitherFx(topBlock)
                    }
                    if (hasValidBottom) {
                        bottomData.age = newAge
                        bottomBlock.setBlockData(bottomData, true)
                        playWitherFx(bottomBlock)
                    }
                    return true
                }
                
                if (hasValidTop) {
                    topData.age = newAge
                    topBlock.setBlockData(topData, false)
                    playWitherFx(topBlock)
                }
                if (hasValidBottom) {
                    bottomData.age = newAge
                    bottomBlock.setBlockData(bottomData, true)
                    playWitherFx(bottomBlock)
                }
                return true
            }
            data.age = newAge
            block.setBlockData(data, true)
            playWitherFx(block)
            return true
        }
        
        return false
    }
    
    private fun playWitherFx(block: Block) {
        val loc = block.location.add(0.5, 0.5, 0.5)
        block.world.spawnParticle(Particle.SMOKE, loc, 10, 0.3, 0.3, 0.3, 0.02)
        block.world.spawnParticle(Particle.ASH, loc, 8, 0.3, 0.3, 0.3, 0.01)
        block.world.playSound(loc, Sound.ENTITY_WITHER_SKELETON_STEP, SoundCategory.BLOCKS, 0.8f, 0.7f)
    }
    
}

/**
 * Custom [GliderLogic] implementing **Wooden Elytra** (Icarus-style early-game wooden wings):
 * - Dynamically swaps wing equipment asset across 3 visual wear stages (`wooden_elytra_0`,
 *   `wooden_elytra_15`, `wooden_elytra_45`) based on current item damage.
 * - Sheds feather/cloud particles during flight and accelerates wear at high altitudes
 *   (`y > 80` gentle, `y > 150` medium, `y > 230` or Nether = Icarus wing overheat/ignition!).
 */
object WoodenElytraLogic : GliderLogic {
    
    override fun onGlideStart(player: Player, elytra: ItemStack) {
        if (updateWingLook(elytra)) {
            player.equipment.setItem(EquipmentSlot.CHEST, elytra)
        }
        player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 0.8, 0.0), 4, 0.3, 0.2, 0.3, 0.02)
    }
    
    override fun onGlideStop(player: Player, elytra: ItemStack) {
        if (updateWingLook(elytra)) {
            player.equipment.setItem(EquipmentSlot.CHEST, elytra)
        }
    }
    
    override fun onGlideTick(player: Player, elytra: ItemStack, slot: EquipmentSlot, glideSeconds: Int) {
        val loc = player.location
        val world = player.world
        val inNether = world.environment == World.Environment.NETHER
        val y = loc.y
        
        val wearInterval: Int
        val burn: Boolean
        when {
            inNether || y > 230.0 -> {
                wearInterval = 3
                burn = true
            }
            y > 150.0 -> {
                wearInterval = 5
                burn = false
            }
            y > 80.0 -> {
                wearInterval = 10
                burn = false
            }
            else -> {
                wearInterval = 15
                burn = false
            }
        }
        
        val fxLoc = loc.clone().add(0.0, 0.9, 0.0)
        if (burn && player.gameMode != GameMode.CREATIVE && player.gameMode != GameMode.SPECTATOR) {
            if (player.fireTicks < 40) player.fireTicks = 40
            world.spawnParticle(Particle.FLAME, fxLoc, 4, 0.35, 0.25, 0.35, 0.02)
            world.spawnParticle(Particle.SMOKE, fxLoc, 3, 0.3, 0.2, 0.3, 0.02)
        }
        
        // Emit gentle wind feathers/clouds without replacing the chest slot mid-flight,
        // keeping Minecraft's native ElytraOnPlayerSoundInstance wind loop completely uninterrupted.
        if (glideSeconds % wearInterval == 0) {
            world.spawnParticle(Particle.CLOUD, fxLoc, 3, 0.35, 0.2, 0.35, 0.01)
            if (burn && player.gameMode != GameMode.CREATIVE && player.gameMode != GameMode.SPECTATOR) {
                player.damageItemStack(slot, 1)
            }
        }
    }
    
    private fun updateWingLook(elytra: ItemStack): Boolean {
        val damage = elytra.getData(DataComponentTypes.DAMAGE) ?: 0
        val targetAsset = when {
            damage > 45 -> Equipments.WOODEN_ELYTRA_45.key
            damage > 15 -> Equipments.WOODEN_ELYTRA_15.key
            else -> Equipments.WOODEN_ELYTRA_0.key
        }
        val current = elytra.getData(DataComponentTypes.EQUIPPABLE)
        if (current != null && current.assetId() == targetAsset)
            return false
        val updated = PaperEquippable.equippable(EquipmentSlot.CHEST)
            .equipSound(SoundEventKeys.ITEM_ARMOR_EQUIP_ELYTRA.key())
            .assetId(targetAsset)
            .damageOnHurt(false)
            .dispensable(true)
            .swappable(true)
            .equipOnInteract(true)
            .build()
        elytra.setData(DataComponentTypes.EQUIPPABLE, updated)
        return true
    }
    
}

/**
 * Directional flat pathway/stepping-stone behavior (Macaw's Paths style):
 * Orients to the placing player's horizontal facing, requires a sturdy floor beneath,
 * and breaks cleanly if its supporting floor is removed.
 */
object PathwayBehavior : BlockBehavior {
    
    override val stateProperties: Set<BlockStateProperty<*>>
        get() = setOf(FACING_HORIZONTAL)
    
    override suspend fun canPlace(block: Block, data: NovaBlockState, ctx: Context<BlockPlace>): Boolean =
        canSurvive(block, data)
    
    override fun canSurvive(block: Block, state: NovaBlockState): Boolean {
        val below = block.getRelative(BlockFace.DOWN)
        return !below.isEmpty && !below.isLiquid && below.blockData.isFaceSturdy(BlockFace.UP, BlockSupport.FULL)
    }
    
    override fun chooseBlockState(
        block: Block,
        state: NovaBlockState,
        ctx: ContextParamResolver<BlockPlace>
    ): NovaBlockState {
        val playerFacing = ctx.resolve(BlockPlace.SOURCE_DIRECTION)
            ?.calculateYaw()
            ?.let(BlockFaceUtils::toCartesianFace)
            ?: BlockFace.NORTH
        return state.clone().apply {
            this[FACING_HORIZONTAL] = playerFacing.oppositeFace
        }
    }
    
    override fun updateStateOnNeighborChange(
        block: Block,
        state: NovaBlockState,
        neighbor: Block,
        neighborState: BlockData
    ): BlockData {
        val dir = BlockFaceUtils.determineBlockFaceBetween(block, neighbor)
        if (dir == BlockFace.DOWN && !canSurvive(block, state)) {
            return BlockType.AIR.createBlockData()
        }
        return state
    }
    
}
