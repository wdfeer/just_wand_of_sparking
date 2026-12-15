package wdfeer.just_wand_of_sparking

import net.fabricmc.fabric.api.`object`.builder.v1.entity.FabricEntityTypeBuilder
import net.minecraft.entity.EntityType
import net.minecraft.entity.SpawnGroup
import net.minecraft.entity.damage.DamageTypes
import net.minecraft.entity.projectile.thrown.ThrownEntity
import net.minecraft.particle.ParticleTypes
import net.minecraft.util.hit.BlockHitResult
import net.minecraft.util.hit.EntityHitResult
import net.minecraft.world.World

val projType: EntityType<Projectile> =
    FabricEntityTypeBuilder.create(SpawnGroup.MISC, ::Projectile).build()

class Projectile(
    entityType: EntityType<out ThrownEntity>, world: World
) : ThrownEntity(entityType, world) {
    override fun initDataTracker() = Unit

    override fun tick() {
        world.addParticle(
            ParticleTypes.FLAME,
            true,
            x, y, z,
            0.0, 0.0, 0.0,
        )

        super.tick()
    }

    override fun onBlockHit(blockHitResult: BlockHitResult?) {
        super.onBlockHit(blockHitResult)
        kill()
    }

    override fun onEntityHit(result: EntityHitResult) {
        val source = owner!!.damageSources.create(DamageTypes.MAGIC, owner)
        result.entity.setOnFireFor(5)
        result.entity.damage(source, DAMAGE)

        super.onEntityHit(result)
    }

    override fun checkDespawn() {
        if (!world.isClient && (age > 200 || isTouchingWater)) kill()
    }
}