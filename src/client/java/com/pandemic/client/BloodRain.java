package com.pandemic.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.level.Level;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

import com.pandemic.Moon;
import com.pandemic.Pandemic;
import com.pandemic.Phase;

/** Corner notices for the devil moon and the current phase. */
public final class BloodRain {
	private BloodRain() { }

	public static void init() {
		HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Pandemic.id("devil_moon"), BloodRain::overlay);
	}

	private static void overlay(GuiGraphicsExtractor graphics, DeltaTracker delta) {
		Minecraft client = Minecraft.getInstance();
		if (client.player == null || client.level == null || client.level.dimension() != Level.OVERWORLD) return;
		graphics.text(client.font, "Phase " + Phase.current(client.level), 8, 32, 0xFFC8C8C8, true);
		if (Moon.isRainWarning(client.level)) {
			long seconds = (24000 - Moon.timeOfDay(client.level)) / 20;
			graphics.text(client.font, "⚠ Mặt trăng quỷ sẽ đến sau " + seconds + " giây", 8, 20, 0xFFC080FF, true);
		}
		if (Moon.isBloodRain(client.level)) {
			graphics.fill(0, 0, graphics.guiWidth(), graphics.guiHeight(), 0x18100020);
			graphics.text(client.font, "☾ NGÀY MẶT TRĂNG QUỶ", 8, 20, 0xFFB060FF, true);
		}
	}
}
