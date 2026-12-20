
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.item.ItemStack;
import neptune.NeptunePlayerController;
import neptune.mapping.MappingUtil;
import net.minecraft.item.Item;
import neptune.helper.InventoryHelper;
import neptune.Utility;
import neptune.settings.ModeSetting;
import neptune.settings.BooleanSetting;

public class InvManager extends SimpleModule {
    public static int[] mainArmorItems;
    public static int[] offHandItems;
    public static int[] blocks;
    public static int[] foodItems;
    public static InvManagerStruct[][] e;
    public static String moduleName;
    public static BooleanSetting clickSetting;
    public static ModeSetting typeSetting;
    public static boolean[] slotFilled;
    public byte currentItemIndex;

    static {
        InvManager.mainArmorItems = new int[]{472, 276, 267, 473, 279, 283, 272, 258, 268, 275};
        InvManager.offHandItems = new int[]{322, 364, 396, 320, 424, 366};
        InvManager.blocks = new int[]{368, 385, 344};
        InvManager.foodItems = new int[]{373, 30, 264, 266, 265, 280};
        InvManager.e = new InvManagerStruct[][]{{new InvManagerStruct(-1, InvManager.mainArmorItems), new InvManagerStruct(-1, 346), new InvManagerStruct(2, Scaffold.blackList), new InvManagerStruct(2, InvManager.offHandItems), new InvManagerStruct(1, 326, 325), new InvManagerStruct(InvManager.blocks.length - 1, InvManager.blocks), new InvManagerStruct(InvManager.foodItems.length - 1, InvManager.foodItems), new InvManagerStruct(-1, 474, 278, 257, 285, 274, 270), new InvManagerStruct(-1, 345), new InvManagerStruct(-1, 262), new InvManagerStruct(0, AutoArmor.helmetItems), new InvManagerStruct(0, AutoArmor.chestplateItems), new InvManagerStruct(0, AutoArmor.leggingsItems), new InvManagerStruct(0, AutoArmor.bootsItems)}, {new InvManagerStruct(1, InvManager.mainArmorItems), new InvManagerStruct(0, 30), new InvManagerStruct(2, InvManager.offHandItems), new InvManagerStruct(0, InvManager.blocks), null, null, null, null, new InvManagerStruct(0, 261), new InvManagerStruct(-1, 262), new InvManagerStruct(0, AutoArmor.helmetItems), new InvManagerStruct(0, AutoArmor.chestplateItems), new InvManagerStruct(0, AutoArmor.leggingsItems), new InvManagerStruct(0, AutoArmor.bootsItems)}, {new InvManagerStruct(0, 346).setLimit(2), new InvManagerStruct(0, 496)}};
        InvManager.moduleName = "Inv Manager";
        InvManager.clickSetting = new BooleanSetting("Click " + InvManager.moduleName);
        InvManager.typeSetting = new ModeSetting("Type", 0, ModeSetting.a("Default", "Ametist", "Fish"));
        InvManager.slotFilled = new boolean[36];
    }

    public InvManager() {
        super(Category.PLAYER, 10, 100);
    }

    @Override
    public void onEnable() {
        this.currentItemIndex = -1;
        super.onEnable();
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            final int selectedIndex = InvManager.typeSetting.getSelectedIndex();
            if (Utility.getCurrentScreen() == null || Utility.getCurrentScreen().getClass() == GuiInventory.class) {
                byte b = 0;
                ++this.currentItemIndex;
                if (this.currentItemIndex == 0) {
                    InvManagerStruct[] array;
                    for (int length = (array = InvManager.e[selectedIndex]).length, i = 0; i < length; ++i) {
                        final InvManagerStruct invManagerStruct = array[i];
                        if (invManagerStruct != null) {
                            invManagerStruct.currentSlot = -1;
                        }
                    }
                    for (int j = 0; j < 36; j = (byte) (j + 1)) {
                        InvManager.slotFilled[j] = false;
                    }
                }
                if (this.currentItemIndex < InvManager.e[selectedIndex].length) {
                    if (InvManager.e[selectedIndex][this.currentItemIndex] != null) {
                        int n = 0;
                        for (byte integer = 0; integer < 36; ++integer) {
                            final ItemStack mainInventorySlot = InventoryHelper.getMainInventorySlot(integer);
                            if (mainInventorySlot != null) {
                                final Item object = mainInventorySlot.getItem();
                                final int a = Item.getIdFromItem(object);
                                byte currentSlot = 0;
                                while (currentSlot < InvManager.e[selectedIndex][this.currentItemIndex].itemIDs.length) {
                                    if (InvManager.e[selectedIndex][this.currentItemIndex].itemIDs[currentSlot] == a) {
                                        final boolean booleanValue = mainInventorySlot.isItemEnchanted();
                                        if ((currentSlot < InvManager.e[selectedIndex][this.currentItemIndex].currentSlot || InvManager.e[selectedIndex][this.currentItemIndex].currentSlot == -1 || (currentSlot == InvManager.e[selectedIndex][this.currentItemIndex].currentSlot && booleanValue && n == 0)) && object.getMaxDamage() - mainInventorySlot.getItemDamage() > InvManager.e[selectedIndex][this.currentItemIndex].limit) {
                                            InvManager.e[selectedIndex][this.currentItemIndex].currentSlot = currentSlot;
                                            b = integer;
                                            n = (booleanValue ? 1 : 0);
                                            break;
                                        }
                                        break;
                                    } else {
                                        ++currentSlot;
                                    }
                                }
                                if (InvManager.e[selectedIndex][this.currentItemIndex].currentSlot == 0 && n != 0) {
                                    break;
                                }
                            }
                        }
                        if (InvManager.e[selectedIndex][this.currentItemIndex].currentSlot > -1) {
                            if (this.currentItemIndex < 9) {
                                if (b != this.currentItemIndex) {
                                    NeptunePlayerController.windowClick(MappingUtil.getInventoryContainer().windowId, (b < 9) ? (b + 36) : b, this.currentItemIndex, 2);
                                    super.updateDelay();
                                }
                                InvManager.slotFilled[this.currentItemIndex] = true;
                            } else {
                                InvManager.slotFilled[b] = true;
                            }
                        } else if (InventoryHelper.getMainInventorySlot(this.currentItemIndex) == null) {
                            InvManager.slotFilled[this.currentItemIndex] = true;
                        }
                    } else {
                        InvManager.slotFilled[this.currentItemIndex] = true;
                    }
                } else {
                    final byte integer2 = (byte) (this.currentItemIndex - InvManager.e[selectedIndex].length);
                    if (integer2 == 36) {
                        this.currentItemIndex = -1;
                        if (InvManager.clickSetting.enabled) {
                            this.onDisable();
                        }
                        return;
                    }
                    if (!InvManager.slotFilled[integer2]) {
                        final ItemStack mainInventorySlot2 = InventoryHelper.getMainInventorySlot(integer2);
                        if (mainInventorySlot2 != null) {
                            final Item object2 = (Item) mainInventorySlot2.getItem();
                            final int a2 = Item.getIdFromItem(object2);
                            for (int k = 0; k < InvManager.e[selectedIndex].length; k = (byte) (k + 1)) {
                                if (InvManager.e[selectedIndex][k] != null) {
                                    for (int l = 0; l < InvManager.e[selectedIndex][k].itemIDs.length; l = (byte) (l + 1)) {
                                        if (a2 == InvManager.e[selectedIndex][k].itemIDs[l]) {
                                            if (l > InvManager.e[selectedIndex][k].currentSlot + InvManager.e[selectedIndex][k].mode || (int) object2.getMaxDamage() - (int) mainInventorySlot2.getItemDamage() <= InvManager.e[selectedIndex][k].limit) {
                                                NeptunePlayerController.windowClick(MappingUtil.getInventoryContainer().windowId, (integer2 < 9) ? (integer2 + 36) : integer2, 1, 4);
                                                super.updateDelay();
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                            NeptunePlayerController.windowClick(MappingUtil.getInventoryContainer().windowId, (integer2 < 9) ? (integer2 + 36) : integer2, 1, 4);
                            super.updateDelay();
                        }
                    }
                }
            } else {
                this.currentItemIndex = -1;
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{InvManager.clickSetting, InvManager.typeSetting};
    }

    @Override
    public String getName() {
        return InvManager.moduleName;
    }
}
