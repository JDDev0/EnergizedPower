package me.jddev0.ep;

import me.jddev0.ep.api.EPAPI;
import me.jddev0.ep.client.item.property.EPConditionalItemModelProperties;
import me.jddev0.ep.client.rendering.EPBlockEntityRenderers;
import me.jddev0.ep.client.rendering.EPEntityRenderers;
import me.jddev0.ep.config.ModConfigs;
import me.jddev0.ep.fluid.EPFluids;
import me.jddev0.ep.input.ModKeyBindings;
import me.jddev0.ep.integration.jei.EnergizedPowerJEIPlugin;
import me.jddev0.ep.integration.jei.EnergizedPowerJEIUtils;
import me.jddev0.ep.integration.rei.EnergizedPowerREIClientPlugin;
import me.jddev0.ep.integration.rei.EnergizedPowerREIUtils;
import me.jddev0.ep.loading.EnergizedPowerBookReloadListener;
import me.jddev0.ep.networking.ModMessagesClient;
import me.jddev0.ep.screen.*;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.FogEnvironment;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.extensions.common.IClientFluidExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSources;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.joml.Vector4f;

@Mod(value = EPAPI.MOD_ID, dist = Dist.CLIENT)
public class EnergizedPowerModClient {
    public EnergizedPowerModClient(IEventBus modEventBus) {
        modEventBus.addListener(this::onClientSetup);

        EPEntityRenderers.register(modEventBus);
        EPBlockEntityRenderers.register(modEventBus);

        modEventBus.addListener(this::onRegisterFluidModels);
        modEventBus.addListener(this::onRegisterClientExtensions);

        EPMenuScreens.register(modEventBus);

        EPConditionalItemModelProperties.register(modEventBus);

        modEventBus.addListener(this::loadBookPages);

        modEventBus.addListener(this::onRegisterClientPayloadHandlers);

        modEventBus.addListener(this::onKeyRegister);
    }

    public void onClientSetup(FMLClientSetupEvent event) {
        ModConfigs.registerConfigs(false);
    }

    public void onRegisterFluidModels(RegisterFluidModelsEvent event) {
        event.register(EPFluids.DIRTY_WATER,
                new FluidModel.Unbaked(
                        new Material(Identifier.withDefaultNamespace("block/water_still")),
                        new Material(Identifier.withDefaultNamespace("block/water_flow")),
                        null,
                        FluidTintSources.constant(0xC86F3900)
                ));

        event.register(EPFluids.LIQUID_XP,
                new FluidModel.Unbaked(
                        new Material(EPAPI.id("block/liquid_xp_still")),
                        new Material(EPAPI.id("block/liquid_xp_flow")),
                        null,
                        null
                ));
    }

    public void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluid(new IClientFluidExtensions() {
            @Override
            public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
                Vector3f fogColor = new Vector3f(100.f / 255.f, 50.f / 255.f, 0.f);
                fluidFogColor.x = fogColor.x;
                fluidFogColor.y = fogColor.y;
                fluidFogColor.z = fogColor.z;
            }

            @Override
            public void modifyFogRender(Camera camera, @Nullable FogEnvironment environment, float renderDistance, float partialTick, FogData fogData) {
                //TODO FIX
            }
        }, EPFluids.DIRTY_WATER.get());
    }

    public void loadBookPages(AddClientReloadListenersEvent event) {
        event.addListener(EPAPI.id("energized_power_book"), new EnergizedPowerBookReloadListener());
    }

    public void onRegisterClientPayloadHandlers(RegisterClientPayloadHandlersEvent event) {
        ModMessagesClient.register(event);
    }

    public void onKeyRegister(RegisterKeyMappingsEvent event) {
        event.register(ModKeyBindings.TELEPORTER_USE_KEY);
    }

    @EventBusSubscriber(modid = EPAPI.MOD_ID, value = Dist.CLIENT)
    public static class ClientGameEvents {
        @SubscribeEvent
        public static void onRecipesReceived(RecipesReceivedEvent event) {
            if(EnergizedPowerJEIUtils.isJEIAvailable()) {
                EnergizedPowerJEIPlugin.recipeMap = event.getRecipeMap();
            }

            if(EnergizedPowerREIUtils.isREIAvailable()) {
                EnergizedPowerREIClientPlugin.recipeMap = event.getRecipeMap();
            }
        }
    }
}
