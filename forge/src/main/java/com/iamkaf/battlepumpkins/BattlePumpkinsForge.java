package com.iamkaf.battlepumpkins;

import com.iamkaf.battlepumpkins.client.BattlePumpkinsClient;
import com.iamkaf.konfig.forge.api.v1.KonfigForgeClientScreens;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;
//? if >=26.4 {
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
//?} else {
/*import net.minecraftforge.client.event.EntityRenderersEvent;
*///?}

@Mod(Constants.MOD_ID)
public class BattlePumpkinsForge {
    public BattlePumpkinsForge(FMLJavaModLoadingContext context) {
        BattlePumpkinsMod.init();
        EntityAttributeCreationEvent.BUS.addListener(event -> BattlePumpkinsMod.registerAttributes(event::put));
        if (FMLLoader.getDist().isClient()) {
            KonfigForgeClientScreens.register(Constants.MOD_ID);
            //? if >=26.4 {
            // Forge 26.4 freezes client registries before mods load and fires no register event for them.
            FMLClientSetupEvent.getBus(context.getModBusGroup()).addListener(event -> event.enqueueWork(BattlePumpkinsForge::registerRenderers));
            //?} else {
            /*EntityRenderersEvent.RegisterRenderers.BUS.addListener(event -> BattlePumpkinsClient.registerRenderers(new BattlePumpkinsClient.RendererSink() {
                @Override
                public <T extends Entity> void register(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
                    event.registerEntityRenderer(type, provider);
                }
            }));
            *///?}
        }
    }

    //? if >=26.4 {
    @SuppressWarnings("deprecation")
    private static void registerRenderers() {
        MappedRegistry<EntityRendererProvider<?>> renderers = (MappedRegistry<EntityRendererProvider<?>>) BuiltInClientRegistries.ENTITY_RENDERER;
        renderers.unfreeze();
        BattlePumpkinsClient.registerRenderers(new BattlePumpkinsClient.RendererSink() {
            @Override
            public <T extends Entity> void register(EntityType<? extends T> type, EntityRendererProvider<T> provider) {
                Registry.register(renderers, BuiltInRegistries.ENTITY_TYPE.getKey(type), provider);
            }
        });
        renderers.freeze();
    }
    //?}
}
