package net.mods.doomblock.client.gui;

import net.mods.doomblock.world.inventory.TimeOfDaySettingsMenu;
import net.mods.doomblock.network.TimeOfDaySettingsButtonMessage;
import net.mods.doomblock.inits.DoomBlockModScreens;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;

import com.mojang.blaze3d.systems.RenderSystem;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import com.mojang.blaze3d.platform.InputConstants;

public class TimeOfDaySettingsScreen extends AbstractContainerScreen<TimeOfDaySettingsMenu> implements DoomBlockModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Button button_midnight;
	private Button button_halloween_night;
	private Button button_quiet_morning;
	private Button button_day;
	private Button button_noon;
	private Button button_after_noon;
	private Button button_twilight;
	private Button button_deep_twilight;
	private static final Identifier BACKGROUND = Identifier.parse("doom_block:textures/screens/time_of_day_settings.png");

	public TimeOfDaySettingsScreen(TimeOfDaySettingsMenu container, Inventory inventory, Component text) {
		super(container, inventory, text, 241, 166);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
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

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_settings_time_of_day"), 5, 5, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_000"), 6, 33, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_300"), 6, 55, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_600"), 6, 76, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_900"), 6, 97, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_1200"), 7, 118, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_1500"), 7, 140, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_1800"), 113, 34, -12829636, false);
		guiGraphics.text(this.font, Component.translatable("gui.doom_block.time_of_day_settings.label_2100"), 102, 97, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_midnight = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_midnight"), e -> {
			int x = TimeOfDaySettingsScreen.this.x;
			int y = TimeOfDaySettingsScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(0, x, y, z));
				TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 43, this.topPos + 30, 65, 20).build();
		this.addRenderableWidget(button_midnight);
		button_halloween_night = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_halloween_night"), e -> {
    	ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(1, x, y, z));
    	TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 1, x, y, z);
		}).bounds(this.leftPos + 43, this.topPos + 51, 100, 20).build();
		this.addRenderableWidget(button_halloween_night);
		button_quiet_morning = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_quiet_morning"), e -> {
    	ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(2, x, y, z));
    	TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 2, x, y, z);
		}).bounds(this.leftPos + 43, this.topPos + 72, 90, 20).build();
		this.addRenderableWidget(button_quiet_morning);
		button_day = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_day"), e -> {
    	ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(3, x, y, z));
    	TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 3, x, y, z);
		}).bounds(this.leftPos + 43, this.topPos + 93, 40, 20).build();
		this.addRenderableWidget(button_day);
		button_noon = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_noon"), e -> {
    	ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(4, x, y, z));
    	TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 4, x, y, z);
		}).bounds(this.leftPos + 49, this.topPos + 114, 45, 20).build();
		this.addRenderableWidget(button_noon);
		button_after_noon = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_after_noon"), e -> {
    	ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(5, x, y, z));
    	TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 5, x, y, z);
		}).bounds(this.leftPos + 49, this.topPos + 135, 75, 20).build();
		this.addRenderableWidget(button_after_noon);
		button_twilight = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_twilight"), e -> {
    	ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(6, x, y, z));
    	TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 6, x, y, z);
		}).bounds(this.leftPos + 155, this.topPos + 30, 65, 20).build();
		this.addRenderableWidget(button_twilight);
		button_deep_twilight = Button.builder(Component.translatable("gui.doom_block.time_of_day_settings.button_deep_twilight"), e -> {
    	ClientPacketDistributor.sendToServer(new TimeOfDaySettingsButtonMessage(7, x, y, z));
    	TimeOfDaySettingsButtonMessage.handleButtonAction(entity, 7, x, y, z);
		}).bounds(this.leftPos + 147, this.topPos + 93, 90, 20).build();
		this.addRenderableWidget(button_deep_twilight);
	}
}