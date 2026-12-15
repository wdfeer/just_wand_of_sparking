package wdfeer.just_wand_of_sparking

import net.fabricmc.api.ModInitializer
import net.minecraft.loot.LootTables
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.util.Identifier

const val DAMAGE = 6f
const val COOLDOWN = 9
const val VELOCITY = 1f
const val DURABILITY = 32
val SPAWNS_CHANCES = mapOf(
    LootTables.SIMPLE_DUNGEON_CHEST to 0.16f,
    LootTables.ABANDONED_MINESHAFT_CHEST to 0.12f,
    LootTables.VILLAGE_TEMPLE_CHEST to 0.16f,
    LootTables.HERO_OF_THE_VILLAGE_CLERIC_GIFT_GAMEPLAY to 0.01f,
    LootTables.DESERT_WELL_ARCHAEOLOGY to 0.04f,
    LootTables.DESERT_PYRAMID_ARCHAEOLOGY to 0.04f,
    LootTables.DESERT_PYRAMID_CHEST to 0.04f,
)

object JustWandOfSparking : ModInitializer {
    const val MOD_ID: String = "just_wand_of_sparking"

    override fun onInitialize() {
        Registry.register(Registries.ENTITY_TYPE, id("wand_of_sparking_projectile"), projType)
        Registry.register(Registries.ITEM, id("wand_of_sparking"), Wand)
        LootTableModifier.initialize()
    }

    fun id(path: String): Identifier = Identifier(MOD_ID, path)
}
