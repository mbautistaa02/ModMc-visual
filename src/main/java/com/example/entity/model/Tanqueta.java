package com.example.entity.model;

import com.example.entity.TanquetaRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.Identifier;

public class Tanqueta extends EntityModel<TanquetaRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("modid", "tanqueta"), "main");
	private final ModelPart Todo;
	private final ModelPart Chasis;
	private final ModelPart TraxTrasera;
	private final ModelPart TraxFrontal;
	private final KeyframeAnimation forward;
	private final KeyframeAnimation backwards;

	public Tanqueta(ModelPart root) {
		super(root);
		this.Todo = root.getChild("Todo");
		this.Chasis = this.Todo.getChild("Chasis");
		this.TraxTrasera = this.Todo.getChild("TraxTrasera");
		this.TraxFrontal = this.Todo.getChild("TraxFrontal");
		this.forward = TanquetaAnimation.forward.bake(root);
		this.backwards = TanquetaAnimation.backwards.bake(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Todo = partdefinition.addOrReplaceChild("Todo", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Chasis = Todo.addOrReplaceChild("Chasis", CubeListBuilder.create().texOffs(0, 0).addBox(-25.0F, -22.1623F, -36.9635F, 50.0F, 28.0F, 49.0F, new CubeDeformation(0.0F))
				.texOffs(134, 139).addBox(-21.0F, -22.1623F, 11.4365F, 42.0F, 28.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(0, 77).addBox(-25.0F, 2.6377F, -11.1635F, 50.0F, 9.0F, 23.0F, new CubeDeformation(0.0F))
				.texOffs(0, 109).addBox(-21.0F, -4.3623F, 21.8365F, 42.0F, 10.0F, 25.0F, new CubeDeformation(0.0F))
				.texOffs(134, 109).addBox(-25.0F, -1.3623F, 29.8365F, 50.0F, 13.0F, 17.0F, new CubeDeformation(0.0F))
				.texOffs(0, 144).addBox(-25.0F, -15.3623F, -42.1635F, 50.0F, 20.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(146, 95).addBox(-25.0F, 5.6377F, -37.1635F, 50.0F, 6.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(0, 196).addBox(-25.0F, -14.3623F, -43.1635F, 50.0F, 19.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(108, 179).addBox(-25.0F, -1.3623F, 20.8365F, 50.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(198, 26).addBox(-25.0F, 3.6377F, 16.8365F, 50.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(198, 69).addBox(-25.0F, 1.6377F, 18.8365F, 50.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, -19.8377F, 3.1635F));

		Chasis.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 216).addBox(-25.0F, -3.5F, -1.5F, 50.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.1025F, -37.576F, -0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 226).addBox(-25.0F, -3.0F, -1.5F, 50.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0761F, 29.5409F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(212, 219).addBox(-25.0F, -3.0F, -1.5F, 50.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0761F, -11.4591F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(106, 228).addBox(-21.0F, -3.0F, -1.5F, 42.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0761F, 12.5409F, -0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(106, 219).addBox(-25.0F, -3.0F, -1.5F, 50.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0761F, -29.4591F, -0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(198, 17).addBox(-25.0F, -3.0F, -1.5F, 50.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.4333F, -38.1019F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(198, 45).addBox(-25.0F, -5.0F, -1.0F, 50.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.6604F, -39.2635F, -0.6632F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(108, 195).addBox(-21.0F, -7.5F, -4.5F, 42.0F, 15.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.6045F, 33.7004F, 1.0908F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube1_r1", CubeListBuilder.create().texOffs(0, 170).addBox(-21.0F, -7.0F, -6.0F, 42.0F, 14.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.5276F, 23.0484F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(226, 179).addBox(-21.0F, -7.0F, -1.0F, 42.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.1283F, 27.1221F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(198, 0).addBox(-25.0F, -7.5F, -1.0F, 50.0F, 15.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.4245F, 16.4435F, -0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(210, 195).addBox(-25.0F, -5.0F, -1.0F, 50.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3396F, -27.1635F, -0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(210, 207).addBox(-25.0F, -5.0F, -1.0F, 50.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3396F, 27.8365F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(198, 57).addBox(-25.0F, -5.0F, -1.0F, 50.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3396F, -14.1635F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(198, 33).addBox(-25.0F, -5.0F, -1.0F, 50.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3396F, -39.1635F, 0.6981F, 0.0F, 0.0F));

		Chasis.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(146, 77).addBox(-21.0F, -1.0F, -8.0F, 42.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.2079F, 38.554F, -0.48F, 0.0F, 0.0F));

		PartDefinition TraxTrasera = Todo.addOrReplaceChild("TraxTrasera", CubeListBuilder.create().texOffs(196, 228).addBox(-18.0F, -1.3247F, -0.7835F, 36.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, -6.6753F, -17.5165F));

		TraxTrasera.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(222, 273).addBox(-1.5F, -3.3304F, 5.5848F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, 0.2007F, 0.0229F, -0.0349F, 0.0F, 3.1416F));

		TraxTrasera.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(242, 158).addBox(-1.5F, -3.1178F, -6.6048F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(112, 144).addBox(-3.5F, -3.4599F, -3.4246F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, 0.2007F, 0.0229F, 0.0F, 0.0F, 3.1416F));

		TraxTrasera.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 235).addBox(-1.5F, -2.9177F, -6.5603F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(204, 273).addBox(-1.5F, -3.1299F, -6.6518F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, 0.2007F, 0.0229F, -1.5708F, 0.0F, -3.1416F));

		TraxTrasera.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(144, 274).addBox(-1.5F, -2.6582F, -6.7582F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(262, 74).addBox(-1.5F, -2.4582F, -6.0582F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, 0.2007F, 0.0229F, 0.7854F, 0.0F, 3.1416F));

		TraxTrasera.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(276, 273).addBox(-1.5F, -2.5418F, 5.6418F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 254).addBox(-1.5F, -2.5418F, -6.8582F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(18, 272).addBox(-3.5F, -3.5249F, -3.4183F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, 0.2007F, 0.0229F, -0.7854F, 0.0F, -3.1416F));

		TraxTrasera.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(168, 237).addBox(-3.5F, -3.4599F, -3.4246F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(42, 235).addBox(-1.5F, -3.1178F, -6.6048F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, 0.1705F, -0.0445F, -3.1416F, 0.0F, 0.0F));

		TraxTrasera.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(112, 158).addBox(-3.5F, -3.5249F, -3.4183F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(90, 274).addBox(-1.5F, -2.5418F, 5.6418F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(42, 254).addBox(-1.5F, -2.5418F, -6.8582F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, 0.1705F, -0.0445F, 2.3562F, 0.0F, 0.0F));

		TraxTrasera.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(168, 273).addBox(-1.5F, -3.3304F, 5.5848F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, 0.1705F, -0.0445F, 3.1067F, 0.0F, 0.0F));

		TraxTrasera.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(196, 236).addBox(-1.5F, -2.9177F, -6.5603F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(36, 272).addBox(-1.5F, -3.1299F, -6.6518F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, 0.1705F, -0.0445F, 1.5708F, 0.0F, 0.0F));

		TraxTrasera.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(108, 274).addBox(-1.5F, -2.6582F, -6.7582F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(168, 255).addBox(-1.5F, -2.4582F, -6.0582F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, 0.1705F, -0.0445F, -2.3562F, 0.0F, 0.0F));

		PartDefinition TraxFrontal = Todo.addOrReplaceChild("TraxFrontal", CubeListBuilder.create().texOffs(196, 232).addBox(-18.0F, -1.5917F, -0.7125F, 36.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 272).addBox(-28.0F, -3.5996F, -3.4628F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(242, 139).addBox(-26.0F, -3.2576F, -6.643F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, -6.4083F, 24.4125F));

		TraxFrontal.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(84, 256).addBox(-1.5F, -2.46F, -6.9515F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(72, 274).addBox(-1.5F, -2.46F, 5.5485F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(268, 123).addBox(-3.5F, -3.4431F, -3.5116F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, -0.1316F, 0.0856F, -0.7854F, 0.0F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(126, 256).addBox(-1.5F, -2.5515F, -6.14F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(126, 274).addBox(-1.5F, -2.7515F, -6.84F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, -0.1316F, 0.0856F, 0.7854F, 0.0F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(272, 228).addBox(-1.5F, -3.0061F, -6.66F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(238, 236).addBox(-1.5F, -2.7939F, -6.5684F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, -0.1316F, 0.0856F, -1.5708F, 0.0F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(108, 172).addBox(-1.5F, -3.3342F, 5.4608F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.5F, -0.1316F, 0.0856F, -0.0349F, 0.0F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(268, 109).addBox(-3.5F, -3.468F, -3.4484F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(84, 237).addBox(-1.5F, -3.1259F, -6.6286F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, -0.1316F, -0.0144F, 0.0F, 3.1416F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(260, 95).addBox(-3.5F, -3.5138F, -3.4409F, 2.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(252, 255).addBox(-1.5F, -2.5308F, -6.8808F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(258, 273).addBox(-1.5F, -2.5308F, 5.6192F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, -0.1316F, -0.0144F, -0.7854F, 3.1416F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(210, 255).addBox(-1.5F, -2.4808F, -6.0692F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F))
				.texOffs(240, 273).addBox(-1.5F, -2.6808F, -6.7692F, 8.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, -0.1316F, -0.0144F, 0.7854F, 3.1416F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(54, 272).addBox(-1.5F, -3.1061F, -6.66F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(126, 237).addBox(-1.5F, -2.8939F, -6.5684F, 8.0F, 6.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, -0.1316F, -0.0144F, -1.5708F, 3.1416F, 0.0F));

		TraxFrontal.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(186, 273).addBox(-1.5F, -3.3377F, 5.5608F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.5F, -0.1316F, -0.0144F, -0.0349F, 3.1416F, 0.0F));

		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void setupAnim(TanquetaRenderState state) {
		super.setupAnim(state);
		KeyframeAnimation ruedas = state.reversing ? this.backwards : this.forward;
		ruedas.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2.0F, 1000.0F);
	}
}