package com.seigmannen.quarrymod.client;

import com.seigmannen.quarrymod.client.screen.QuarryScreen;
import com.seigmannen.quarrymod.menu.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class QuarryModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Kobler menytypen til skjermen, slik at klienten vet hvilken GUI den skal vise.
		// 26.4: skjermene ligger i et klientregister (MENU_SCREEN), som register nå tar inn.
		MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
				ModMenuTypes.QUARRY, QuarryScreen::new);
	}
}
