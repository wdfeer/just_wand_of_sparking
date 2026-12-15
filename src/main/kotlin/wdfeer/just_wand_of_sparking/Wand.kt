package wdfeer.just_wand_of_sparking

import net.fabricmc.fabric.api.item.v1.FabricItemSettings
import net.minecraft.entity.EquipmentSlot
import net.minecraft.entity.player.PlayerEntity
import net.minecraft.item.ItemStack
import net.minecraft.item.Items
import net.minecraft.item.ToolItem
import net.minecraft.item.ToolMaterial
import net.minecraft.recipe.Ingredient
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.server.network.ServerPlayerEntity
import net.minecraft.server.world.ServerWorld
import net.minecraft.sound.SoundCategory
import net.minecraft.sound.SoundEvent
import net.minecraft.stat.Stats
import net.minecraft.util.Hand
import net.minecraft.util.TypedActionResult
import net.minecraft.world.World

object Wand : ToolItem(object : ToolMaterial {
    override fun getDurability(): Int = DURABILITY

    override fun getMiningSpeedMultiplier(): Float = 0f

    override fun getAttackDamage(): Float = 0f

    override fun getMiningLevel(): Int = 0

    override fun getEnchantability(): Int = 20

    override fun getRepairIngredient(): Ingredient = Ingredient.ofItems(Items.STICK)
}, FabricItemSettings()) {

    private val soundId = JustWandOfSparking.id("wand_sound")
    private val sound = Registry.register(Registries.SOUND_EVENT, soundId, SoundEvent.of(soundId))

    override fun use(
        maybeWorld: World?, maybeUser: PlayerEntity?, hand: Hand
    ): TypedActionResult<ItemStack> {
        val world = maybeWorld as? ServerWorld ?: return super.use(maybeWorld, maybeUser, hand)
        val player =
            maybeUser as? ServerPlayerEntity ?: return super.use(maybeWorld, maybeUser, hand)

        val proj = projType.create(world) ?: return super.use(maybeWorld, maybeUser, hand)
        proj.owner = player
        val pos = player.eyePos.add(
            if (hand == Hand.MAIN_HAND) {
                player.getRotationVec(1f).rotateY(-90f).multiply(0.2)
            } else {
                player.getRotationVec(1f).rotateY(90f).multiply(0.2)
            }
        )
        proj.setPosition(pos)
        proj.velocity =
            player.getRotationVec(1f).multiply(VELOCITY.toDouble()).addRandom(player.random, 0.1f)
        world.spawnEntity(proj)

        world.playSound(
            null,
            player.blockPos,
            sound,
            SoundCategory.PLAYERS,
            1f,
            1f
        )

        player.itemCooldownManager.set(this, COOLDOWN)

        val stack = player.getStackInHand(hand)

        stack.damage(
            1,
            player
        ) { it.sendEquipmentBreakStatus(if (hand == Hand.MAIN_HAND) EquipmentSlot.MAINHAND else EquipmentSlot.OFFHAND) }

        player.incrementStat(Stats.USED.getOrCreateStat(this))

        return TypedActionResult.success(stack)
    }
}