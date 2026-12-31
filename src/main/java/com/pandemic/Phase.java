package com.pandemic;

import net.minecraft.world.level.Level;

/** The outbreak gets worse as days pass, event or no event. */
public final class Phase {
	private static final float[] HEALTH = {1.0F, 1.2F, 1.45F, 1.75F, 2.1F, 2.6F};
	private static final float[] DAMAGE = {1.0F, 1.1F, 1.25F, 1.4F, 1.6F, 1.9F};
	public static final int[] MUTANT_PERCENT = {0, 12, 28, 45, 60, 75};
	public static final int[] DAY_LIMIT = {3, 5, 8, 11, 14, 18};
	public static final int[] NIGHT_LIMIT = {8, 12, 17, 22, 28, 36};

	private Phase() { }

	public static int current(Level level) {
		long day = level.getOverworldClockTime() / 24000L;
		if (day <= 2) return 0;
		if (day <= 10) return 1;
		if (day <= 30) return 2;
		if (day <= 70) return 3;
		if (day <= 120) return 4;
		return 5;
	}

	public static float health(Level level) {
		return HEALTH[current(level)];
	}

	public static float damage(Level level) {
		return DAMAGE[current(level)];
	}

	public static String message(int phase) {
		String[] text = {"Dịch bệnh mới bùng phát.", "Lũ xác sống đang đông dần.", "Những biến thể đầu tiên lan rộng.",
				"Đột biến tăng mạnh.", "Thế giới gần như thất thủ.", "Giai đoạn cuối. Không còn đường lui."};
		return "§c§lPHASE " + phase + " §7- " + text[phase];
	}
}
