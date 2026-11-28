package com.example.examplemod;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class WingsLayer extends RenderLayer<AvatarRenderState,
        PlayerModel> {

    // Subtopic: render layers and model composition. This layer draws the player's separate wing model.
    private final Wingss model;

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(ExampleMod20.MODID, "textures/entity/redpurplesomething.png");

    public WingsLayer(AvatarRenderer<AbstractClientPlayer> parent,
                      EntityModelSet models) {
        super(parent);

        this.model = new Wingss(models.bakeLayer(Wingss.LAYER_LOCATION));
    }

    // The former renderToBuffer path belonged to an older renderer API; 26.1 submits the model below.
    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, AvatarRenderState state, float yRot, float xRot) {
        if (!state.isInvisible && !state.isSpectator) {
            poseStack.pushPose();
            poseStack.translate(0.0D, 0.0D, 0.125D);




            this.model.setupAnim(state);
            submitNodeCollector.submitModel(this.model, state, poseStack, RenderTypes.entitySolid(TEXTURE),
                    lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor,
                    (ModelFeatureRenderer.CrumblingOverlay) null);
            poseStack.popPose();

        }

    }
}