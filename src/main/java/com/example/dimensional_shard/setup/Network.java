
package com.example.dimensional_shard.setup;

import com.example.dimensional_shard.DimensionalShardMod;
import com.example.dimensional_shard.setup.packet.C2SApplyEnchant;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.SimpleChannel;

import java.util.Optional;

public class Network {
    public static SimpleChannel CHANNEL;
    private static int id = 0;
    public static void init() {
        CHANNEL = NetworkRegistry.newSimpleChannel(new ResourceLocation(DimensionalShardMod.MOD_ID, "main"), () -> "1", s -> true, s -> true);
        CHANNEL.registerMessage(id++, C2SApplyEnchant.class, C2SApplyEnchant::encode, C2SApplyEnchant::decode, C2SApplyEnchant::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
    }
}
