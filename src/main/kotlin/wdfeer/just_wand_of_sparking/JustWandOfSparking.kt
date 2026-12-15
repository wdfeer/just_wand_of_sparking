package wdfeer.just_wand_of_sparking

import net.fabricmc.api.ModInitializer
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.util.Identifier

const val DAMAGE = 6f
const val COOLDOWN = 9
const val VELOCITY = 1f
const val DURABILITY = 32

object JustWandOfSparking : ModInitializer {
    const val MOD_ID: String = "just_wand_of_sparking"

    override fun onInitialize() {
        Registry.register(Registries.ENTITY_TYPE, id("wand_of_sparking_projectile"), projType)
        Registry.register(Registries.ITEM, id("wand_of_sparking"), Wand)
    }

    fun id(path: String): Identifier = Identifier(MOD_ID, path)
}
