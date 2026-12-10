package com.huziyang520.onlytpviolentbuild;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

public final class FabricConfig {
    private static final ModConfigSpec SPEC;
    private static final ModConfigSpec.BooleanValue ENABLED;
    private static final ModConfigSpec.ConfigValue<List<? extends String>> WHITELIST;
    private static final ModConfigSpec.ConfigValue<List<? extends String>> EXEMPT;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        ENABLED = builder.define("enabled", true);
        WHITELIST = builder.defineList("command_whitelist", Constants.DEFAULT_WHITELIST, () -> "", o -> o instanceof String);
        EXEMPT = builder.defineListAllowEmpty("exempt_players", List.<String>of(), () -> "", o -> o instanceof String);
        SPEC = builder.build();
    }

    private FabricConfig() {
    }

    public static void init() {
        ConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.LOCAL, SPEC);
    }

    public static boolean isEnabled() {
        return ENABLED.get();
    }

    public static List<String> whitelist() {
        return List.copyOf(WHITELIST.get());
    }

    public static List<String> exempt() {
        return List.copyOf(EXEMPT.get());
    }
}
