
package neptune.modules.impl;

import neptune.NeptuneGUI;
import neptune.Utility;
import neptune.helper.FriendHelper;
import neptune.helper.InventoryHelper;
import neptune.helper.ItemHelper;
import neptune.helper.TargetsHelper;
import neptune.mapping.MappingUtil;
import neptune.modules.Category;
import neptune.settings.IntegerSetting;
import neptune.settings.ListSetting;
import neptune.settings.Setting;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.List;

public class EditESP extends SimpleModule {
    public static ListSetting editSetting = new ListSetting("") {
        @Override
        public void readSettings(final byte[] arr) {
        }

        @Override
        public byte[] writeSettings() {
            return null;
        }
    };
    public static IntegerSetting vipDelaySetting = new IntegerSetting("VIP Delay", 100, 10000, 120000);


    public EditESP() {
        super(Category.RENDER, 100, 500);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            EditESP.editSetting.clearValues();
            final List<EntityPlayer> playerEntities = Utility.getWorld().playerEntities;
            for (int i = playerEntities.size() - 1; i >= 0; --i) {
                final EntityPlayer entityPlayer = playerEntities.get(i);
                if (!(entityPlayer instanceof EntityPlayerSP) && !MappingUtil.isDead(entityPlayer) && MappingUtil.getHealth(entityPlayer) > 0.0f && !FriendHelper.isBlack(MappingUtil.getProfileName(entityPlayer))) {
                    ItemStack[] mainInventory;
                    for (int j = 0; j < (mainInventory = InventoryHelper.getMainInventory(entityPlayer)).length; ++j) {
                        final ItemStack itemStack = mainInventory[j];
                        if (itemStack != null && itemStack.isItemEnchanted()) {
                            final int itemId = Item.getIdFromItem(itemStack.getItem());
                            final int k = (itemId == 261) ? ItemHelper.getItemStackLevel(48, itemStack) : 0;
                            final int l = (itemId == 276) ? ItemHelper.getItemStackLevel(16, itemStack) : 0;
                            final int m = (itemId == 278) ? ItemHelper.getItemStackLevel(32, itemStack) : 0;
                            final boolean b = k > 9;
                            final boolean b2 = l > 11;
                            final boolean b3 = m > 9;
                            if (b || b2 || b3) {
                                TargetsHelper.addVIP(entityPlayer, NeptuneGUI.lastModuleOpen + EditESP.vipDelaySetting.getValue());
                                String obj = MappingUtil.getProfileName(entityPlayer) + " ";
                                if (b) {
                                    obj = obj + "P" + k;
                                }
                                if (b2) {
                                    obj = obj + "S" + l;
                                }
                                if (b3) {
                                    obj = obj + "V" + m;
                                }
                                EditESP.editSetting.getValues().set(EditESP.editSetting.getValues().size() - 1, obj);
                                EditESP.editSetting.getValues().add("");
                                break;
                            }
                        }
                    }
                }
            }
            if (EditESP.editSetting.getValues().size() > 1) {
                EditESP.editSetting.getValues().remove(EditESP.editSetting.getValues().size() - 1);
            }
            EditESP.editSetting.calculateHeight();
            super.updateDelay();
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{EditESP.editSetting, EditESP.vipDelaySetting};
    }

    @Override
    public String getName() {
        return "Edit ESP";
    }
}
