package com.pandemic.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class VehicleModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart parts;
	private final String[] wheels;

	public VehicleModel(ModelPart root, String... wheels) {
		super(root);
		this.parts = root;
		this.wheels = wheels;
	}

	public static LayerDefinition bicycle() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("wheel_f", CubeListBuilder.create().texOffs(0, 96).addBox(-0.5F, -6F, -3.3000000000000003F, 1F, 12F, 6.6000000000000005F).texOffs(0, 96).addBox(-0.5F, -3.3000000000000003F, -6F, 1F, 6.6000000000000005F, 12F).texOffs(128, 96).addBox(-0.7F, -1.5F, -1.5F, 1.4F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 18F, -10F, 0F, 0F, 0F));
		root.addOrReplaceChild("wheel_b", CubeListBuilder.create().texOffs(0, 96).addBox(-0.5F, -6F, -3.3000000000000003F, 1F, 12F, 6.6000000000000005F).texOffs(0, 96).addBox(-0.5F, -3.3000000000000003F, -6F, 1F, 6.6000000000000005F, 12F).texOffs(128, 96).addBox(-0.7F, -1.5F, -1.5F, 1.4F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 18F, 10F, 0F, 0F, 0F));
		root.addOrReplaceChild("frame", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 11F, -8F, 1F, 1F, 16F).texOffs(0, 0).addBox(-0.5F, 11F, 4F, 1F, 7F, 1F).texOffs(0, 0).addBox(-0.5F, 9F, -9F, 1F, 9F, 1F).texOffs(128, 96).addBox(-4F, 8F, -10F, 8F, 1F, 1F).texOffs(0, 160).addBox(-1.5F, 9.5F, 3F, 3F, 1.5F, 5F).texOffs(128, 96).addBox(-3F, 17F, -1F, 6F, 1F, 2F).texOffs(0, 0).addBox(-0.5F, 12F, -1F, 1F, 6F, 1F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition motorbike() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("wheel_f", CubeListBuilder.create().texOffs(0, 96).addBox(-1.5F, -5F, -2.75F, 3F, 10F, 5.5F).texOffs(0, 96).addBox(-1.5F, -2.75F, -5F, 3F, 5.5F, 10F).texOffs(128, 96).addBox(-1.7F, -1.5F, -1.5F, 3.4F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 19F, -11F, 0F, 0F, 0F));
		root.addOrReplaceChild("wheel_b", CubeListBuilder.create().texOffs(0, 96).addBox(-2.0F, -5F, -2.75F, 4F, 10F, 5.5F).texOffs(0, 96).addBox(-2.0F, -2.75F, -5F, 4F, 5.5F, 10F).texOffs(128, 96).addBox(-2.2F, -1.5F, -1.5F, 4.4F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 19F, 10F, 0F, 0F, 0F));
		root.addOrReplaceChild("frame", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, 12F, -7F, 6F, 6F, 14F).texOffs(0, 0).addBox(-2F, 10F, -6F, 4F, 3F, 7F).texOffs(0, 160).addBox(-2.5F, 11F, 1F, 5F, 2F, 9F).texOffs(128, 96).addBox(-2F, 17F, -4F, 4F, 4F, 7F).texOffs(128, 96).addBox(2F, 18F, 0F, 2F, 2F, 13F).texOffs(128, 96).addBox(-0.75F, 8F, -11F, 1.5F, 11F, 1.5F).texOffs(128, 96).addBox(-6F, 7F, -10F, 12F, 1F, 1F).texOffs(0, 224).addBox(-2F, 9F, -13F, 4F, 3F, 2F).texOffs(0, 0).addBox(-2F, 13F, 9F, 4F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition car() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("wheel_0", CubeListBuilder.create().texOffs(0, 96).addBox(-2.0F, -5F, -2.75F, 4F, 10F, 5.5F).texOffs(0, 96).addBox(-2.0F, -2.75F, -5F, 4F, 5.5F, 10F).texOffs(128, 96).addBox(-2.2F, -1.5F, -1.5F, 4.4F, 3F, 3F),
				PartPose.offsetAndRotation(-14F, 19F, -14F, 0F, 0F, 0F));
		root.addOrReplaceChild("wheel_1", CubeListBuilder.create().texOffs(0, 96).addBox(-2.0F, -5F, -2.75F, 4F, 10F, 5.5F).texOffs(0, 96).addBox(-2.0F, -2.75F, -5F, 4F, 5.5F, 10F).texOffs(128, 96).addBox(-2.2F, -1.5F, -1.5F, 4.4F, 3F, 3F),
				PartPose.offsetAndRotation(14F, 19F, -14F, 0F, 0F, 0F));
		root.addOrReplaceChild("wheel_2", CubeListBuilder.create().texOffs(0, 96).addBox(-2.0F, -5F, -2.75F, 4F, 10F, 5.5F).texOffs(0, 96).addBox(-2.0F, -2.75F, -5F, 4F, 5.5F, 10F).texOffs(128, 96).addBox(-2.2F, -1.5F, -1.5F, 4.4F, 3F, 3F),
				PartPose.offsetAndRotation(-14F, 19F, 14F, 0F, 0F, 0F));
		root.addOrReplaceChild("wheel_3", CubeListBuilder.create().texOffs(0, 96).addBox(-2.0F, -5F, -2.75F, 4F, 10F, 5.5F).texOffs(0, 96).addBox(-2.0F, -2.75F, -5F, 4F, 5.5F, 10F).texOffs(128, 96).addBox(-2.2F, -1.5F, -1.5F, 4.4F, 3F, 3F),
				PartPose.offsetAndRotation(14F, 19F, 14F, 0F, 0F, 0F));
		root.addOrReplaceChild("frame", CubeListBuilder.create().texOffs(0, 0).addBox(-12F, 17F, -22F, 24F, 3F, 44F).texOffs(0, 0).addBox(-14F, 11F, -22F, 28F, 7F, 12F).texOffs(0, 0).addBox(-14F, 12F, 12F, 28F, 6F, 10F).texOffs(0, 0).addBox(-14F, 11F, -10F, 3F, 7F, 22F).texOffs(0, 0).addBox(11F, 11F, -10F, 3F, 7F, 22F).texOffs(128, 160).addBox(-12F, 4F, -10F, 24F, 7F, 1F).texOffs(128, 96).addBox(-13F, 3F, -10F, 1F, 9F, 1F).texOffs(128, 96).addBox(12F, 3F, -10F, 1F, 9F, 1F).texOffs(128, 96).addBox(-13F, 3F, -10F, 26F, 1F, 1F).texOffs(0, 160).addBox(-9F, 13F, 2F, 8F, 3F, 7F).texOffs(0, 160).addBox(1F, 13F, 2F, 8F, 3F, 7F).texOffs(0, 160).addBox(-9F, 7F, 8F, 8F, 8F, 2F).texOffs(0, 160).addBox(1F, 7F, 8F, 8F, 8F, 2F).texOffs(0, 224).addBox(-12F, 12F, -23F, 5F, 3F, 1F).texOffs(0, 224).addBox(7F, 12F, -23F, 5F, 3F, 1F).texOffs(0, 0).addBox(-12F, 13F, 22F, 4F, 2F, 1F).texOffs(0, 0).addBox(8F, 13F, 22F, 4F, 2F, 1F).texOffs(128, 96).addBox(-14F, 16F, -23F, 28F, 2F, 1F).texOffs(128, 96).addBox(-14F, 16F, 22F, 28F, 2F, 1F).texOffs(0, 96).addBox(-4F, 8F, -8F, 7F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		for (String wheel : wheels) parts.getChild(wheel).xRot += state.walkAnimationPos * 1.2F;
	}
}
