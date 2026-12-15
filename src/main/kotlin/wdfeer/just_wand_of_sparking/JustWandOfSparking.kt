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
import net.minecraft.item.Items
import net.minecraft.item.ToolItem
import net.minecraft.item.ToolMaterial
import net.minecraft.particle.ParticleTypes
import net.minecraft.recipe.Ingredient
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.server.network.ServerPlayerEntity
import net.minecraft.server.world.ServerWorld
import net.minecraft.util.Hand
import net.minecraft.util.Identifier
import net.minecraft.util.TypedActionResult
import net.minecraft.util.hit.EntityHitResult
import net.minecraft.world.World

const val DAMAGE = 6f
const val VELOCITY = 8f
const val DURABILITY = 32

val projType: EntityType<Projectile> =
    FabricEntityTypeBuilder.create(SpawnGroup.MISC, ::Projectile).build()

class Projectile(
    entityType: EntityType<out ProjectileEntity>,
    world: World
) : ProjectileEntity(entityType, world) {
    override fun initDataTracker() = Unit

    override fun tick() {
        world.addParticle(
            ParticleTypes.FLAME,
            x, y, z,
            0.0, 0.0, 0.0,
        )

        setPosition(pos.add(velocity.multiply(1 / 20.0)))
        addVelocity(0.0, -9.81 / 20, 0.0)

        super.tick()
    }

    override fun onEntityHit(result: EntityHitResult) {
        val source = this.owner!!.damageSources.magic()
        result.entity.damage(source, DAMAGE)
        result.entity.setOnFireFor(5)

        super.onEntityHit(result)
    }

    override fun checkDespawn() {
        if (!world.isClient && (age > 200 || isTouchingWater || isOnGround))
            kill()
    }
}

val wand = object : ToolItem(object : ToolMaterial {
    override fun getDurability(): Int = DURABILITY

    override fun getMiningSpeedMultiplier(): Float = 0f

    override fun getAttackDamage(): Float = 0f

    override fun getMiningLevel(): Int = 0

    override fun getEnchantability(): Int = 20

    override fun getRepairIngredient(): Ingredient = Ingredient.ofItems(Items.STICK)
}, FabricItemSettings()) {
    override fun getMaxUseTime(stack: ItemStack?): Int = 9

    override fun use(
        maybeWorld: World?, maybeUser: PlayerEntity?, hand: Hand
    ): TypedActionResult<ItemStack> {
        val world = maybeWorld as? ServerWorld ?: return super.use(maybeWorld, maybeUser, hand)
        val player =
            maybeUser as? ServerPlayerEntity ?: return super.use(maybeWorld, maybeUser, hand)
        val proj = projType.create(world) ?: return super.use(maybeWorld, maybeUser, hand)
        proj.owner = player
        proj.setPosition(player.eyePos)
        proj.velocity = player.getRotationVec(1f).multiply(VELOCITY.toDouble())
        world.spawnEntity(proj)
        return TypedActionResult.success(player.getStackInHand(hand))
    }
}

object JustWandOfSparking : ModInitializer {
    const val MOD_ID: String = "just_wand_of_sparking"

    override fun onInitialize() {
        Registry.register(Registries.ENTITY_TYPE, id("wand_of_sparking_projectile"), projType)
        Registry.register(Registries.ITEM, id("wand_of_sparking"), wand)
    }

    fun id(path: String): Identifier = Identifier(MOD_ID, path)
}
