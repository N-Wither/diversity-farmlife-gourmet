package net.aquiferic.farmlifegourmet.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.aquiferic.farmlifegourmet.content.PlateBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class PlateRenderer implements BlockEntityRenderer<PlateBlockEntity, PlateRenderer.State> {
    private final ItemModelResolver itemModels;

    public PlateRenderer(ItemModelResolver itemModels) {
        this.itemModels = itemModels;
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(PlateBlockEntity plate, State state, float partialTick, Vec3 camera,
            ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(plate, state, partialTick, camera, breakProgress);
        var ingredient = plate.contents();
        state.blockItem = ingredient.getItem() instanceof BlockItem;
        state.layers = ingredient.isEmpty() ? 0 : 1 + 4 * (ingredient.getCount() - 1)
            / Math.max(1, ingredient.getMaxStackSize() - 1);
        itemModels.updateForTopItem(state.ingredient, ingredient, ItemDisplayContext.FIXED,
            plate.getLevel(), null, (int) plate.getBlockPos().asLong());
    }

    @Override
    public void submit(State state, PoseStack poses, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.layers == 0 || state.ingredient.isEmpty()) return;
        for (int layer = 0; layer < state.layers; layer++) {
            poses.pushPose();
            double height = state.blockItem ? 0.23 + layer * 0.12 : 0.09 + layer * 0.055;
            poses.translate(0.5, height, 0.5);
            poses.rotateDegrees(Axis.YP, layer * 12);
            if (!state.blockItem) poses.rotateDegrees(Axis.XP, 90);
            poses.scale(0.65f, 0.65f, 0.65f);
            state.ingredient.submit(poses, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poses.popPose();
        }
    }

    public static final class State extends BlockEntityRenderState {
        private final ItemStackRenderState ingredient = new ItemStackRenderState();
        private boolean blockItem;
        private int layers;
    }
}
