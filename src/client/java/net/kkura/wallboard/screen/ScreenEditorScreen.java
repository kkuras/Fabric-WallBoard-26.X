package net.kkura.wallboard.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ScreenEditorScreen extends Screen {

    private EditBox editWidget;

    public ScreenEditorScreen(Component title) {
        super(title);
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(null);
    }

    @Override
    protected void init() {

        Button saveWidget = Button.builder(Component.literal("Save"), (btn) -> {

            }).bounds(this.width / 2 - 100, this.height / 2 + 20, 98, 20).build();

    this.addRenderableWidget(saveWidget);

        Button exitWidget = Button.builder(Component.literal("Exit"), (btn) -> {
            Minecraft.getInstance().setScreen(null);
            }).bounds(this.width / 2 + 2, this.height / 2 + 20, 98, 20).build();

    this.addRenderableWidget(exitWidget);

        editWidget = new EditBox(this.font, this.width / 2 - 100, this.height / 2 - 10, 200, 20, Component.literal("TEXTO"));

    this.addRenderableWidget(editWidget);

    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);

        String titulo = "Screen Editor";
        graphics.text(this.font, titulo, this.width / 2 - this.font.width(titulo) / 2, this.height / 2 - 10 - this.font.lineHeight - 6, 0xFFFFFFFF, true);

    }
}
