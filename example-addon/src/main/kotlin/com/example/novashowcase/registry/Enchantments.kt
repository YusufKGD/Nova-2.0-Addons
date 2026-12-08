package com.example.novashowcase.registry

import com.example.novashowcase.NovaShowcase
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.registry.tags.ItemTypeTags
import xyz.xenondevs.nova.world.item.behavior.FishingRod

@Init(stage = InitStage.PRE_PACK)
object Enchantments {
    
    /**
     * Custom fishing rod enchantment (`Hooking I`, `Hooking II`):
     * Casts `+1` extra bobber at level I (2 total) and `+2` extra bobbers at level II (3 total)
     * on both vanilla Fishing Rods and custom Nova rods such as the Echo Rod!
     */
    val HOOKING = NovaShowcase.enchantment("hooking") {
        maxLevel(2)
        anvilCost(4)
        rarity(5)
        tableDiscoverable(true)
        tradeable(true)
        tableLevelRequirement { level -> (15 + (level - 1) * 12)..(50 + (level - 1) * 12) }
        enchants(ItemTypeTags.ENCHANTABLE_FISHING)
    }
    
}

@Init(stage = InitStage.POST_WORLD)
object HookingRuntime {
    
    init {
        FishingRod.registerExtraHookProvider { _, rod ->
            rod.getEnchantmentLevel(Enchantments.HOOKING.get())
        }
    }
    
}
