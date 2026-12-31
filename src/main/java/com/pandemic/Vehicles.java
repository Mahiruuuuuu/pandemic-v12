package com.pandemic;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public final class Vehicles {
	public static final EntityType<VehicleEntity> BICYCLE = register("bicycle", 0.9F, 0.9F, 0.75F);
	public static final EntityType<VehicleEntity> MOTORBIKE = register("motorbike", 1.0F, 1.0F, 0.7F);
	public static final EntityType<VehicleEntity> CAR = register("car", 1.9F, 1.1F, 0.55F);

	private Vehicles() { }

	private static EntityType<VehicleEntity> register(String name, float width, float height, float seat) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Pandemic.id(name));
		EntityType<VehicleEntity> type = EntityType.Builder.<VehicleEntity>of(VehicleEntity::new, MobCategory.MISC)
				.sized(width, height)
				.passengerAttachments(seat)
				.clientTrackingRange(10)
				.build(key);
		Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
		FabricDefaultAttributeRegistry.register(type, VehicleEntity.attributes());
		return type;
	}

	/** Loads the class, which registers everything. */
	public static void register() { }
}
