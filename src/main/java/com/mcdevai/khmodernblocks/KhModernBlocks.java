package com.mcdevai.khmodernblocks;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(KhModernBlocks.MODID)
public class KhModernBlocks {
    public static final String MODID = "kh_modern_blocks";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    // アスファルト: 石と同じくらいの硬さ。ツルハシで採掘する（ドロップは自分自身）
    public static final DeferredBlock<Block> ASPHALT = BLOCKS.registerSimpleBlock("asphalt",
            p -> p.mapColor(MapColor.COLOR_BLACK).strength(1.5f, 6.0f).requiresCorrectToolForDrops());
    public static final DeferredItem<BlockItem> ASPHALT_ITEM = ITEMS.registerSimpleBlockItem("asphalt", ASPHALT);

    public KhModernBlocks(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    // 建築ブロックのタブにアスファルトを入れる
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ASPHALT_ITEM);
        }
    }
}
