package net.aquiferic.farmlifegourmet.content;

import net.aquiferic.farmlifegourmet.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public final class PlateBlockEntity extends BlockEntity {
    private final PlateInput input = new PlateInput();

    private final class PlateInput extends ItemStacksResourceHandler {
        private PlateInput() {
            super(1);
        }
        @Override
        public boolean isValid(int index, ItemResource resource) {
            return !isRemoved() && level instanceof ServerLevel && getBlockState().is(ModBlocks.PLATE.get())
                && super.isValid(index, resource);
        }

        @Override
        public int extract(int index, ItemResource resource, int amount, TransactionContext transaction) {
            return 0;
        }

        @Override
        protected void onContentsChanged(int index, ItemStack previousContents) {
            if (!isRemoved() && level instanceof ServerLevel server) syncContents(server);
        }

        private void loadStack(ItemStack stack) {
            stacks.set(0, stack);
        }
    }

    public PlateBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.PLATE_ENTITY.get(), pos, state);
    }

    public ItemStack contents() {
        var resource = input.getResource(0);
        return resource.isEmpty() ? ItemStack.EMPTY : resource.toStack((int) input.getAmountAsLong(0));
    }

    public ItemStacksResourceHandler itemInput() {
        return input;
    }

    void setContents(ItemStack stack) {
        input.set(0, ItemResource.of(stack), stack.getCount());
    }

    private void syncContents(ServerLevel level) {
        setChanged();
        var state = getBlockState();
        level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_CLIENTS);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        var stack = contents();
        if (!stack.isEmpty()) output.store("contents", ItemStack.CODEC, stack);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.input.loadStack(input.read("contents", ItemStack.CODEC).orElse(ItemStack.EMPTY));
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        var stack = contents();
        if (level instanceof ServerLevel server && !stack.isEmpty()) {
            Containers.dropItemStack(server, pos.getX(), pos.getY(), pos.getZ(), stack);
            setContents(ItemStack.EMPTY);
        }
    }
}
