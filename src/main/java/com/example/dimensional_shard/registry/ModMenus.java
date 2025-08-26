
package com.example.dimensional_shard.registry;

import com.example.dimensional_shard.world.menu.DimensionalEnchantMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, com.example.dimensional_shard.DimensionalShardMod.MOD_ID);

    public static final RegistryObject<MenuType<DimensionalEnchantMenu>> DIMENSIONAL_ENCHANT = REGISTRY.register("dimensional_enchant",
            () -> new MenuType<>(DimensionalEnchantMenu::new, FeatureFlags.DEFAULT_FLAGS));
}
