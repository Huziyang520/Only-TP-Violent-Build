package com.huziyang520.onlytpviolentbuild;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(Constants.MOD_ID)
public final class OnlyTPViolentBuild {
    public OnlyTPViolentBuild(IEventBus bus, ModContainer container, Dist dist) {
        NeoConfig.init(container);
        Constants.LOG.info("Only TP Violent Build initialized");
        if (dist.isClient()) {
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        }
    }
}
