package wdfeer.just_wand_of_sparking.client

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

abstract class SimpleDatagen : DataGeneratorEntrypoint {
    final override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack = fabricDataGenerator.createPack()
        pack.addStuff()
    }

    abstract fun FabricDataGenerator.Pack.addStuff()
}