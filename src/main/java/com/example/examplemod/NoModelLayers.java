package com.example.examplemod;

import net.neoforged.api.distmarker.Dist;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.world.entity.player.PlayerModelType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = ExampleMod20.MODID, value = Dist.CLIENT)

public class NoModelLayers {


    // Attach the finished custom wings layer to each available player renderer.
    @SubscribeEvent
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerModelType type : event.getSkins()) {
            AvatarRenderer<AbstractClientPlayer> playerRenderer = event.getPlayerRenderer(type);
            if (playerRenderer != null) {
                playerRenderer.addLayer(new WingsLayer(playerRenderer, event.getEntityModels()));
            }
        }
    }

    // Keep the former layer constant as an alias so model and renderer share one location.
    public static final ModelLayerLocation MY_LAYER = Wingss.LAYER_LOCATION;

    // Register the wing model geometry so the client can bake it before rendering.
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Wingss.LAYER_LOCATION, Wingss::createBodyLayer);
    }












}

