package org.oldskooler.villagerviewer.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;

public class VillagerInventoryScreen extends ContainerScreen {
	private final AbstractVillager villager;

	public VillagerInventoryScreen(ChestMenu menu, Inventory inventory, Component title, AbstractVillager villager) {
		super(menu, inventory, title);
		this.villager = villager;
	}

	@Override
	public void extractContents(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float delta) {
		super.extractContents(guiGraphics, mouseX, mouseY, delta);
		guiGraphics.nextStratum();

		int screenX = (this.width - this.imageWidth) / 2;
		int screenY = (this.height - this.imageHeight) / 2;

		InventoryScreen.extractEntityInInventoryFollowsMouse(
				guiGraphics,
				screenX + 69, screenY + 36,
				screenX + 107, screenY + 72,
				25, 0.25F,
				mouseX, mouseY,
				this.villager
		);
	}
}
