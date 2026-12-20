
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.helper.BlockHelper;
import net.minecraft.util.BlockPos;
import neptune.mapping.MappingUtil;
import neptune.settings.FloatSetting;
import neptune.settings.IntegerSetting;

public class AntiVoid extends SimpleModule {
    public static IntegerSetting blockYDistance;
    public static FloatSetting distance;
    public double lastPosX;
    public double lastPosY;
    public double lastPosZ;

    static {
        AntiVoid.blockYDistance = new IntegerSetting("BlockY Distance", 0, 20, 100);
        AntiVoid.distance = new FloatSetting("Distance", 0.5f, 1.5f, 10.0f, 0.05f);
    }

    public AntiVoid() {
        super(Category.WORLD, 500, 2000);
    }

    @Override
    public void updateDelay() {
        if (isEnabled()) {
            final double currentPosY = (MappingUtil.getPosY() == (int) MappingUtil.getPosY()) ? (MappingUtil.getPosY() - 1.0) : MappingUtil.getPosY();
            if (MappingUtil.isOnGround()) {
                if (BlockHelper.getBlockID(new BlockPos(MappingUtil.getPosX(), currentPosY, MappingUtil.getPrevPosZ())) != 0) {
                    lastPosX = MappingUtil.getPosX();
                    lastPosZ = MappingUtil.getPosY();
                    lastPosY = MappingUtil.getPrevPosZ();
                }
            } else if (!Module.canMove() && lastPosZ - MappingUtil.getPosY() > AntiVoid.distance.getValue()) {
                BlockPos blockPos;
                int distanceFromBlockY;
                for (blockPos = new BlockPos(MappingUtil.getPosX(), currentPosY, MappingUtil.getPrevPosZ()), distanceFromBlockY = 0; distanceFromBlockY <= AntiVoid.blockYDistance.getValue() && BlockHelper.getBlockID(BlockHelper.getX(blockPos), BlockHelper.getY(blockPos) - distanceFromBlockY, BlockHelper.getZ(blockPos)) == 0; ++distanceFromBlockY) {
                }
                if (distanceFromBlockY == AntiVoid.blockYDistance.getValue() + 1) {
                    MappingUtil.setPositionAndRotation(lastPosX + 0.5, lastPosZ, lastPosY, MappingUtil.getRotationYaw(), MappingUtil.getRotationPitch());
                    super.updateDelay();
                }
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{AntiVoid.blockYDistance, AntiVoid.distance};
    }

    @Override
    public String getName() {
        return "Anti Void";
    }
}
