ş
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.mapping.packets.C07ActionEnum;
import neptune.mapping.packets.C07Packet;
import neptune.settings.Setting;
import neptune.settings.BooleanSetting;
import neptune.settings.IntegerSetting;
import neptune.helper.BlockHelper;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockPos;

import java.util.ArrayList;
import java.util.List;

public class Nuker extends SimpleModule {
    public static BooleanSetting rectangularMode;
    public static BooleanSetting singleMode;
    public static IntegerSetting range;
    public static IntegerSetting stopDelay;
    public List<NukerBlock> destroyedBlocks;

    static {
        Nuker.rectangularMode = new BooleanSetting("Rectangular Mode");
        Nuker.singleMode = new BooleanSetting("Single Mode", true);
        Nuker.range = new IntegerSetting("Range", 1, 3, 7);
        Nuker.stopDelay = new IntegerSetting("Stop Delay", 10, 500, 2000, 10);
    }

    public Nuker() {
        super(Category.WORLD, 100, 1000);
        this.destroyedBlocks = new ArrayList<>();
    }

    public boolean isBlockDestroyed(final BlockPos pos) {
        for (final NukerBlock nukerBlock : this.destroyedBlocks) {
            if (BlockHelper.getX(nukerBlock.pos) == BlockHelper.getX(pos) &&
                    BlockHelper.getY(nukerBlock.pos) == BlockHelper.getY(pos) &&
                    BlockHelper.getZ(nukerBlock.pos) == BlockHelper.getZ(pos)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            final List<BlockPos> positions = Nuker.rectangularMode.enabled ?
                    BlockHelper.getBlockPositions((int) MappingUtil.getPosX(), (int) MappingUtil.getPosY(), (int) MappingUtil.getPrevPosZ(), (char) Nuker.range.getValue()) :
                    BlockHelper.getSurroundingBlockPositions((int) MappingUtil.getPosX(), (int) MappingUtil.getPosY(), (int) MappingUtil.getPrevPosZ(), (char) Nuker.range.getValue());

            final long stopTime = NeptuneGUI.lastModuleOpen + Nuker.stopDelay.getValue();

            if (Nuker.singleMode.enabled) {
                for (int i = positions.size() - 1; i >= 0; --i) {
                    final BlockPos pos = positions.get(i);
                    if (BlockHelper.getBlockID(pos) != 0) {
                        if (!this.isBlockDestroyed(pos)) {
                            MappingUtil.sendPacket(new C07Packet(C07ActionEnum.START_DESTROY_BLOCK, pos, EnumFacing.UP).packetDigging);
                            this.destroyedBlocks.add(new NukerBlock(this, pos, stopTime));
                            super.updateDelay();
                        }
                        return;
                    }
                }
            } else {
                boolean blockDestroyed = false;
                for (final BlockPos pos : positions) {
                    if (BlockHelper.getBlockID(pos) != 0 && !this.isBlockDestroyed(pos)) {
                        MappingUtil.sendPacket(new C07Packet(C07ActionEnum.START_DESTROY_BLOCK, pos, EnumFacing.UP).packetDigging);
                        this.destroyedBlocks.add(new NukerBlock(this, pos, stopTime));
                        blockDestroyed = true;
                    }
                }
                if (blockDestroyed) {
                    super.updateDelay();
                }
            }
        }
    }

    @Override
    public void onRender2DEvent() {
        super.onRender2DEvent();
        for (int i = this.destroyedBlocks.size() - 1; i >= 0; --i) {
            if (this.destroyedBlocks.get(i).stopTime <= NeptuneGUI.lastModuleOpen) {
                MappingUtil.sendPacket(new C07Packet(C07ActionEnum.STOP_DESTROY_BLOCK, this.destroyedBlocks.get(i).pos, EnumFacing.UP).packetDigging);
                this.destroyedBlocks.remove(i);
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Nuker.rectangularMode, Nuker.singleMode, Nuker.range, Nuker.stopDelay};
    }

    @Override
    public String getName() {
        return "Nuker";
    }

    private static class NukerBlock {
        public BlockPos pos;
        public long stopTime;

        public NukerBlock(final Nuker nuker, final BlockPos pos, final long stopTime) {
            this.pos = pos;
            this.stopTime = stopTime;
        }
    }
}
