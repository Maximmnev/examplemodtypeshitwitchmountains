package com.example.examplemod;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

// Subtopic: client-side model geometry and animation. This model supplies two articulated wings for player avatars.
public class Wingss extends EntityModel<AvatarRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(ExampleMod20.MODID, "player_wings"), "main");

    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public Wingss(ModelPart root) {
        super(root);
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
    }

    // Define two thin, feathered panels attached behind the avatar's torso.
    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation thickness = new CubeDeformation(0.04F);

        root.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(0.0F, -5.0F, 0.0F, 8.0F, 10.0F, 1.0F, thickness)
                        .addBox(1.0F, 5.0F, 0.0F, 2.0F, 5.0F, 1.0F, thickness)
                        .addBox(3.0F, 5.0F, 0.0F, 2.0F, 6.0F, 1.0F, thickness)
                        .addBox(5.0F, 4.0F, 0.0F, 2.0F, 6.0F, 1.0F, thickness)
                        .addBox(7.0F, 2.0F, 0.0F, 2.0F, 5.0F, 1.0F, thickness),
                PartPose.offset(1.5F, 11.0F, 2.0F));

        root.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(32, 0)
                        .addBox(-8.0F, -5.0F, 0.0F, 8.0F, 10.0F, 1.0F, thickness)
                        .addBox(-3.0F, 5.0F, 0.0F, 2.0F, 5.0F, 1.0F, thickness)
                        .addBox(-5.0F, 5.0F, 0.0F, 2.0F, 6.0F, 1.0F, thickness)
                        .addBox(-7.0F, 4.0F, 0.0F, 2.0F, 6.0F, 1.0F, thickness)
                        .addBox(-9.0F, 2.0F, 0.0F, 2.0F, 5.0F, 1.0F, thickness),
                PartPose.offset(-1.5F, 11.0F, 2.0F));

        return LayerDefinition.create(mesh, 64, 32);
    }

    // Animate a gentle mirrored flap using the interpolated avatar age.
    @Override
    public void setupAnim(AvatarRenderState state) {
        float flap = Mth.sin(state.ageInTicks * 0.25F) * 0.16F;
        this.leftWing.zRot = -0.12F + flap;
        this.rightWing.zRot = 0.12F - flap;
        this.leftWing.yRot = 0.12F + flap * 0.25F;
        this.rightWing.yRot = -0.12F - flap * 0.25F;
    }
}
