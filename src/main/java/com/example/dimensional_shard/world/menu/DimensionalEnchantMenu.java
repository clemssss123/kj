
package com.example.dimensional_shard.world.menu;

import com.example.dimensional_shard.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import java.util.LinkedHashMap;
import java.util.Map;

public class DimensionalEnchantMenu extends AbstractContainerMenu {
    private final ContainerLevelAccess access;
    private final Container input = new SimpleContainer(1);
    private final Container catalyst = new SimpleContainer(1);

    private int chosenLevel = 1;
    public static final int MAX_LEVEL = 10;

    public DimensionalEnchantMenu(int id, Inventory inv, BlockPos pos) {
        super(com.example.dimensional_shard.registry.ModMenus.DIMENSIONAL_ENCHANT.get(), id);
        this.access = ContainerLevelAccess.create(inv.player.level(), pos);

        this.addSlot(new Slot(input, 0, 44, 35));
        this.addSlot(new Slot(catalyst, 0, 116, 35) {
            @Override public boolean mayPlace(ItemStack stack) { return stack.is(Items.LAPIS_LAZULI); }
        });

        for (int row = 0; row < 3; ++row)
            for (int col = 0; col < 9; ++col)
                this.addSlot(new Slot(inv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
        for (int hot = 0; hot < 9; ++hot)
            this.addSlot(new Slot(inv, hot, 8 + hot * 18, 142));
    }

    public void setChosenLevel(int lvl) { this.chosenLevel = Math.max(1, Math.min(MAX_LEVEL, lvl)); }
    public int getChosenLevel() { return this.chosenLevel; }

    public int computeXpCost() { return 3 + (int)Math.round(1.5 * chosenLevel * chosenLevel); }
    public int requiredLapis() { return Math.max(1, (int)Math.ceil(chosenLevel / 3.0)); }

    @Override public boolean stillValid(Player player) { return stillValid(this.access, player, ModBlocks.DIMENSIONAL_SHARD_TABLE.get()); }

    public void applyEnchant(ServerPlayer player, Enchantment ench) {
        ItemStack stack = input.getItem(0);
        if (stack.isEmpty()) return;

        int xp = computeXpCost();
        int lapis = requiredLapis();
        ItemStack lapisStack = catalyst.getItem(0);

        if (player.experienceLevel < xp) return;
        if (lapisStack.getCount() < lapis) return;
        if (!ench.canEnchant(stack)) return;

        int level = Math.min(MAX_LEVEL, this.chosenLevel);

        Map<Enchantment, Integer> current = new LinkedHashMap<>(EnchantmentHelper.getEnchantments(stack));
        current.merge(ench, level, Math::max);

        EnchantmentHelper.setEnchantments(current, stack);

        player.giveExperienceLevels(-xp);
        lapisStack.shrink(lapis);
        catalyst.setItem(0, lapisStack);

        broadcastChanges();
    }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        ItemStack ret = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            ret = stack.copy();
            if (index == 0 || index == 1) {
                if (!this.moveItemStackTo(stack, 2, 38, true)) return ItemStack.EMPTY;
            } else if (stack.is(Items.LAPIS_LAZULI)) {
                if (!this.moveItemStackTo(stack, 1, 2, false)) return ItemStack.EMPTY;
            } else {
                if (!this.moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) slot.set(ItemStack.EMPTY); else slot.setChanged();
        }
        return ret;
    }
}
