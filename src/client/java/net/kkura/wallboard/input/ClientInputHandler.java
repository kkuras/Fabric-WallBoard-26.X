package net.kkura.wallboard.input;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.kkura.wallboard.block.ModBlocks;
import net.kkura.wallboard.keybind.ModKeyMappings;
import net.kkura.wallboard.screen.ScreenEditorScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.BlockHitResult;

public class ClientInputHandler {

    public static void register() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (ModKeyMappings.OPEN_EDITOR.consumeClick()) {
                if (client.player == null || client.level == null) {
                    continue;
                }

                if (client.hitResult instanceof BlockHitResult blockHit) {
                    var pos = blockHit.getBlockPos();

                    if (client.level.getBlockState(pos)
                            .is(ModBlocks.SCREEN_BLOCK)) {

                        openEditorScreen(client);
                    }
                }
            }
        });
    }

    private static void openEditorScreen(Minecraft client) {
        client.setScreen(
                new ScreenEditorScreen(
                        Component.literal("Wallboard Editor")
                )
        );
    }
}
