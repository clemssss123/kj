
package com.example.dimensional_shard.client;

import com.example.dimensional_shard.setup.Network;
import com.example.dimensional_shard.setup.packet.C2SApplyEnchant;
import com.example.dimensional_shard.world.menu.DimensionalEnchantMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DimensionalEnchantScreen extends AbstractContainerScreen<DimensionalEnchantMenu> {
    private static final ResourceLocation TEX = new ResourceLocation("dimensional_shard", "textures/gui/dimensional_enchant.png");

    private EditBox levelBox;
    private EnchantList listWidget;
    private Button applyButton;
    private Enchantment selected;

    public DimensionalEnchantScreen(DimensionalEnchantMenu menu, net.minecraft.world.entity.player.Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176; this.imageHeight = 180;
    }

    @Override protected void init() {
        super.init();
        int left = (this.width - this.imageWidth) / 2;
        int top = (this.height - this.imageHeight) / 2;

        this.levelBox = new EditBox(this.font, left + 10, top + 10, 40, 18, Component.literal("Lvl"));
        this.levelBox.setValue("1");
        this.levelBox.setResponder(s -> {
            try { int lvl = Integer.parseInt(s); this.menu.setChosenLevel(lvl); } catch (NumberFormatException ignored) {}
            updateButtonState();
        });
        addRenderableWidget(levelBox);

        this.listWidget = new EnchantList(minecraft, 120, 90, top + 32, top + 32 + 90, left + 8);
        this.listWidget.setLeftPos(left + 8);
        addWidget(listWidget);

        this.applyButton = Button.builder(Component.literal("Apply"), b -> {
            if (selected != null) Network.CHANNEL.sendToServer(new C2SApplyEnchant(selected, menu.getChosenLevel()));
        }).bounds(left + 120, top + 10, 48, 20).build();
        addRenderableWidget(applyButton);
        updateButtonState();
    }

    private void updateButtonState() {
        int xp = menu.computeXpCost();
        int lapis = menu.requiredLapis();
        boolean ok = selected != null && minecraft.player.experienceLevel >= xp;
        this.applyButton.active = ok;
        this.applyButton.setMessage(Component.literal("Apply ("+xp+"L, "+lapis+" lapis)"));
    }

    @Override public void containerTick() { super.containerTick(); this.listWidget.refresh(); updateButtonState(); }

    @Override protected void renderBg(GuiGraphics g, float partial, int mx, int my) { g.blit(TEX, leftPos, topPos, 0, 0, this.imageWidth, this.imageHeight); }

    @Override public void render(GuiGraphics g, int mx, int my, float partial) {
        this.renderBackground(g);
        super.render(g, mx, my, partial);
        this.renderTooltip(g, mx, my);
    }

    class EnchantList extends ObjectSelectionList<EnchantEntry> {
        private int left;
        public EnchantList(Minecraft mc, int w, int h, int y0, int y1, int left) { super(mc, w, h, y0, y1, 20); this.left = left; }
        public void setLeftPos(int left) { this.left = left; }
        public void refresh() {
            this.clearEntries();
            ItemStack stack = menu.slots.get(0).getItem();
            List<Enchantment> applicable = net.minecraft.core.registries.BuiltInRegistries.ENCHANTMENT.stream()
                    .filter(e -> e.canEnchant(stack)).sorted(Comparator.comparing(e -> net.minecraft.core.registries.BuiltInRegistries.ENCHANTMENT.getKey(e).toString())).collect(Collectors.toList());
            for (Enchantment e : applicable) addEntry(new EnchantEntry(e));
        }
        @Override public int getRowLeft() { return left; }
        @Override protected int getScrollbarPosition() { return left + 118; }
        @Override public int getRowWidth() { return 116; }
    }

    class EnchantEntry extends ObjectSelectionList.Entry<EnchantEntry> {
        private final Enchantment ench;
        public EnchantEntry(Enchantment e) { this.ench = e; }
        @Override public void render(GuiGraphics g, int idx, int y, int x, int w, int h, int mx, int my, boolean hovered, float partial) {
            Component name = Component.translatable(ench.getDescriptionId());
            g.drawString(font, name, x + 2, y + 6, 0xFFFFFF, false);
        }
        @Override public boolean mouseClicked(double mx, double my, int btn) {
            selected = ench; updateButtonState(); return true;
        }
    }
}
