package com.example.locateblock.blockentity;

import com.example.locateblock.LocateBlockMod;
import com.example.locateblock.block.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, LocateBlockMod.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LocateBlockEntity>> LOCATE_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("locate_block", () ->
                    BlockEntityType.Builder.of(
                            LocateBlockEntity::new,
                            ModBlocks.LOCATE_BLOCK.get()
                    ).build(null)
            );
}
