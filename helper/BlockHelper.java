
package neptune.helper;

import neptune.Utility;
import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

import java.util.ArrayList;
import java.util.List;


public class BlockHelper {
    public static int getX(final BlockPos pos) {
        return pos.getX();
    }

    public static int getY(final BlockPos pos) {
        return pos.getY();
    }

    public static int getZ(final BlockPos pos) {
        return pos.getZ();
    }

    public static List<BlockPos> getAdjacentBlockPositions(final int x, final int y, final int z, final char limit) {
        final ArrayList<BlockPos> positions = new ArrayList<>();
        for (char c = '\u0001'; c < limit; ++c) {
            for (int i = c * -1; i <= 0; --i) {
                for (char a = (char) i; a <= c; ++a) {
                    for (char a2 = (char) i; a2 <= c; ++a2) {
                        if (Math.abs(a) + Math.abs(i) + Math.abs(a2) == c && y + i > 0) {
                            positions.add(new BlockPos(x + a, y + i, z + a2));
                        }
                    }
                }
            }
        }
        return positions;
    }

    public static List<BlockPos> getSurroundingBlockPositions(final int x, final int y, final int z, final char limit) {
        final ArrayList<BlockPos> positions = new ArrayList<BlockPos>();
        for (char c = '\u0001'; c < limit; ++c) {
            int i;
            for (int n = i = c * -1; i <= c; ++i) {
                for (int j = n; j <= c; ++j) {
                    for (int k = n; k <= c; ++k) {
                        if (Math.abs(j) + Math.abs(i) + Math.abs(k) == c && y + i > 0) {
                            positions.add(new BlockPos(x + j, y + i, z + k));
                        }
                    }
                }
            }
        }
        return positions;
    }

    public static List<BlockPos> getBlockPositions(final int x, final int y, final int z, final char limit) {
        final ArrayList<BlockPos> positions = new ArrayList<BlockPos>();
        for (char c = '\u0001'; c < limit; ++c) {
            int i;
            for (int n = i = c * -1; i <= c; ++i) {
                for (int j = n; j <= c; ++j) {
                    for (int k = n; k <= c; ++k) {
                        if (y + i > 0) {
                            positions.add(new BlockPos(x + j, y + i, z + k));
                        }
                    }
                }
            }
        }
        return positions;
    }

    public static BlockPos getBlockPos(final double x, final double y, final double z) {
        return new BlockPos((x < 0.0) ? (x - 1.0) : x, y, (z < 0.0) ? (z - 1.0) : z);
    }

    public static int getBlockID(final BlockPos pos) {
        return Block.getIdFromBlock(Utility.getWorld().getBlockState(pos).getBlock());
    }

    public static int getBlockID(final int x, final int y, final int z) {
        return getBlockID(new BlockPos(x, y, z));
    }

    public static EnumFacing getFacingFromAngle(float f) {
        int n = 3;
        while (f < 0.0f) {
            f += 360.0f;
        }
        while (f >= 360.0f) {
            f -= 360.0f;
        }
        if (f > 45.0f) {
            if (f < 135.0f) {
                n = 4;
            } else if (f < 225.0f) {
                n = 2;
            } else if (f < 315.0f) {
                n = 5;
            }
        }
        return EnumFacing.values()[n];
    }
}
