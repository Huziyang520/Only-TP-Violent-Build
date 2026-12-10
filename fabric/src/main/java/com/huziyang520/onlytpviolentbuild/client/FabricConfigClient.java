package com.huziyang520.onlytpviolentbuild.client;

import com.huziyang520.onlytpviolentbuild.Constants;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class FabricConfigClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        if (FabricLoader.getInstance().isModLoaded("forgeconfigapiport")) {
            ConfigScreenFactoryRegistry.INSTANCE.register(Constants.MOD_ID);
        }
    }
}
