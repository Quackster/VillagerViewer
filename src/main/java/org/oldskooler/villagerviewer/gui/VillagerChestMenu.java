package org.oldskooler.villagerviewer.gui;

import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class VillagerChestMenu extends ChestMenu {
	private static final int ROWS = 3;
	private static final int CONTAINER_SLOTS = ROWS * 9;

	public VillagerChestMenu(int syncId, Inventory playerInventory, AbstractVillager villager) {
		super(MenuType.GENERIC_9x3, syncId, playerInventory, new VillagerInventoryContainer(villager), ROWS);

		for (int slot = villager.getInventory().getContainerSize(); slot < CONTAINER_SLOTS; slot++) {
			Slot placeholder = this.slots.get(slot);
			this.slots.set(slot, new Slot(placeholder.container, placeholder.index, placeholder.x, placeholder.y,
					placeholder.getSection()) {
				@Override
				public boolean mayPlace(ItemStack stack) {
					return false;
				}

				@Override
				public boolean mayPickup(Player player) {
					return false;
				}
			});
		}
	}
}
