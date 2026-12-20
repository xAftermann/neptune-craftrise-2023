
package neptune.modules.impl;

import java.util.ArrayList;
import java.util.List;

import neptune.modules.Category;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import neptune.helper.BlockHelper;
import neptune.helper.ESPHelper;
import neptune.helper.InventoryHelper;
import neptune.mapping.MappingUtil;
import neptune.NeptunePlayerController;
import neptune.Utility;
import neptune.settings.FloatSetting;
import neptune.settings.RunnableSetting;
import neptune.settings.Setting;

public class ChestAura extends SimpleModule {
    public static FloatSetting range;
    public List<TileEntity> chests;
    public RunnableSetting clearInteracts;

    static {
        ChestAura.range = new FloatSetting("Chest Range", 1.0f, 4.0f, 10.0f, 0.05f);
    }

    public ChestAura() {
        super(Category.PLAYER, 50, 500);
        this.chests = new ArrayList<>();
        this.clearInteracts = new RunnableSetting("Clear Interacts", new RClearChest(this));
    }

    @Override
    public void onDisable() {
        this.chests.clear();
        super.onDisable();
    }

    @Override
    public void onWorldChangeEvent() {
        this.chests.clear();
    }

    @Override
    public void updateDelay() {
        if (isEnabled() && Utility.getCurrentScreen() == null) {
            for (TileEntity tileEntity : Utility.getWorld().loadedTileEntityList) {
                if (ESPHelper.getESPHelper(Block.getIdFromBlock(tileEntity.getBlockType())) == ESPHelper.CHEST && !chests.contains(tileEntity)) {
                    BlockPos tilePos = tileEntity.getPos();
                    double xDiff = BlockHelper.getX(tilePos) - MappingUtil.getPosX();
                    double yDiff = BlockHelper.getY(tilePos) - MappingUtil.getPosY();
                    double zDiff = BlockHelper.getZ(tilePos) - MappingUtil.getPrevPosZ();
                    double distance = Math.sqrt(xDiff * xDiff + yDiff * yDiff + zDiff * zDiff);
                    if (distance <= ChestAura.range.getValue()) {
                        NeptunePlayerController.onPlayerRightClick(InventoryHelper.getCurrentItemStack(), tilePos, EnumFacing.UP, new Vec3(BlockHelper.getX(tilePos), BlockHelper.getY(tilePos), BlockHelper.getZ(tilePos)));
                        chests.add(tileEntity);
                        super.updateDelay();
                        break;
                    }
                }
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{clearInteracts, ChestAura.range};
    }

    @Override
    public String getName() {
        return "Chest Aura";
    }
}
