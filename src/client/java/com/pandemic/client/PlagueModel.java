package com.pandemic.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

import com.pandemic.Kind;
import com.pandemic.PlagueEntity;

public class PlagueModel extends EntityModel<PlagueState> {
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart armLeft;
	private final ModelPart armRight;
	private final ModelPart legLeft;
	private final ModelPart legRight;

	public PlagueModel(ModelPart root) {
		super(root);
		head = root.getChild("head");
		body = root.getChild("body");
		armLeft = root.getChild("arm_l");
		armRight = root.getChild("arm_r");
		legLeft = root.getChild("leg_l");
		legRight = root.getChild("leg_r");
	}

	public static LayerDefinition mesh() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F),
				PartPose.offset(0F, 0F, 0F));
		head.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(64, 0).addBox(-4.5F, -8.8F, -4.5F, 9F, 4F, 9F).texOffs(100, 0).addBox(-0.5F, -11F, -1F, 1F, 3F, 2F),
				PartPose.offset(0F, 0F, 0F));
		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 32).addBox(-4F, 0F, -2F, 8F, 12F, 4F),
				PartPose.offset(0F, 0F, 0F));
		body.addOrReplaceChild("plate", CubeListBuilder.create().texOffs(64, 16).addBox(-4.5F, 0F, -2.5F, 9F, 9F, 5F).texOffs(64, 0).addBox(-7F, -1F, -2F, 3F, 3F, 4F).texOffs(64, 0).addBox(4F, -1F, -2F, 3F, 3F, 4F),
				PartPose.offset(0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(32, 32).addBox(-3F, -2F, -2F, 4F, 13F, 4F),
				PartPose.offset(-5F, 2F, 0F));
		PartDefinition arm = root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(32, 32).addBox(-1F, -2F, -2F, 4F, 13F, 4F),
				PartPose.offset(5F, 2F, 0F));
		arm.addOrReplaceChild("cleaver", CubeListBuilder.create().texOffs(96, 32).addBox(0F, 9F, -3F, 2F, 2F, 4F).texOffs(64, 32).addBox(0.5F, 7F, -13F, 1F, 8F, 10F),
				PartPose.offset(0F, 0F, 0F));
		arm.addOrReplaceChild("club", CubeListBuilder.create().texOffs(96, 32).addBox(0F, 9F, -6F, 2F, 2F, 8F).texOffs(96, 32).addBox(-1F, 8F, -14F, 4F, 4F, 8F).texOffs(64, 0).addBox(-2F, 9.5F, -12F, 6F, 1F, 1F),
				PartPose.offset(0F, 0F, 0F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(48, 32).addBox(-2F, 0F, -2F, 4F, 12F, 4F),
				PartPose.offset(-2F, 12F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(48, 32).addBox(-2F, 0F, -2F, 4F, 12F, 4F),
				PartPose.offset(2F, 12F, 0F));
		PartDefinition lumps = body.addOrReplaceChild("lumps", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		lumps.addOrReplaceChild("l_0", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -6F, -3F, 6F, 6F, 6F),
				PartPose.offsetAndRotation(-6F, 0F, 1F, 0.2F, 0.5F, -0.6F));
		lumps.addOrReplaceChild("l_1", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -6F, -3F, 6F, 6F, 6F),
				PartPose.offsetAndRotation(6F, 1F, -1F, -0.3F, -0.6F, 0.7F));
		lumps.addOrReplaceChild("l_2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -7F, -3.5F, 7F, 7F, 7F),
				PartPose.offsetAndRotation(0F, -1F, 4F, -0.7F, 3.1F, 0.2F));
		lumps.addOrReplaceChild("l_3", CubeListBuilder.create().texOffs(32, 32).addBox(-1.5F, 0F, -1.5F, 3F, 11F, 3F),
				PartPose.offsetAndRotation(-5F, 7F, 0F, 0F, 0F, 0.9F));
		lumps.addOrReplaceChild("l_4", CubeListBuilder.create().texOffs(32, 32).addBox(-1.5F, 0F, -1.5F, 3F, 12F, 3F),
				PartPose.offsetAndRotation(5F, 6F, 1F, 0.5F, 0F, -1.1F));
		lumps.addOrReplaceChild("l_5", CubeListBuilder.create().texOffs(0, 64).addBox(-6F, -4F, -5F, 12F, 9F, 10F),
				PartPose.offsetAndRotation(0F, 7F, 1F, 0F, 0F, 0F));
		lumps.addOrReplaceChild("l_6", CubeListBuilder.create().texOffs(40, 70).addBox(-4F, -3F, -3F, 6F, 6F, 4F),
				PartPose.offsetAndRotation(-3F, 2F, -2F, 0F, 0F, 0F));
		lumps.addOrReplaceChild("l_7", CubeListBuilder.create().texOffs(64, 80).addBox(-3F, -3F, -4F, 7F, 7F, 8F),
				PartPose.offsetAndRotation(4F, 10F, 0F, 0F, 0F, 0F));
		lumps.addOrReplaceChild("l_8", CubeListBuilder.create().texOffs(20, 90).addBox(-4F, -4F, -2F, 8F, 8F, 6F),
				PartPose.offsetAndRotation(2F, 3F, 3F, 0F, 0F, 0F));
		PartDefinition tentacles = body.addOrReplaceChild("tentacles", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		PartDefinition t0 = tentacles.addOrReplaceChild("t_0", CubeListBuilder.create().texOffs(0, 80).addBox(-1.5F, -7F, -1.5F, 3F, 7F, 3F),
				PartPose.offsetAndRotation(-3F, 2F, 2F, 1.9F, -0.5F, 0F));
		PartDefinition m0 = t0.addOrReplaceChild("mid", CubeListBuilder.create().texOffs(24, 80).addBox(-1F, -7F, -1F, 2F, 7F, 2F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.5F, 0F, 0F));
		m0.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(40, 80).addBox(-0.5F, -8F, -0.5F, 1F, 8F, 1F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.6F, 0F, 0F));
		PartDefinition t1 = tentacles.addOrReplaceChild("t_1", CubeListBuilder.create().texOffs(0, 80).addBox(-1.5F, -7F, -1.5F, 3F, 7F, 3F),
				PartPose.offsetAndRotation(3F, 2F, 2F, 1.9F, 0.5F, 0F));
		PartDefinition m1 = t1.addOrReplaceChild("mid", CubeListBuilder.create().texOffs(24, 80).addBox(-1F, -7F, -1F, 2F, 7F, 2F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.5F, 0F, 0F));
		m1.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(40, 80).addBox(-0.5F, -8F, -0.5F, 1F, 8F, 1F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.6F, 0F, 0F));
		PartDefinition t2 = tentacles.addOrReplaceChild("t_2", CubeListBuilder.create().texOffs(0, 80).addBox(-1.5F, -7F, -1.5F, 3F, 7F, 3F),
				PartPose.offsetAndRotation(-2F, 7F, 2F, 1.4F, -1.0F, 0F));
		PartDefinition m2 = t2.addOrReplaceChild("mid", CubeListBuilder.create().texOffs(24, 80).addBox(-1F, -7F, -1F, 2F, 7F, 2F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.5F, 0F, 0F));
		m2.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(40, 80).addBox(-0.5F, -8F, -0.5F, 1F, 8F, 1F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.6F, 0F, 0F));
		PartDefinition t3 = tentacles.addOrReplaceChild("t_3", CubeListBuilder.create().texOffs(0, 80).addBox(-1.5F, -7F, -1.5F, 3F, 7F, 3F),
				PartPose.offsetAndRotation(2F, 7F, 2F, 1.4F, 1.0F, 0F));
		PartDefinition m3 = t3.addOrReplaceChild("mid", CubeListBuilder.create().texOffs(24, 80).addBox(-1F, -7F, -1F, 2F, 7F, 2F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.5F, 0F, 0F));
		m3.addOrReplaceChild("tip", CubeListBuilder.create().texOffs(40, 80).addBox(-0.5F, -8F, -0.5F, 1F, 8F, 1F),
				PartPose.offsetAndRotation(0F, -7F, 0F, 0.6F, 0F, 0F));
		body.addOrReplaceChild("stump_neck", CubeListBuilder.create().texOffs(40, 96).addBox(-2F, -2F, -2F, 4F, 2F, 4F).texOffs(64, 96).addBox(-0.5F, -4F, -0.5F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("stump_arm", CubeListBuilder.create().texOffs(40, 96).addBox(-2F, -2F, -2F, 3F, 4F, 4F).texOffs(64, 96).addBox(-2F, 2F, -0.5F, 1F, 4F, 1F),
				PartPose.offsetAndRotation(-4F, 2F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("stump_leg", CubeListBuilder.create().texOffs(40, 96).addBox(-2F, 0F, -2F, 4F, 3F, 4F).texOffs(64, 96).addBox(-0.5F, 3F, -0.5F, 1F, 3F, 1F),
				PartPose.offsetAndRotation(-2F, 12F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_spitter", CubeListBuilder.create().texOffs(64, 96).addBox(-3F, -1F, -7F, 6F, 6F, 4F).texOffs(0, 96).addBox(-4F, 2F, -4F, 8F, 5F, 3F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_pouncer", CubeListBuilder.create().texOffs(0, 96).addBox(-9F, 2F, -1F, 2F, 14F, 2F).texOffs(0, 96).addBox(7F, 2F, -1F, 2F, 14F, 2F).texOffs(0, 96).addBox(-9F, 15F, -8F, 2F, 2F, 8F).texOffs(0, 96).addBox(7F, 15F, -8F, 2F, 2F, 8F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_burrower", CubeListBuilder.create().texOffs(64, 0).addBox(-12F, 8F, -6F, 6F, 7F, 3F).texOffs(64, 0).addBox(6F, 8F, -6F, 6F, 7F, 3F).texOffs(0, 96).addBox(-5F, -1F, 1F, 10F, 6F, 5F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_webber", CubeListBuilder.create().texOffs(0, 96).addBox(-16F, 1F, 2F, 13F, 2F, 2F).texOffs(0, 96).addBox(3F, 1F, 2F, 13F, 2F, 2F).texOffs(0, 96).addBox(-14F, 6F, 3F, 11F, 2F, 2F).texOffs(0, 96).addBox(3F, 6F, 3F, 11F, 2F, 2F).texOffs(0, 96).addBox(-16F, 1F, 2F, 2F, 16F, 2F).texOffs(0, 96).addBox(14F, 1F, 2F, 2F, 16F, 2F).texOffs(0, 0).addBox(-4F, 4F, 3F, 8F, 8F, 7F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_leech", CubeListBuilder.create().texOffs(0, 96).addBox(-2F, -3F, -12F, 4F, 4F, 8F).texOffs(64, 96).addBox(-3F, -4F, -13F, 6F, 6F, 2F).texOffs(0, 96).addBox(-5F, 3F, 2F, 10F, 7F, 5F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_necro", CubeListBuilder.create().texOffs(64, 32).addBox(-1F, -14F, 3F, 2F, 16F, 2F).texOffs(0, 0).addBox(-3F, -20F, 1F, 6F, 6F, 6F).texOffs(64, 0).addBox(-7F, -9F, -1F, 2F, 8F, 2F).texOffs(64, 0).addBox(5F, -9F, -1F, 2F, 8F, 2F).texOffs(0, 96).addBox(-8F, 0F, -3F, 16F, 4F, 7F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_shocker", CubeListBuilder.create().texOffs(64, 0).addBox(-5F, -12F, 3F, 1F, 13F, 1F).texOffs(64, 0).addBox(4F, -12F, 3F, 1F, 13F, 1F).texOffs(64, 96).addBox(-6F, -14F, 2F, 3F, 3F, 3F).texOffs(64, 96).addBox(3F, -14F, 2F, 3F, 3F, 3F).texOffs(64, 0).addBox(-4F, 2F, 2F, 8F, 7F, 3F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_burner", CubeListBuilder.create().texOffs(96, 32).addBox(-6F, -6F, 2F, 4F, 9F, 4F).texOffs(96, 32).addBox(2F, -5F, 2F, 4F, 8F, 4F).texOffs(64, 96).addBox(-5F, -8F, 3F, 2F, 2F, 2F).texOffs(64, 96).addBox(3F, -7F, 3F, 2F, 2F, 2F).texOffs(64, 96).addBox(-4F, 3F, -3F, 8F, 4F, 1F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_phantom", CubeListBuilder.create().texOffs(0, 96).addBox(-7F, 0F, 3F, 14F, 20F, 1F).texOffs(0, 96).addBox(-6F, 20F, 3F, 3F, 6F, 1F).texOffs(0, 96).addBox(2F, 20F, 3F, 4F, 8F, 1F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		body.addOrReplaceChild("x_grappler", CubeListBuilder.create().texOffs(64, 96).addBox(-1F, -2F, -20F, 2F, 1F, 16F).texOffs(64, 96).addBox(-2F, -3F, -23F, 4F, 3F, 4F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	@Override
	public void setupAnim(PlagueState state) {
		super.setupAnim(state);
		float walk = state.walkAnimationPos * 0.7F;
		float power = state.walkAnimationSpeed;
		float age = state.ageInTicks;

		head.getChild("helmet").visible = (state.gear & PlagueEntity.HELMET) != 0;
		body.getChild("plate").visible = (state.gear & PlagueEntity.PLATE) != 0;
		armRight.getChild("cleaver").visible = (state.gear & PlagueEntity.CLEAVER) != 0;
		armRight.getChild("club").visible = (state.gear & PlagueEntity.CLUB) != 0;

		// Lurching walk with a twitching, tilted head.
		head.yRot += state.yRot * Mth.DEG_TO_RAD;
		head.xRot += state.xRot * Mth.DEG_TO_RAD;
		head.zRot += 0.25F + (Mth.sin(age * 0.13F) > 0.92F ? Mth.sin(age * 2.6F) * 0.5F : 0.0F);
		armLeft.xRot += -1.35F + Mth.sin(age * 0.11F) * 0.2F + Mth.cos(walk) * power * 0.5F;
		armRight.xRot += -0.9F + Mth.cos(age * 0.09F) * 0.2F - Mth.cos(walk) * power * 0.5F;
		legLeft.xRot += Mth.cos(walk) * power * 1.3F;
		legRight.xRot -= Mth.cos(walk) * power * 0.8F;

		Kind kind = Kind.values()[state.kind];
		armLeft.visible = kind != Kind.ONEARM;
		legLeft.visible = kind != Kind.ONELEG && kind != Kind.CRAWLER;
		legRight.visible = kind != Kind.CRAWLER;
		body.getChild("stump_arm").visible = kind == Kind.ONEARM;
		body.getChild("stump_leg").visible = kind == Kind.ONELEG || kind == Kind.CRAWLER;
		body.getChild("stump_neck").visible = kind == Kind.HEADLESS;
		body.getChild("lumps").visible = kind == Kind.FLESH;
		body.getChild("tentacles").visible = kind == Kind.TENTACLE;

		if (kind == Kind.HEADLESS) {
			// The head is carried in its own hands.
			head.y += 14.0F;
			head.z -= 8.0F;
			head.zRot += Mth.sin(age * 0.3F) * 0.15F;
			armLeft.xRot = -1.05F;
			armRight.xRot = -1.05F;
			armLeft.yRot = -0.25F;
			armRight.yRot = 0.25F;
		} else if (kind == Kind.ONELEG) {
			float hop = Mth.abs(Mth.sin(age * 0.45F)) * 4.0F * Math.min(1.0F, power * 2.0F);
			head.y -= hop;
			body.y -= hop;
			armLeft.y -= hop;
			armRight.y -= hop;
			legRight.y -= hop;
			legRight.x -= 2.0F;
		} else if (kind == Kind.CRAWLER) {
			// Half a body, dragging itself along by the arms.
			body.xRot = 1.45F;
			body.y = 19.0F;
			body.z = -5.0F;
			head.y = 18.0F;
			head.z = -7.0F;
			armLeft.y = armRight.y = 19.0F;
			armLeft.z = armRight.z = -4.0F;
			armLeft.xRot = -1.35F + Mth.sin(walk) * power;
			armRight.xRot = -1.35F - Mth.sin(walk) * power;
		} else if (kind == Kind.FLESH) {
			ModelPart lumps = body.getChild("lumps");
			for (int i = 0; i < 9; i++) {
				ModelPart lump = lumps.getChild("l_" + i);
				lump.xScale = lump.yScale = lump.zScale = 1.0F + Mth.sin(age * 0.2F + i * 1.3F) * 0.09F;
			}
		} else if (kind == Kind.TENTACLE) {
			ModelPart tentacles = body.getChild("tentacles");
			for (int i = 0; i < 4; i++) {
				ModelPart root = tentacles.getChild("t_" + i);
				ModelPart mid = root.getChild("mid");
				ModelPart tip = mid.getChild("tip");
				root.zRot += Mth.sin(age * 0.25F + i * 1.7F) * 0.35F;
				mid.xRot += Mth.sin(age * 0.33F + i) * 0.6F;
				tip.xRot += Mth.sin(age * 0.45F + i * 2.0F) * 0.8F;
				if (state.stab && i < 2) {
					// Whip forward over the shoulders and straighten out.
					root.xRot = -1.55F;
					mid.xRot = 0.0F;
					tip.xRot = 0.0F;
					root.yScale = 2.2F;
				}
			}
		}

		for (Kind other : Kind.values()) {
			if (other.ordinal() >= Kind.SPITTER.ordinal()) body.getChild("x_" + other.id).visible = other == kind;
		}
		if (kind == Kind.POUNCER) body.xRot += 0.45F;
		if (kind == Kind.BURROWER) {
			armLeft.xRot += Mth.sin(age * 0.5F) * 0.5F;
			armRight.xRot -= Mth.sin(age * 0.5F) * 0.5F;
		}
		if (kind == Kind.GRAPPLER) body.getChild("x_grappler").zScale = 1.0F + Mth.abs(Mth.sin(age * 0.2F)) * 0.6F;
		if (kind == Kind.WEBBER) body.getChild("x_webber").yRot = Mth.sin(age * 0.3F) * 0.12F;
	}
}
