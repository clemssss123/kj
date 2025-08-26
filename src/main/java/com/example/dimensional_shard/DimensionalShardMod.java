
package com.example.dimensional_shard;

import com.example.dimensional_shard.registry.ModBlockEntities;
import com.example.dimensional_shard.registry.ModBlocks;
import com.example.dimensional_shard.registry.ModItems;
import com.example.dimensional_shard.registry.ModMenus;
import com.example.dimensional_shard.client.ClientScreens;
import com.example.dimensional_shard.setup.Network;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DimensionalShardMod.MOD_ID)
public class DimensionalShardMod {
    public static final String MOD_ID = "dimensional_shard";

    public DimensionalShardMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.REGISTRY.register(bus);
        ModItems.REGISTRY.register(bus);
        ModMenus.REGISTRY.register(bus);
        ModBlockEntities.REGISTRY.register(bus);
        Network.init();
        bus.addListener(this::clientSetup);
    }

    private void clientSetup(final FMLClientSetupEvent evt) {
        ClientScreens.register();
    }
}
