package net.kkura.wallboard.rendering.block;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;

public class ScreenBlockRenderState extends BlockEntityRenderState {

    private String text = "";
    private float fontSize = 1f;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public float getFontSize() {
        return fontSize;
    }

    public void setFontSize(float fontSize) {
        this.fontSize = fontSize;
    }
}
