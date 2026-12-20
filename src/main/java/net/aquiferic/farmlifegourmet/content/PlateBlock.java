package net.aquiferic.farmlifegourmet.content;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class PlateBlock extends BaseEntityBlock {
    private static final VoxelShape SHAPE = box(1, 0, 1, 15, 2, 15);

    public PlateBlock(Properties properties) {
        super(properties);
    }

    @Override
    public PlateBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PlateBlockEntity(pos, state);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level.getBlockEntity(pos) instanceof PlateBlockEntity plate) || player.isSpectator()) {
            return InteractionResult.PASS;
        }
        var current = plate.contents();
        if (!current.isEmpty() && !ItemStack.isSameItemSameComponents(current, stack)) return InteractionResult.PASS;
        int count = Math.min(stack.getCount(), stack.getMaxStackSize() - current.getCount());
        if (count <= 0) return InteractionResult.PASS;
        if (level instanceof ServerLevel) {
            plate.setContents(stack.copyWithCount(current.getCount() + count));
            if (!player.hasInfiniteMaterials()) stack.shrink(count);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof PlateBlockEntity plate) || plate.contents().isEmpty()
                || player.isSpectator() || !player.getMainHandItem().isEmpty() || !player.getOffhandItem().isEmpty()) {
            return InteractionResult.PASS;
        }
        if (level instanceof ServerLevel) {
            var stack = plate.contents();
            plate.setContents(ItemStack.EMPTY);
            player.getInventory().placeItemBackInInventory(stack, net.minecraft.util.Prediction.SERVER_ONLY);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
        if (!(level.getBlockEntity(pos) instanceof PlateBlockEntity plate)) return 0;
        var stack = plate.contents();
        return stack.isEmpty() ? 0 : 1 + 14 * stack.getCount() / stack.getMaxStackSize();
    }
}
