package com.iamkaf.battlepumpkins;

import com.iamkaf.battlepumpkins.client.BattlePumpkinsClient;
import net.fabricmc.api.ClientModInitializer;
//? if >=26.4 {
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
//?} else {
/*import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
*///?}
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

/** Fabric client entry point. */
public class BattlePumpkinsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BattlePumpkinsClient.registerRenderers(new BattlePumpkinsClient.RendererSink() {
            @Override
            public <T extends Entity> void register(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
                //? if >=26.4 {
                // 26.4 keeps entity renderers in a client registry keyed by entity type id.
                Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), provider);
                //?} else {
                /*EntityRendererRegistry.register(type, provider);
                *///?}
            }
        });
    }
}
