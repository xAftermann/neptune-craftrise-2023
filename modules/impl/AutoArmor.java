
package neptune.modules.impl;

import neptune.modules.Category;
import net.minecraft.item.ItemStack;
import neptune.NeptunePlayerController;
import neptune.mapping.MappingUtil;
import net.minecraft.item.Item;
import neptune.helper.InventoryHelper;
import neptune.Utility;

public class AutoArmor extends SimpleModule {
    public static int[] helmetItems;
    public static int[] chestplateItems;
    public static int[] leggingsItems;
    public static int[] bootsItems;
    public byte currentSlot;

    static {
        AutoArmor.helmetItems = new int[]{565, 310, 306, 302, 314, 298};
        AutoArmor.chestplateItems = new int[]{566, 311, 307, 303, 315, 299};
        AutoArmor.leggingsItems = new int[]{567, 312, 308, 304, 316, 300};
        AutoArmor.bootsItems = new int[]{568, 313, 309, 305, 317, 301};
    }

    public AutoArmor() {
        super(Category.PLAYER, 10, 100);
    }

    @Override
    public void onEnable() {
        this.currentSlot = -1;
        super.onEnable();
    }

    @Override
    public void updateDelay() {
        if (isEnabled() && Utility.getCurrentScreen() == null) {
            if (currentSlot < 3) {
                currentSlot++;
            } else {
                currentSlot = 0;
            }
            final ItemStack currentArmorSlot = InventoryHelper.getArmorInventorySlot(3 - currentSlot);
            int currentItemID = 0;
            if (currentArmorSlot != null) {
                currentItemID = Item.getIdFromItem(currentArmorSlot.getItem());
            }
            int[] targetItems;
            if (currentSlot == 0) {
                targetItems = AutoArmor.helmetItems;
            } else if (currentSlot == 1) {
                targetItems = AutoArmor.chestplateItems;
            } else if (currentSlot == 2) {
                targetItems = AutoArmor.leggingsItems;
            } else {
                targetItems = AutoArmor.bootsItems;
            }
            if (targetItems[0] != currentItemID || (currentArmorSlot != null && currentArmorSlot.isItemEnchanted())) {
                int targetIndex = -1;
                int currentEnchantmentStatus = 0;
                if (currentItemID > 0) {
                    currentEnchantmentStatus = (currentArmorSlot.isItemEnchanted() ? 1 : 0);
                }
                int i;
                for (i = 0; i < targetItems.length; i++) {
                    if (currentItemID == targetItems[i]) {
                        currentItemID = i;
                        break;
                    }
                }
                if (i == targetItems.length) {
                    currentItemID = 6;
                }
                for (int j = 0; j < 36; j++) {
                    final ItemStack mainInventorySlot = InventoryHelper.getMainInventorySlot(j);
                    if (mainInventorySlot != null) {
                        final int currentInventoryItemID = Item.getIdFromItem(mainInventorySlot.getItem());
                        int k = 0;
                        while (k < targetItems.length) {
                            if (currentInventoryItemID == targetItems[k]) {
                                final boolean currentInventoryItemEnchantmentStatus = mainInventorySlot.isItemEnchanted();
                                if (k < currentItemID || (k == currentItemID && currentInventoryItemEnchantmentStatus && currentEnchantmentStatus == 0)) {
                                    targetIndex = j;
                                    currentItemID = k;
                                    currentEnchantmentStatus = (currentInventoryItemEnchantmentStatus ? 1 : 0);
                                    break;
                                }
                                break;
                            } else {
                                k++;
                            }
                        }
                        if (currentItemID == 0 && currentEnchantmentStatus != 0) {
                            break;
                        }
                    }
                }
                if (targetIndex != -1) {
                    NeptunePlayerController.windowClick(MappingUtil.getInventoryContainer().windowId, 5 + currentSlot, 0, 1);
                    NeptunePlayerController.windowClick(MappingUtil.getInventoryContainer().windowId, (targetIndex < 9) ? (targetIndex + 36) : targetIndex, 0, 1);
                    super.updateDelay();
                }
            }
        }
    }

    @Override
    public String getName() {
        return "Auto Armor";
    }
}
