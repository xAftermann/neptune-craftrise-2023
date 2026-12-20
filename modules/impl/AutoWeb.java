
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.NeptunePlayerController;
import net.minecraft.entity.Entity;
import neptune.helper.InventoryHelper;
import neptune.NeptuneGUI;
import neptune.mapping.MappingUtil;
import neptune.helper.BlockHelper;
import net.minecraft.util.BlockPos;
import net.minecraft.item.ItemStack;
import neptune.settings.ModeSetting;
import neptune.settings.BooleanSetting;

public class AutoWeb extends SimpleModule
{
    public static String name;
    public static BooleanSetting autoSwing;
    public static BooleanSetting click;
    public static ModeSetting type;
    public boolean placed;
    
    static {
        AutoWeb.name = "Auto Web";
        AutoWeb.autoSwing = new BooleanSetting("Auto Swing", true);
        AutoWeb.click = new BooleanSetting("Click " + AutoWeb.name);
        AutoWeb.type = new ModeSetting("Type", 1, ModeSetting.a("1x1x1", "1x2x1", "1x3x1", "Sphere", "3x3x3"));
    }
    
    public AutoWeb() {
        super(Category.COMBAT, 10, 50);
    }
    
    private void a(final ItemStack itemStack, final BlockPos blockPos, final int integer3, final int integer4, final int integer5) {
        if (MappingUtil.checkAdjacentAndPerformAction(itemStack, BlockHelper.getX(blockPos) + integer3, BlockHelper.getY(blockPos) + integer4, BlockHelper.getZ(blockPos) + integer5)) {
            this.placed = true;
        }
    }
    
    @Override
    public void updateDelay() {
        if (this.isEnabled() && NeptuneGUI.range <= 5.0 && NeptuneGUI.range >= 0.0) {
            final int itemInInventory = InventoryHelper.findItemInInventory(30);
            if (itemInInventory >= 0) {
                this.placed = false;
                final BlockPos blockPos = new BlockPos(MappingUtil.getPosX((Entity)NeptuneGUI.target), MappingUtil.getPosY((Entity)NeptuneGUI.target), MappingUtil.getPrevPosZ((Entity)NeptuneGUI.target));
                final int currentItemSlot = InventoryHelper.getCurrentItemSlot();
                if (currentItemSlot != itemInInventory) {
                    InventoryHelper.setCurrentItemSlot(itemInInventory);
                    NeptunePlayerController.syncCurrentPlayItem0();
                }
                final ItemStack mainInventorySlot = InventoryHelper.getMainInventorySlot(itemInInventory);
                if (AutoWeb.type.getSelectedIndex() == 4) {
                    for (int i = 0; i < 3; i = (byte)(i + 1)) {
                        for (int j = -1; j < 2; j = (byte)(j + 1)) {
                            for (int k = -1; k < 2; k = (byte)(k + 1)) {
                                this.a(mainInventorySlot, blockPos, j, i, k);
                            }
                        }
                    }
                }
                else {
                    for (int l = 0; l <= AutoWeb.type.getSelectedIndex(); l = (byte)(l + 1)) {
                        if (l == 0) {
                            this.a(mainInventorySlot, blockPos, 0, 0, 0);
                        }
                        else if (l == 1) {
                            this.a(mainInventorySlot, blockPos, 0, 1, 0);
                        }
                        else if (l == 2) {
                            this.a(mainInventorySlot, blockPos, 0, 2, 0);
                        }
                        else if (l == 3) {
                            this.a(mainInventorySlot, blockPos, 1, 1, 0);
                            this.a(mainInventorySlot, blockPos, -1, 1, 0);
                            this.a(mainInventorySlot, blockPos, 0, 1, 1);
                            this.a(mainInventorySlot, blockPos, 0, 1, -1);
                        }
                    }
                }
                if (currentItemSlot != itemInInventory && AutoWeb.autoSwing.enabled) {
                    InventoryHelper.setCurrentItemSlot(currentItemSlot);
                    NeptunePlayerController.syncCurrentPlayItem0();
                }
                if (this.placed) {
                    if (AutoWeb.click.enabled) {
                        this.onDisable();
                    }
                    else {
                        super.updateDelay();
                    }
                }
            }
        }
    }
    
    @Override
    public Setting[] getSettings() {
        return new Setting[] { AutoWeb.autoSwing, AutoWeb.click, AutoWeb.type };
    }
    
    @Override
    public String getName() {
        return AutoWeb.name;
    }
}
