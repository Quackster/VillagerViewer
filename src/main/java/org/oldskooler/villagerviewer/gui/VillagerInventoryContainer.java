package org.oldskooler.villagerviewer.gui;

import net.minecraft.world.Container;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class VillagerInventoryContainer implements Container {
	private static final int CONTAINER_SIZE = 27;

	private final AbstractVillager villager;
	private final Container inventory;

	public VillagerInventoryContainer(AbstractVillager villager) {
		this.villager = villager;
		this.inventory = villager.getInventory();
	}

	@Override
	public int getContainerSize() {
		return CONTAINER_SIZE;
	}

	@Override
	public boolean isEmpty() {
		return this.inventory.isEmpty();
	}

	@Override
	public ItemStack getItem(int slot) {
		return slot < this.inventory.getContainerSize() ? this.inventory.getItem(slot) : ItemStack.EMPTY;
	}

	@Override
	public ItemStack removeItem(int slot, int amount) {
		return slot < this.inventory.getContainerSize() ? this.inventory.removeItem(slot, amount) : ItemStack.EMPTY;
	}

	@Override
	public ItemStack removeItemNoUpdate(int slot) {
		return slot < this.inventory.getContainerSize() ? this.inventory.removeItemNoUpdate(slot) : ItemStack.EMPTY;
	}

	@Override
	public void setItem(int slot, ItemStack stack) {
		if (slot < this.inventory.getContainerSize()) {
			this.inventory.setItem(slot, stack);
		}
	}

	@Override
	public void setChanged() {
		this.inventory.setChanged();
	}

	@Override
	public boolean stillValid(Player player) {
		return this.villager.isAlive() && player.isWithinEntityInteractionRange(this.villager, 4.0);
	}

	@Override
	public void clearContent() {
		this.inventory.clearContent();
	}

	@Override
	public int getMaxStackSize() {
		return this.inventory.getMaxStackSize();
	}

	@Override
	public boolean canPlaceItem(int slot, ItemStack stack) {
		return slot < this.inventory.getContainerSize() && this.inventory.canPlaceItem(slot, stack);
	}

	@Override
	public boolean canTakeItem(Container container, int slot, ItemStack stack) {
		return slot < this.inventory.getContainerSize()
				&& this.inventory.canTakeItem(this.inventory, slot, stack);
	}
}
