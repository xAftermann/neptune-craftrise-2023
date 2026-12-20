
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.mapping.packets.C08Packet;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import neptune.mapping.packets.C0DPacket;
import neptune.mapping.MappingUtil;
import neptune.helper.InventoryHelper;

import java.util.Random;

public class AutoBlock extends SimpleModule {
    public static Random random;

    static {
        AutoBlock.random = new Random();
    }

    public AutoBlock() {
        super(Category.COMBAT, 5000, 20000);
    }

    public void swapItems() {
        int randomSlot;
        do {
            randomSlot = AutoBlock.random.nextInt(9);
        } while (randomSlot == InventoryHelper.getCurrentItemSlot());
        MappingUtil.sendPacket(new C0DPacket(randomSlot).getPacket());
        MappingUtil.sendPacket(new C0DPacket(InventoryHelper.getCurrentItemSlot()).getPacket());
    }

    @Override
    public void updateDelay() {
        if (isEnabled()) {
            final ItemStack currentItemStack = InventoryHelper.getCurrentItemStack();
            if (currentItemStack != null) {
                final int currentItemID = Item.getIdFromItem(currentItemStack.getItem());
                int[] mainArmorItems = InvManager.mainArmorItems;
                for (int mainArmorItem : mainArmorItems) {
                    if (currentItemID == mainArmorItem) {
                        swapItems();
                        MappingUtil.sendPacket(new C08Packet(currentItemStack).getPacket());
                        super.updateDelay();
                    }
                }
            }
        }
    }

    @Override
    public void onRender2DEvent() {
        if (isEnabled()) {
            final ItemStack currentItemStack = InventoryHelper.getCurrentItemStack();
            if (currentItemStack != null) {
                final int currentItemID = Item.getIdFromItem(currentItemStack.getItem());
                int[] mainArmorItems = InvManager.mainArmorItems;
                for (int mainArmorItem : mainArmorItems) {
                    if (currentItemID == mainArmorItem) {
                        super.onRender2DEvent();
                        return;
                    }
                }
            }
            super.onRender2DEvent();
            setLastActivationTime(0L);
        }
    }

    @Override
    public String getName() {
        return "Auto Block";
    }
}
