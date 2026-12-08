
package com.example.entity.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class UnidadEnemiga extends EntityModel<LivingEntityRenderState> {

	private final ModelPart bb_main;

	public UnidadEnemiga(ModelPart root) {
		super(root);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();

		mesh.getRoot().addOrReplaceChild(
				"bb_main",
				CubeListBuilder.create()
						.texOffs(0, 0)
						.addBox(-9.0F, -28.0F, -1.0F, 10.0F, 28.0F, 2.0F),
				PartPose.offset(0.0F, 24.0F, 0.0F)
		);

		return LayerDefinition.create(mesh, 32, 32);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
	}
}
