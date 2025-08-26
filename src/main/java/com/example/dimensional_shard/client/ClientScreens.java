
package com.example.dimensional_shard.client;

import com.example.dimensional_shard.registry.ModMenus;
import com.example.dimensional_shard.world.menu.DimensionalEnchantMenu;
import net.minecraft.client.gui.screens.MenuScreens;

public class ClientScreens {
    public static void register() {
        MenuScreens.register(ModMenus.DIMENSIONAL_ENCHANT.get(), DimensionalEnchantScreen::new);
    }
}
