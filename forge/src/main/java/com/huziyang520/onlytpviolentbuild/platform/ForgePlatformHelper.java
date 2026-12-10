package com.huziyang520.onlytpviolentbuild.platform;

import com.huziyang520.onlytpviolentbuild.ForgeConfig;
import com.huziyang520.onlytpviolentbuild.platform.services.IPlatformHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.fml.loading.FMLPaths;

import java.util.List;

public final class ForgePlatformHelper implements IPlatformHelper {
    private final ForgeConfig config = new ForgeConfig(FMLPaths.CONFIGDIR.get());

    @Override
    public boolean isModEnabled() {
        return config.isModEnabled();
    }

    @Override
    public boolean isExempt(ServerPlayer player) {
        return config.isExempt(player.getName().getString());
    }

    @Override
    public List<String> getCommandWhitelist() {
        return config.getCommandWhitelist();
    }
}
