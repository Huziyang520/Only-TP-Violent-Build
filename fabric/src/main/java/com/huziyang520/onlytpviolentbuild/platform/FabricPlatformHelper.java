package com.huziyang520.onlytpviolentbuild.platform;

import com.huziyang520.onlytpviolentbuild.Constants;
import com.huziyang520.onlytpviolentbuild.FabricConfig;
import com.huziyang520.onlytpviolentbuild.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

public final class FabricPlatformHelper implements IPlatformHelper {
    private static final boolean HAS_CONFIG = FabricLoader.getInstance().isModLoaded("forgeconfigapiport");

    @Override
    public boolean isModEnabled() {
        return !HAS_CONFIG || FabricConfig.isEnabled();
    }

    @Override
    public boolean isExempt(ServerPlayer player) {
        return HAS_CONFIG && FabricConfig.exempt().contains(player.getName().getString());
    }

    @Override
    public List<String> getCommandWhitelist() {
        return HAS_CONFIG ? FabricConfig.whitelist() : Constants.DEFAULT_WHITELIST;
    }
}
