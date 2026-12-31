package com.pandemic.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

import com.pandemic.Pandemic;
import com.pandemic.VehicleEntity;

public class VehicleRenderer extends MobRenderer<VehicleEntity, LivingEntityRenderState, VehicleModel> {
	private final Identifier texture;

	public VehicleRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer, String name, String... wheels) {
		super(context, new VehicleModel(context.bakeLayer(layer), wheels), 0.6F);
		texture = Pandemic.id("textures/entity/vehicle_" + name + ".png");
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return texture;
	}
}
