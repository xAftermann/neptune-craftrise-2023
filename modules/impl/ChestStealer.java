
package neptune.modules.impl;

import neptune.NeptunePlayerController;
import neptune.Utility;
import neptune.modules.Category;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.inventory.IInventory;

public class ChestStealer extends SimpleModule {
    public ChestStealer() {
        super(Category.WORLD, 10, 100);
    }

    @Override
    public void updateDelay() {
        if (isEnabled() && Utility.getCurrentScreen() instanceof GuiChest) {
            final GuiChest guiChest = (GuiChest) Utility.getCurrentScreen();
            IInventory inventory = guiChest.lowerChestInventory;
            int i;
            for (i = 0; i < inventory.getSizeInventory(); ++i) {
                if (inventory.getStackInSlot(i) != null) {
                    NeptunePlayerController.windowClick(guiChest.inventorySlots.windowId, i, 0, 1);
                    break;
                }
            }
            if (i == inventory.getSizeInventory()) {
                Utility.getPlayer().closeScreen();
            }
            super.updateDelay();
        }
    }

    @Override
    public String getName() {
        return "Chest Stealer";
    }
}
