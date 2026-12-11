package org.oldskooler.villagerviewer.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Inventory;

public class VillagerInventoryScreen extends AbstractContainerScreen<VillagerInventoryScreenHandler> {
	private static final Identifier CONTAINER_TEXTURE = Identifier.tryParse("minecraft:textures/gui/container/horse.png");
	private static final Identifier SLOT_TEXTURE = Identifier.tryParse("minecraft:textures/gui/sprites/recipe_book/slot_craftable.png");

	private final AbstractVillager villager;

	public VillagerInventoryScreen(VillagerInventoryScreenHandler handler, Inventory inventory, Component title) {
		super(handler, inventory, title);
		this.villager = handler.villager;
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics) {
		int screenX = (this.width - this.imageWidth) / 2;
		int screenY = (this.height - this.imageHeight) / 2;

		guiGraphics.blit(
				GuiPipeline.TEXTURED,
				CONTAINER_TEXTURE,
				screenX, screenY,
				0, 0,
				this.imageWidth, this.imageHeight,
				256, 256
		);

		int inventorySize = this.menu.villagerInventory.getContainerSize();
		int rows = inventorySize / 2;
		int columns = inventorySize / rows;

		int slotWidth = 18;
		int slotHeight = 18;

		int startX = 80 + (slotWidth / 2);
		int startY = 18 + (slotWidth / 2);

		for (int slot = 0; slot < inventorySize && slot < rows * columns; slot++) {
			int slotSpacing = 17;

			int slotX = screenX + startX + (slot / columns) * slotSpacing;
			int slotY = screenY + startY + (slot % columns) * slotSpacing;

			guiGraphics.blit(
					GuiPipeline.TEXTURED,
					SLOT_TEXTURE,
					slotX, slotY,
					0, 0,
					slotWidth, slotHeight,
					slotWidth, slotHeight
			);
		}

		EntityPortraitWidget.extractEntityInInventoryFollowsMouse(
				guiGraphics,
				screenX + 26, screenY + 18,
				screenX + 78, screenY + 70,
				17.0F, 0.25F,
				this.villager
		);
	}
}
