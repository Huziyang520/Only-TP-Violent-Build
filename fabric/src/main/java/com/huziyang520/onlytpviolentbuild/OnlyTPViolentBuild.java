package com.huziyang520.onlytpviolentbuild;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class OnlyTPViolentBuild implements ModInitializer {
    @Override
    public void onInitialize() {
        if (FabricLoader.getInstance().isModLoaded("forgeconfigapiport")) {
            FabricConfig.init();
        }
        Constants.LOG.info("Only TP Violent Build initialized");
    }
}
