package com.pandemic;

import java.util.function.Supplier;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class VehicleItem extends Item {
	private final Supplier<EntityType<VehicleEntity>> vehicle;

	public VehicleItem(Item.Properties properties, Supplier<EntityType<VehicleEntity>> vehicle) {
		super(properties);
		this.vehicle = vehicle;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		if (context.getLevel() instanceof ServerLevel level) {
			vehicle.get().spawn(level, context.getClickedPos().relative(context.getClickedFace()), EntitySpawnReason.SPAWN_ITEM_USE);
			context.getItemInHand().shrink(1);
		}
		return InteractionResult.SUCCESS;
	}
}
