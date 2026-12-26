package com.example.locateblock.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class LocateBlockEntity extends BlockEntity {

    public LocateBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.LOCATE_BLOCK_ENTITY.get(), pos, blockState);
    }

    public BlockPos getBlockPosition() {
        return this.getBlockPos();
    }
}
