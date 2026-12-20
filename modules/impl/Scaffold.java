
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;

import java.util.List;

import net.minecraft.item.ItemStack;
import neptune.NeptunePlayerController;
import neptune.helper.InventoryHelper;
import neptune.helper.BlockHelper;
import neptune.mapping.MappingUtil;
import neptune.settings.IntegerSetting;
import neptune.settings.BooleanSetting;
import net.minecraft.util.BlockPos;

public class Scaffold extends Module {
    public static BooleanSetting autoSwing;
    public static IntegerSetting blockRange;
    public static int[] blackList;

    static {
        Scaffold.autoSwing = new BooleanSetting("Auto Swing", true);
        Scaffold.blockRange = new IntegerSetting("Block range", 1, 20, 50);
        Scaffold.blackList = new int[]{1, 3, 4, 5, 35, 159};
    }

    public Scaffold() {
        super(Category.PLAYER);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            final BlockPos blockPos = new BlockPos(MappingUtil.getPosX(), MappingUtil.getPosY() - 1.0, MappingUtil.getPrevPosZ());
            if (BlockHelper.getBlockID(blockPos) == 0) {
                final int itemInInventory = InventoryHelper.findItemInInventory(Scaffold.blackList);
                final int currentItemSlot = InventoryHelper.getCurrentItemSlot();
                if (itemInInventory > -1) {
                    final ItemStack mainInventorySlot = InventoryHelper.getMainInventorySlot(itemInInventory);
                    if (currentItemSlot != itemInInventory) {
                        InventoryHelper.setCurrentItemSlot(itemInInventory);
                        NeptunePlayerController.syncCurrentPlayItem0();
                    }
                    final List<BlockPos> adjacentBlockPositions = BlockHelper.getAdjacentBlockPositions(BlockHelper.getX(blockPos), BlockHelper.getY(blockPos), BlockHelper.getZ(blockPos), (char) Scaffold.blockRange.getValue());
                    for (final BlockPos adjacentPos : adjacentBlockPositions) {
                        if (MappingUtil.checkAdjacentAndPerformAction(mainInventorySlot, BlockHelper.getX(adjacentPos), BlockHelper.getY(adjacentPos), BlockHelper.getZ(adjacentPos))) {
                            break;
                        }
                    }
                    if (currentItemSlot != itemInInventory && Scaffold.autoSwing.enabled) {
                        InventoryHelper.setCurrentItemSlot(currentItemSlot);
                        NeptunePlayerController.syncCurrentPlayItem0();
                    }
                }
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Scaffold.autoSwing, Scaffold.blockRange};
    }

    @Override
    public String getName() {
        return "Scaffold";
    }
}
