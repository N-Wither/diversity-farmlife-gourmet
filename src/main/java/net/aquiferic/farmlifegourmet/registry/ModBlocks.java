package net.aquiferic.farmlifegourmet.registry;

import java.util.function.Function;
import java.util.function.Supplier;

import net.aquiferic.farmlifegourmet.FarmLifeGourmet;
import net.aquiferic.farmlifegourmet.content.MugBlock;
import net.aquiferic.farmlifegourmet.content.PlateBlock;
import net.aquiferic.farmlifegourmet.content.PlateBlockEntity;
import net.aquiferic.farmlifegourmet.content.ServingBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

public final class ModBlocks {
    private static final DeferredRegister<BlockEntityType<?>> ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FarmLifeGourmet.MODID);
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FarmLifeGourmet.MODID);
    public static final DeferredBlock<MugBlock> MUG = BLOCKS.registerBlock("mug", MugBlock::new, p -> p.instabreak().sound(SoundType.GLASS).noOcclusion());
    public static final DeferredBlock<PlateBlock> PLATE = BLOCKS.registerBlock("plate", PlateBlock::new, p -> p.instabreak().sound(SoundType.GLASS).noOcclusion());
    public static final DeferredBlock<ServingBlock> SPAGHETTI_BOLOGNESE = serving("spaghetti_bolognese", ServingBlock::pasta);
    public static final DeferredBlock<ServingBlock> GREEN_TEA = serving("green_tea", ServingBlock::drink);
    public static final DeferredBlock<ServingBlock> HOT_CHOCOLATE = serving("hot_chocolate", ServingBlock::drink);
    public static final DeferredItem<BlockItem> PLATE_ITEM = ModRegistries.CONTENT.items().create("plate", p -> new BlockItem(PLATE.get(), p)).displayName("Plate").displayName("zh_cn", "盘子").register();
    public static final Supplier<BlockEntityType<PlateBlockEntity>> PLATE_ENTITY =
        ENTITIES.register("plate", () -> new BlockEntityType<>(PlateBlockEntity::new, PLATE.get()));

    private ModBlocks() {}

    private static DeferredBlock<ServingBlock> serving(String id, Function<ServingBlock.Properties, ServingBlock> factory) {
        return BLOCKS.registerBlock(id, factory,
            p -> p.instabreak().sound(SoundType.GLASS).noOcclusion()
                .overrideDescription("item." + FarmLifeGourmet.MODID + "." + id));
    }

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ENTITIES.register(bus);
        bus.addListener(ModBlocks::registerCapabilities);
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.Item.BLOCK, PLATE_ENTITY.get(), (plate, side) -> plate.itemInput());
    }
}
