package com.pandemic;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

/** Modest supplies for someone joining for the first time. */
public final class Kit {
	private Kit() { }

	public static void register() {
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			ServerPlayer player = handler.player;
			player.sendSystemMessage(Component.literal(Phase.message(Phase.current(server.overworld()))));
			if (player.getStats().getValue(Stats.CUSTOM.get(Stats.PLAY_TIME)) > 0) return;
			give(player, Items.STONE_SWORD, 1);
			give(player, Items.STONE_PICKAXE, 1);
			give(player, Items.STONE_AXE, 1);
			give(player, Items.LEATHER_CHESTPLATE, 1);
			give(player, Items.LEATHER_BOOTS, 1);
			give(player, Items.BREAD, 16);
			give(player, Items.TORCH, 32);
			give(player, Items.OAK_PLANKS, 32);
			give(player, Arsenal.PISTOL, 1);
			give(player, Arsenal.PISTOL_AMMO, 24);
		});
	}

	private static void give(ServerPlayer player, Item item, int count) {
		player.getInventory().add(new ItemStack(item, count));
	}
}
