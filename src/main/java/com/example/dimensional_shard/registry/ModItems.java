
package com.example.dimensional_shard.registry;

import com.example.dimensional_shard.DimensionalShardMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = DimensionalShardMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, DimensionalShardMod.MOD_ID);

    public static final RegistryObject<Item> DIMENSIONAL_SHARD_TABLE = REGISTRY.register("dimensional_shard_table",
            () -> new BlockItem(ModBlocks.DIMENSIONAL_SHARD_TABLE.get(), new Item.Properties()));

    @SubscribeEvent
    public static void addToTabs(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            e.accept(DIMENSIONAL_SHARD_TABLE);
        }
    }
}
