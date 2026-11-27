package com.example.examplemod;

import net.minecraft.client.renderer.entity.MobRenderer;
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

    // This model only needs the standard living-entity render state; no custom
    // animation values are required for the current simple boss behavior.
    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    // Tell Minecraft which texture to bind when drawing the boss model.
    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
