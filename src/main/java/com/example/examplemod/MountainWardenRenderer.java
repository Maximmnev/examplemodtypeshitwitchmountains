package com.example.examplemod;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.util.Mth;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

// Client-only renderer that draws the Mountain Warden in the world.
// It reuses the mod's existing custom model and pink/purple entity texture,
// avoiding the need to add a second model-layer definition or texture asset.
public class MountainWardenRenderer extends MobRenderer<MountainBossEntity, LivingEntityRenderState, Modelshit<MountainBossEntity>> {
    // Resource location for the texture already shipped with this mod.
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(ExampleMod20.MODID, "textures/entity/redpurplesomething.png");

    // Bake the existing model layer once when Minecraft creates this renderer.
    // The final value controls the renderer's ground shadow size.
    public MountainWardenRenderer(EntityRendererProvider.Context context) {
        super(context, new Modelshit<>(context.bakeLayer(Modelshit.LAYER_LOCATION)), 0.5F);
    }

    // The standard state supplies interpolated age values for the demo animation below.
    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    // Tell Minecraft which texture to bind when drawing the boss model.
    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }

    // Subtopics: matrices and rotation. Apply a small yaw sway through the render pose stack.
    @Override
    protected void setupRotations(LivingEntityRenderState state, PoseStack poseStack, float bodyRot, float scale) {
        super.setupRotations(state, poseStack, bodyRot, scale);
        float swayDegrees = Mth.sin(state.ageInTicks * 0.05F) * 2.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(swayDegrees));
    }

    // Subtopics: scaling, translation, and animation interpolation. Interpolated age drives a gentle pulse and bob.
    @Override
    protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
        super.scale(state, poseStack);
        float pulse = 1.0F + Mth.sin(state.ageInTicks * 0.1F) * 0.025F;
        poseStack.scale(pulse, pulse, pulse);
        poseStack.translate(0.0D, Mth.sin(state.ageInTicks * 0.1F) * 0.015D, 0.0D);
    }
}
