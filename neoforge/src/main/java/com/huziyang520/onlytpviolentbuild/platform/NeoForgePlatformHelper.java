package com.huziyang520.onlytpviolentbuild.platform;

import com.huziyang520.onlytpviolentbuild.NeoConfig;
import com.huziyang520.onlytpviolentbuild.platform.services.IPlatformHelper;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

public final class NeoForgePlatformHelper implements IPlatformHelper {
    @Override
    public boolean isModEnabled() {
        return NeoConfig.isEnabled();
    }

    @Override
    public boolean isExempt(ServerPlayer player) {
        return NeoConfig.exempt().contains(player.getName().getString());
    }

    @Override
    public List<String> getCommandWhitelist() {
        return NeoConfig.whitelist();
    }
}
