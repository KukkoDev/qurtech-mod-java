package com.github.kukkodev.qurtech.group

import com.github.kukkodev.qurtech.QurTech
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.minecraft.item.ItemStack
import net.minecraft.item.Items
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.registry.RegistryKey
import net.minecraft.util.Identifier
import net.minecraft.text.Text
import net.minecraft.item.ItemGroup

object ModCreativeTabs {
    val CREATIVE_TAB_KEY: RegistryKey<ItemGroup> = RegistryKey.of(
        Registries.ITEM_GROUP.getKey(), Identifier.of(QurTech.MOD_ID, "creative_tab")
    )
    val CREATIVE_TAB: ItemGroup = FabricItemGroup.builder()
        .icon { ItemStack(Items.STONE) }
        .displayName(Text.translatable("itemGroup." + QurTech.MOD_ID))
        .build()

    fun initialize() {
        Registry.register(Registries.ITEM_GROUP, CREATIVE_TAB_KEY, CREATIVE_TAB)

        ItemGroupEvents.modifyEntriesEvent(CREATIVE_TAB_KEY).register { content: FabricItemGroupEntries ->
            // Items
            content.add(Items.STONE)
            content.add(Items.EGG)
            content.add(Items.BEDROCK)

            // Blocks
        }
    }
}