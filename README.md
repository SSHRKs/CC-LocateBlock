## **[CurseForge](https://www.curseforge.com/minecraft/mc-mods/cc-locateblock)**  |  **[Modrinth](https://modrinth.com/mod/cc-locateblock)** - In moderation

# LocateBlock

LocateBlock is a utility mod for Minecraft 1.21.1 that provides precise block position and orientation data in the real world.

It is especially useful for mods and scripts that need to work with block coordinates, rotated structures, and Sable sub-levels.

## Features

- **World Position** — Get the block's actual world coordinates.
- **Block Center** — Get the exact center of a block.
- **Local Position** — Get raw coordinates inside a plot.
- **Sable Detection** — Check whether a block is on a Sable structure.
- **World Axes** — Get the real-world directions of the block's local axes.

## API Examples

### Get Block Position
```lua
local pos = locateblock.getBlockPosition()
print(pos.x, pos.y, pos.z)
```

### Get Block Center
```lua
local pos = locateblock.getBlockCenter()
print(pos.x, pos.y, pos.z)
```

### Check Sable Structure
```lua
if locateblock.isOnSubLevel() then
    print("Block is on a Sable structure!")
else
    print("Normal world")
end
```

### Get Local Position
```lua
local pos = locateblock.getLocalPosition()
print("Local:", pos.x, pos.y, pos.z)
```

### Get Block Axes
```lua
local axes = locateblock.getAxes()
print("East:", axes.east.x, axes.east.y, axes.east.z)
print("Up:", axes.up.x, axes.up.y, axes.up.z)
print("South:", axes.south.x, axes.south.y, axes.south.z)
```
