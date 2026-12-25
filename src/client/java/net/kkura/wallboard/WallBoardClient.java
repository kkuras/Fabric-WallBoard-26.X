package net.kkura.wallboard;

import net.fabricmc.api.ClientModInitializer;
import net.kkura.wallboard.block.entity.ModBlocksEntities;
import net.kkura.wallboard.input.ClientInputHandler;
import net.kkura.wallboard.keybind.ModKeyMappings;
import net.kkura.wallboard.rendering.block.ScreenBlockRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class WallBoardClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        BlockEntityRenderers.register(
                ModBlocksEntities.SCREEN_BLOCK_ENTITY,
                ScreenBlockRenderer::new
        );

        ModKeyMappings.register();
        ClientInputHandler.register();

    }
}
