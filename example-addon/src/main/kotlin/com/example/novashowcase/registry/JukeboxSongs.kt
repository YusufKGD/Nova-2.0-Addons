package com.example.novashowcase.registry

import com.example.novashowcase.NovaShowcase
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Init(stage = InitStage.PRE_PACK)
object JukeboxSongs {
    
    /**
     * Custom Jukebox song registered directly into `minecraft:jukebox_song`.
     * Plays `assets/sounds/records/ancient_ruins.ogg` declared in `assets/sounds.json`.
     */
    val ANCIENT_RUINS = NovaShowcase.jukeboxSong("ancient_ruins") {
        sound("music_disc.ancient_ruins")
        description("item.novashowcase.music_disc_ancient_ruins.desc")
        lengthInSeconds(67f)
        comparatorOutput(11)
    }
    
}
