package wdfeer.just_wand_of_sparking.client

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry
import net.minecraft.client.render.entity.EmptyEntityRenderer
import wdfeer.just_wand_of_sparking.projType

object JustWandOfSparkingClient : ClientModInitializer {
    override fun onInitializeClient() {
        EntityRendererRegistry.register(projType, ::EmptyEntityRenderer)
    }
}