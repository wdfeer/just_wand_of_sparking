package wdfeer.just_wand_of_sparking.client

import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider
import net.minecraft.data.client.BlockStateModelGenerator
import net.minecraft.data.client.ItemModelGenerator
import net.minecraft.data.client.Models
import wdfeer.just_wand_of_sparking.Wand

object JustWandOfSparkingDataGenerator : SimpleDatagen() {
    override fun FabricDataGenerator.Pack.addStuff() {
        addProvider {
            object : FabricModelProvider(it as FabricDataOutput) {
                override fun generateBlockStateModels(gen: BlockStateModelGenerator) = Unit

                override fun generateItemModels(gen: ItemModelGenerator) {
                    gen.register(Wand, Models.HANDHELD_ROD)
                }
            }
        }

        addProvider {
            object : FabricLanguageProvider(it as FabricDataOutput, "en_us") {
                override fun generateTranslations(gen: TranslationBuilder) {
                    gen.add(Wand, "Wand of Sparking")
                    gen.add(Wand.soundId, "Wand of Sparking")
                }
            }
        }
    }
}