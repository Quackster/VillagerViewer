package org.oldskooler.villagerviewer;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.oldskooler.villagerviewer.gui.VillagerInventoryScreen;
import org.oldskooler.villagerviewer.gui.VillagerInventoryScreenHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VillagerViewerClient implements ClientModInitializer {
	public static final String MOD_NAME = "VillagerViewer";
	public static final String MOD_ID = MOD_NAME.toLowerCase();
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final ScreenConstructor<VillagerInventoryScreenHandler, VillagerInventoryScreen> SCREEN_CONSTRUCTOR =
			VillagerInventoryScreen::new;

	@Override
	public void onInitializeClient() {
		LOGGER.info("(client) Loading " + MOD_NAME);

		Identifier menuId = BuiltInRegistries.MENU.getKey(VillagerViewer.VILLAGER_SCREEN_HANDLER);
		Registry.register(
				BuiltInClientRegistries.MENU_SCREEN,
				ResourceKey.create(ClientRegistries.MENU_SCREEN, menuId),
				SCREEN_CONSTRUCTOR
		);
		LOGGER.info("(client) Registered inventory screen for villagers");
	}
}
