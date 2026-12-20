
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;

import neptune.helper.BlockHelper;
import neptune.mapping.MappingUtil;
import neptune.mapping.packets.C07Packet;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockPos;
import neptune.mapping.packets.C07ActionEnum;

import java.util.ArrayList;
import java.util.List;

import neptune.settings.IntegerSetting;

public class BaseFucker extends SimpleModule {
    public static IntegerSetting rangeSetting;
    public List<BlockPos> posList;

    static {
        BaseFucker.rangeSetting = new IntegerSetting("Range", 1, 5, 7);
    }

    public BaseFucker() {
        super(Category.WORLD, 100, 300);
        this.posList = new ArrayList<>();
    }

    @Override
    public void updateDelay() {
        for (BlockPos pos : this.posList) {
            MappingUtil.sendPacket(new C07Packet(C07ActionEnum.STOP_DESTROY_BLOCK, pos, EnumFacing.UP).packetDigging);
        }
        this.posList.clear();
        if (this.isEnabled()) {
            boolean b = false;
            for (final BlockPos blockPos : BlockHelper.getSurroundingBlockPositions((int) MappingUtil.getPosX(), (int) MappingUtil.getPosY(), (int) MappingUtil.getPrevPosZ(), (char) BaseFucker.rangeSetting.getValue())) {
                final int id = BlockHelper.getBlockID(blockPos);
                if (id == 26 || id == 355 || id == 122) {
                    MappingUtil.sendPacket(new C07Packet(C07ActionEnum.START_DESTROY_BLOCK, blockPos, EnumFacing.UP).packetDigging);
                    this.posList.add(blockPos);
                    b = true;
                }
            }
            if (b) {
                super.updateDelay();
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{BaseFucker.rangeSetting};
    }

    @Override
    public String getName() {
        return "Base Fucker";
    }
}
