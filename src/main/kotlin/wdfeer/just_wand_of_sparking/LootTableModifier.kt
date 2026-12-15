package wdfeer.just_wand_of_sparking

import net.fabricmc.fabric.api.loot.v2.LootTableEvents
import net.minecraft.loot.LootPool
import net.minecraft.loot.LootTable
import net.minecraft.loot.condition.RandomChanceLootCondition
import net.minecraft.loot.entry.ItemEntry
import net.minecraft.util.Identifier

object LootTableModifier {
    fun initialize() {
        LootTableEvents.MODIFY.register { _, _, id, builder, _ ->
            modifyLootTable(
                id,
                builder
            )
        }
    }

    private fun modifyLootTable(
        id: Identifier,
        builder: LootTable.Builder
    ) {
        val chance = SPAWNS_CHANCES[id] ?: return

        builder.pool(
            LootPool.builder().with(ItemEntry.builder(Wand)).conditionally(
                RandomChanceLootCondition.builder(chance).build()
            )
        )
    }
}