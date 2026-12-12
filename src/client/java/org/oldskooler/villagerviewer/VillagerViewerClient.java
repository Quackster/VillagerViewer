package org.oldskooler.villagerviewer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.inventory.ChestMenu;
import org.oldskooler.villagerviewer.gui.VillagerInventoryScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VillagerViewerClient implements ClientModInitializer {
	public static final String MOD_NAME = "VillagerViewer";
	public static final String MOD_ID = MOD_NAME.toLowerCase();
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		LOGGER.info("(client) Loading " + MOD_NAME);

		ClientPlayNetworking.registerGlobalReceiver(VillagerScreenPayload.TYPE, (payload, context) -> {
			context.client().execute(() -> {
				Minecraft client = context.client();
				LocalPlayer player = client.player;

				if (player == null || player.containerMenu.containerId != payload.containerId()) {
					return;
				}

				if (!(player.containerMenu instanceof ChestMenu menu)) {
					return;
				}

				Entity entity = player.level().getEntity(payload.villagerId());
				if (!(entity instanceof AbstractVillager villager)) {
					return;
				}

				client.gui.setScreen(new VillagerInventoryScreen(
						menu,
						player.getInventory(),
						villager.getDisplayName(),
						villager
				));
			});
		});

		LOGGER.info("(client) Registered inventory screen for villagers");
	}
}
