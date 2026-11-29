package net.mods.doomblock.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Inventory;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;

import net.mods.doomblock.inits.DoomBlockModScreens;
import net.mods.doomblock.network.ChestDoomBlocksButtonMessage;
import net.mods.doomblock.world.inventory.ChestDoomBlocksMenu;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class ChestDoomBlocksScreen extends AbstractContainerScreen<ChestDoomBlocksMenu> implements DoomBlockModScreens.ScreenAccessor {
    private final Level world;
    private final int x, y, z;
    private final Player entity;

    private Button buttonCancel;
    private Button buttonGive;

    private static final Identifier BACKGROUND = Identifier.parse("doom_block:textures/screens/chest_doom_blocks.png");

    public ChestDoomBlocksScreen(ChestDoomBlocksMenu container, Inventory inventory, Component text) {
        super(container, inventory, text, 296, 166);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
    }

    @Override
    public void updateMenuState(int elementType, String name, Object elementState) {
    }

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
	}

    @Override
    public void init() {
        super.init();

        buttonCancel = Button.builder(Component.translatable("gui.doom_block.chest_doom_blocks.button_cancel"), e -> {
            ClientPacketDistributor.sendToServer(new ChestDoomBlocksButtonMessage(0, x, y, z));
        }).bounds(this.leftPos + 21, this.topPos + 46, 55, 20).build();
        this.addRenderableWidget(buttonCancel);

        buttonGive = Button.builder(Component.translatable("gui.doom_block.chest_doom_blocks.button_give"), e -> {
            ClientPacketDistributor.sendToServer(new ChestDoomBlocksButtonMessage(1, x, y, z));
        }).bounds(this.leftPos + 213, this.topPos + 45, 45, 20).build();
        this.addRenderableWidget(buttonGive);
    }

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

    @Override
    protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
        guiGraphics.text(this.font, Component.translatable("gui.doom_block.chest_doom_blocks.label_mini_doom_chest"), 6, 5, -12829636, false);
    }

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}
}
