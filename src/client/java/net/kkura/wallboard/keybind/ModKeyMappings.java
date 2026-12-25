package net.kkura.wallboard.keybind;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.kkura.wallboard.WallBoard;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class ModKeyMappings {


    public static KeyMapping OPEN_EDITOR;

    public static void register() {

        KeyMapping.Category category =
                KeyMapping.Category.register(
                        Identifier.fromNamespaceAndPath(
                                WallBoard.MOD_ID,
                                "wallboard"
                        )
                );

        OPEN_EDITOR = KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.wallboard.open_editor",
                        InputConstants.Type.KEYSYM,
                        InputConstants.KEY_K,
                        category
                )
        );


    }
}
