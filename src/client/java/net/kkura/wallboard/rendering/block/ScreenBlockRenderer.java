package net.kkura.wallboard.rendering.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.kkura.wallboard.block.entity.ScreenBlockEntity;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class ScreenBlockRenderer implements BlockEntityRenderer<ScreenBlockEntity, ScreenBlockRenderState> {

    private final Font font;

    public ScreenBlockRenderer(BlockEntityRendererProvider.Context context) {
        this.font = context.font();
    }

    @Override
    public ScreenBlockRenderState createRenderState() {
        return new ScreenBlockRenderState();
    }

    @Override
    public void extractRenderState(ScreenBlockEntity blockEntity, ScreenBlockRenderState state,
                                   float tickProgress, Vec3 cameraPos,
                                   ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, tickProgress, cameraPos, crumblingOverlay);

        state.setFacing(blockEntity.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING));
        state.setText(blockEntity.getText());
        state.setFontSize(blockEntity.getFontSize());
    }



    @Override
    public void submit(ScreenBlockRenderState state, PoseStack poseStack,
                       SubmitNodeCollector queue, CameraRenderState cameraState) {

        poseStack.pushPose();

        poseStack.translate(0.5, 0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(-state.getFacing().toYRot()));
        poseStack.translate(-0.5, 0, -0.5);

        poseStack.translate(0.5, 0.5, 1.01);
        poseStack.scale(1 / 18f, -1 / 18f, 1 / 18f);

        String text = state.getText();

        float width = this.font.width(text);

        queue.submitText(
                poseStack, -width / 2, -4f, Component.literal(text).getVisualOrderText(), false,
                Font.DisplayMode.SEE_THROUGH,
                state.lightCoords, 0xffffffff, 0, 0
        );

        poseStack.popPose();

    }
}
