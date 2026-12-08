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
    
}
