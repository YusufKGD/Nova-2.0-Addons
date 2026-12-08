package com.example.novashowcase.registry

import com.example.novashowcase.NovaShowcase
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

/**
 * Custom addon tags (`#novashowcase:maple_logs`) used across crafting and smelting recipes.
 * Vanilla tags (`#minecraft:planks`, `#minecraft:logs`, `#minecraft:wooden_shelves`, etc.)
 * are attached directly on each block and item in [Blocks] and [Items].
 */
@Init(stage = InitStage.PRE_PACK)
object Tags {
    
    val MAPLE_LOGS_BLOCK = NovaShowcase.blockTag("maple_logs") {
        add(
            Blocks.MAPLE_LOG,
            Blocks.MAPLE_WOOD,
            Blocks.STRIPPED_MAPLE_LOG,
            Blocks.STRIPPED_MAPLE_WOOD
        )
    }
    
    val MAPLE_LOGS_ITEM = NovaShowcase.itemTag("maple_logs") {
        add(
            Items.MAPLE_LOG,
            Items.MAPLE_WOOD,
            Items.STRIPPED_MAPLE_LOG,
            Items.STRIPPED_MAPLE_WOOD
        )
    }
    
}
