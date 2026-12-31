package com.pandemic;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Six barrels: a short spin-up, then a round every tick. */
public class MinigunItem extends GunItem {
	private static final int MAGAZINE = 200;

	public MinigunItem(Item.Properties properties) {
		super(properties, true, MAGAZINE, 4.0F);
	}

	@Override
	protected Item ammo() {
		return Arsenal.MINIGUN_AMMO;
	}

	@Override
	public void onUseTick(Level level, LivingEntity user, ItemStack stack, int remaining) {
		if (!(user instanceof Player player)) return;
		if (stack.getDamageValue() >= MAGAZINE) {
			player.stopUsingItem();
			if (level instanceof ServerLevel server) reload(server, player, stack);
			return;
		}
		if (!(level instanceof ServerLevel server)) return;
		int held = 72000 - remaining;
		if (held < 20) {
			if (held % 5 == 0) {
				server.playSound(null, player.getX(), player.getY(), player.getZ(), Pandemic.SPIN, SoundSource.PLAYERS, 1.0F, 0.7F + held / 25.0F);
			}
			return;
		}
		shoot(server, player, stack);
	}
}
