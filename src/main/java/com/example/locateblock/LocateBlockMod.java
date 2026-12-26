package com.example.locateblock;

import com.example.locateblock.block.ModBlocks;
import com.example.locateblock.blockentity.ModBlockEntities;
import com.example.locateblock.peripheral.LocateBlockPeripheral;
import dan200.computercraft.api.peripheral.PeripheralCapability;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(LocateBlockMod.MOD_ID)
public class LocateBlockMod {

    public static final String MOD_ID = "locateblock";

    public LocateBlockMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlocks.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);

        modEventBus.addListener(this::registerCapabilities);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(ModBlocks.LOCATE_BLOCK_ITEM.get());
        }
    }

    private void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                PeripheralCapability.get(),
                ModBlockEntities.LOCATE_BLOCK_ENTITY.get(),
                (blockEntity, side) -> new LocateBlockPeripheral(blockEntity)
        );
    }
}
