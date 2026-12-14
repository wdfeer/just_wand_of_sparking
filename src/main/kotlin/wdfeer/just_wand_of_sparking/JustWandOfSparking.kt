package wdfeer.just_wand_of_sparking

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.item.v1.FabricItemSettings
import net.fabricmc.fabric.api.`object`.builder.v1.entity.FabricEntityTypeBuilder
import net.minecraft.entity.EntityType
import net.minecraft.entity.SpawnGroup
import net.minecraft.entity.player.PlayerEntity
import net.minecraft.entity.projectile.ProjectileEntity
import net.minecraft.item.Item
import net.minecraft.item.ItemStack
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.util.Hand
import net.minecraft.util.Identifier
import net.minecraft.util.TypedActionResult
import net.minecraft.world.World

private val projType = FabricEntityTypeBuilder.create(SpawnGroup.MISC, ::proj).build()

@Suppress("ClassName")
private class proj(
    entityType: EntityType<out ProjectileEntity>,
    world: World
) : ProjectileEntity(entityType, world) {
    override fun initDataTracker() = Unit
}

private val wand = object : Item(FabricItemSettings().maxDamage(32)) {
    override fun use(
        world: World?, user: PlayerEntity?, hand: Hand?
    ): TypedActionResult<ItemStack?>? {
        // TODO: implement shooting
        return super.use(world, user, hand)
    }
}

object JustWandOfSparking : ModInitializer {
    const val MOD_ID: String = "just_wand_of_sparking"

    override fun onInitialize() {
        Registry.register(Registries.ITEM, id("wand_of_sparking"), wand)
    }

    fun id(path: String): Identifier = Identifier(MOD_ID, path)
}
