package com.example.novashowcase.registry

import com.example.novashowcase.NovaShowcase
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Init(stage = InitStage.PRE_PACK)
object Equipments {
    
    /**
     * Emerald armor equipment layers from `textures/entity/equipment/humanoid/emerald.png`
     * and `textures/entity/equipment/humanoid_leggings/emerald.png`.
     */
    val EMERALD = NovaShowcase.equipment("emerald") {
        humanoid {
            layer {
                texture("emerald")
            }
        }
        humanoidLeggings {
            layer {
                texture("emerald")
            }
        }
    }
    
    /**
     * Wooden Elytra 3-stage wing wear equipment layers (`textures/entity/equipment/wings/wooden_elytra_*.png`):
     * - `wooden_elytra_0`: fresh wooden wings (`damage <= 15`)
     * - `wooden_elytra_15`: weathered wooden wings (`damage 16..45`)
     * - `wooden_elytra_45`: shredded wooden wings (`damage > 45`)
     */
    val WOODEN_ELYTRA_0 = NovaShowcase.equipment("wooden_elytra_0") {
        wings {
            layer {
                texture("wooden_elytra_0")
            }
        }
    }
    
    val WOODEN_ELYTRA_15 = NovaShowcase.equipment("wooden_elytra_15") {
        wings {
            layer {
                texture("wooden_elytra_15")
            }
        }
    }
    
    val WOODEN_ELYTRA_45 = NovaShowcase.equipment("wooden_elytra_45") {
        wings {
            layer {
                texture("wooden_elytra_45")
            }
        }
    }
    
}
