package com.example.locateblock.peripheral;

import com.example.locateblock.blockentity.LocateBlockEntity;
import dan200.computercraft.api.lua.LuaException;
import dan200.computercraft.api.lua.LuaFunction;
import dan200.computercraft.api.peripheral.IPeripheral;
import dev.ryanhcode.sable.companion.SableCompanion;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class LocateBlockPeripheral implements IPeripheral {

    private final LocateBlockEntity blockEntity;

    public LocateBlockPeripheral(LocateBlockEntity blockEntity) {
        this.blockEntity = blockEntity;
    }

    @Override
    public String getType() {
        return "LocateBlock";
    }

    @LuaFunction(mainThread = true)
    public final Map<String, Object> getBlockPosition() throws LuaException {
        Level level = level();
        BlockPos pos = blockEntity.getBlockPos();

        Map<String, Object> result = new HashMap<>();
        if (isOnSubLevel(level, pos)) {
            Vec3 global = toGlobal(level, Vec3.atCenterOf(pos));
            result.put("x", global.x);
            result.put("y", global.y);
            result.put("z", global.z);
            result.put("onSubLevel", true);
        } else {
            result.put("x", pos.getX());
            result.put("y", pos.getY());
            result.put("z", pos.getZ());
            result.put("onSubLevel", false);
        }
        return result;
    }

    @LuaFunction(mainThread = true)
    public final Map<String, Object> getBlockCenter() throws LuaException {
        Level level = level();
        Vec3 global = toGlobal(level, Vec3.atCenterOf(blockEntity.getBlockPos()));
        return vec(global);
    }

    @LuaFunction(mainThread = true)
    public final Map<String, Object> getLocalPosition() {
        BlockPos pos = blockEntity.getBlockPos();
        Map<String, Object> result = new HashMap<>();
        result.put("x", pos.getX());
        result.put("y", pos.getY());
        result.put("z", pos.getZ());
        return result;
    }

    @LuaFunction(mainThread = true)
    public final boolean isOnSubLevel() throws LuaException {
        return isOnSubLevel(level(), blockEntity.getBlockPos());
    }

    @LuaFunction(mainThread = true)
    public final Map<String, Object> getAxes() throws LuaException {
        Level level = level();
        Vec3 center = Vec3.atCenterOf(blockEntity.getBlockPos());
        Vec3 origin = toGlobal(level, center);

        Map<String, Object> result = new HashMap<>();
        result.put("east", vec(toGlobal(level, center.add(1, 0, 0)).subtract(origin)));
        result.put("up", vec(toGlobal(level, center.add(0, 1, 0)).subtract(origin)));
        result.put("south", vec(toGlobal(level, center.add(0, 0, 1)).subtract(origin)));
        return result;
    }

    private Level level() throws LuaException {
        Level level = blockEntity.getLevel();
        if (level == null) {
            throw new LuaException("The block is not in the world.");
        }
        return level;
    }

    private static boolean isOnSubLevel(Level level, BlockPos pos) {
        return SableCompanion.INSTANCE.getContaining(level, pos) != null;
    }

    private static Vec3 toGlobal(Level level, Vec3 position) {
        return SableCompanion.INSTANCE.projectOutOfSubLevel(level, position);
    }

    private static Map<String, Object> vec(Vec3 v) {
        Map<String, Object> m = new HashMap<>();
        m.put("x", v.x);
        m.put("y", v.y);
        m.put("z", v.z);
        return m;
    }

    @Override
    public boolean equals(@Nullable IPeripheral other) {
        return other instanceof LocateBlockPeripheral o && blockEntity == o.blockEntity;
    }
}
