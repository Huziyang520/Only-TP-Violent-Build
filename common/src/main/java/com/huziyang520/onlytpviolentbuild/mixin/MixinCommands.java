package com.huziyang520.onlytpviolentbuild.mixin;

import com.huziyang520.onlytpviolentbuild.CommandGuard;
import com.huziyang520.onlytpviolentbuild.Constants;
import com.huziyang520.onlytpviolentbuild.util.ModMsg;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.ParseBox;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class)
public class MixinCommands {
    @Inject(method = "performCommand(Lnet/minecraft/commands/CommandSourceStack;Lnet/minecraft/commands/ParseBox$Result;Ljava/lang/String;)V", at = @At("HEAD"), cancellable = true)
    private static void onPerformCommand(CommandSourceStack source, ParseBox.Result parsed, String command, CallbackInfo ci) {
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        String root = rootOf(parsed);
        if (root == null || !CommandGuard.shouldBlock(player, root)) {
            return;
        }
        Constants.LOG.info("Blocked command \"{}\" from {}", root, player.getName().getString());
        player.sendSystemMessage(ModMsg.blocked(player));
        ci.cancel();
    }

    private static String rootOf(ParseBox.Result parsed) {
        String command = parsed.commandString();
        if (command == null) {
            return null;
        }
        String trimmed = command.trim();
        int space = trimmed.indexOf(' ');
        String root = space < 0 ? trimmed : trimmed.substring(0, space);
        if (root.startsWith("/")) {
            root = root.substring(1);
        }
        return root.isEmpty() ? null : root;
    }
}
