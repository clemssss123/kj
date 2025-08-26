
package com.example.dimensional_shard.world.block;

import com.example.dimensional_shard.registry.ModBlockEntities;
import com.example.dimensional_shard.world.menu.DimensionalEnchantMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DimensionalShardBlockEntity extends BlockEntity implements MenuProvider {
    public DimensionalShardBlockEntity(BlockPos pos, BlockState state) { super(ModBlockEntities.DIMENSIONAL_SHARD_BE.get(), pos, state); }

    @Override public Component getDisplayName() { return Component.translatable("container.dimensional_shard.enchant"); }

    @Override public AbstractContainerMenu createMenu(int id, Inventory inv, net.minecraft.world.entity.player.Player player) {
        return new DimensionalEnchantMenu(id, inv, this.getBlockPos());
    }
}
