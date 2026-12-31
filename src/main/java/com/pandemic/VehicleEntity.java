package com.pandemic;

import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/** Something to ride. Motorbikes and cars are found broken and need parts. */
public class VehicleEntity extends PathfinderMob {
	private static final EntityDataAccessor<Integer> FITTED =
			SynchedEntityData.defineId(VehicleEntity.class, EntityDataSerializers.INT);

	public VehicleEntity(EntityType<? extends VehicleEntity> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder attributes() {
		return Mob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 80.0)
				.add(Attributes.MOVEMENT_SPEED, 0.2)
				.add(Attributes.STEP_HEIGHT, 1.1)
				.add(Attributes.SAFE_FALL_DISTANCE, 10.0)
				.add(Attributes.KNOCKBACK_RESISTANCE, 0.8);
	}

	private Item[] parts() {
		if (getType() == Vehicles.MOTORBIKE) return new Item[] {Arsenal.WHEEL, Arsenal.ENGINE, Arsenal.TOOLBOX};
		if (getType() == Vehicles.CAR) return new Item[] {Arsenal.WHEEL, Arsenal.ENGINE, Arsenal.BATTERY, Arsenal.TOOLBOX};
		return new Item[0];
	}

	public boolean isRepaired() {
		return entityData.get(FITTED) == (1 << parts().length) - 1;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(FITTED, 0);
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putInt("Fitted", entityData.get(FITTED));
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		entityData.set(FITTED, input.getIntOr("Fitted", 0));
	}

	@Override
	protected void registerGoals() { }

	@Override
	public boolean removeWhenFarAway(double distance) {
		return false;
	}

	@Override
	protected InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack held = player.getItemInHand(hand);
		if (getType() == Vehicles.BICYCLE && player.isShiftKeyDown()) {
			if (!level().isClientSide()) {
				player.getInventory().add(new ItemStack(Arsenal.BICYCLE));
				discard();
			}
			return InteractionResult.SUCCESS;
		}
		if (!isRepaired()) {
			if (!level().isClientSide() && hand == InteractionHand.MAIN_HAND) repair(player, held);
			return InteractionResult.SUCCESS;
		}
		if (!level().isClientSide() && !isVehicle()) player.startRiding(this);
		return InteractionResult.SUCCESS;
	}

	private void repair(Player player, ItemStack held) {
		Item[] parts = parts();
		int fitted = entityData.get(FITTED);
		for (int i = 0; i < parts.length; i++) {
			if ((fitted & (1 << i)) != 0 || !held.is(parts[i])) continue;
			if (!player.isCreative()) held.shrink(1);
			entityData.set(FITTED, fitted | (1 << i));
			level().playSound(null, getX(), getY(), getZ(), Pandemic.RELOAD, SoundSource.NEUTRAL, 1.0F, 0.7F);
			player.sendOverlayMessage(Component.literal(isRepaired() ? "§aĐã sửa xong! Chuột phải để lái." : "§eĐã lắp thêm một bộ phận."));
			return;
		}
		StringBuilder missing = new StringBuilder("§cCần sửa: ");
		for (int i = 0; i < parts.length; i++) {
			if ((fitted & (1 << i)) == 0) missing.append(new ItemStack(parts[i]).getHoverName().getString()).append(", ");
		}
		player.sendOverlayMessage(Component.literal(missing.substring(0, missing.length() - 2)));
	}

	@Override
	public LivingEntity getControllingPassenger() {
		return getFirstPassenger() instanceof Player player && isRepaired() ? player : null;
	}

	@Override
	protected void tickRidden(Player rider, Vec3 input) {
		super.tickRidden(rider, input);
		// Steer towards where the rider looks.
		float turn = net.minecraft.util.Mth.wrapDegrees(rider.getYRot() - getYRot());
		float step = getType() == Vehicles.CAR ? 6.0F : 9.0F;
		float yaw = getYRot() + Math.max(-step, Math.min(step, turn));
		setYRot(yaw);
		yRotO = yaw;
		setYBodyRot(yaw);
		setYHeadRot(yaw);
	}

	@Override
	protected Vec3 getRiddenInput(Player rider, Vec3 input) {
		float forward = rider.zza;
		return new Vec3(0, 0, forward < 0 ? forward * 0.35F : forward);
	}

	@Override
	protected float getRiddenSpeed(Player rider) {
		if (getType() == Vehicles.MOTORBIKE) return 0.34F;
		if (getType() == Vehicles.CAR) return 0.3F;
		return 0.19F;
	}

	@Override
	public void tick() {
		super.tick();
		if (!level().isClientSide() && getType() != Vehicles.BICYCLE && isVehicle() && tickCount % 9 == 0) {
			level().playSound(null, getX(), getY(), getZ(), Pandemic.ENGINE, SoundSource.NEUTRAL, 0.8F,
					getType() == Vehicles.MOTORBIKE ? 1.3F : 0.9F);
		}
	}
}
