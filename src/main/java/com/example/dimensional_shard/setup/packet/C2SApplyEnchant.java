
package com.example.dimensional_shard.setup.packet;

import com.example.dimensional_shard.world.menu.DimensionalEnchantMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class C2SApplyEnchant {
    private final Enchantment enchantment;
    private final int level;

    public C2SApplyEnchant(Enchantment ench, int lvl) { this.enchantment = ench; this.level = lvl; }

    public static void encode(C2SApplyEnchant msg, FriendlyByteBuf buf) {
        buf.writeResourceLocation(net.minecraft.core.registries.BuiltInRegistries.ENCHANTMENT.getKey(msg.enchantment));
        buf.writeVarInt(msg.level);
    }

    public static C2SApplyEnchant decode(FriendlyByteBuf buf) {
        var id = buf.readResourceLocation();
        var ench = net.minecraft.core.registries.BuiltInRegistries.ENCHANTMENT.get(id);
        int lvl = buf.readVarInt();
        return new C2SApplyEnchant(ench, lvl);
    }

    public static void handle(C2SApplyEnchant msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer sp = ctx.get().getSender();
            if (sp != null && sp.containerMenu instanceof DimensionalEnchantMenu menu && msg.enchantment != null) {
                menu.setChosenLevel(msg.level);
                menu.applyEnchant(sp, msg.enchantment);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
