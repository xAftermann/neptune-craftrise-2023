
package neptune.helper;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import neptune.Utility;
import neptune.mapping.MappingUtil;

public class InventoryHelper {
    public static int getCurrentItemSlot(final InventoryPlayer inventoryPlayer) {
        return inventoryPlayer.currentItem;
    }

    public static int getCurrentItemSlot(final EntityPlayer entityPlayer) {
        return getCurrentItemSlot(MappingUtil.getInventory(entityPlayer));
    }

    public static int getCurrentItemSlot() {
        return getCurrentItemSlot((EntityPlayer) Utility.getPlayer());
    }

    public static void setCurrentItemSlot(final InventoryPlayer inventoryPlayer, final int slot) {
        inventoryPlayer.currentItem = slot;
    }

    public static void setCurrentItemSlot(final EntityPlayer entityPlayer, final int slot) {
        setCurrentItemSlot(MappingUtil.getInventory(entityPlayer), slot);
    }

    public static void setCurrentItemSlot(final int slot) {
        setCurrentItemSlot((EntityPlayer) Utility.getPlayer(), slot);
    }

    public static ItemStack[] getMainInventory(final InventoryPlayer inventoryPlayer) {
        return inventoryPlayer.mainInventory;
    }

    public static ItemStack[] getMainInventory(final EntityPlayer entityPlayer) {
        return getMainInventory(MappingUtil.getInventory(entityPlayer));
    }

    public static ItemStack[] getMainInventory() {
        return getMainInventory((EntityPlayer) Utility.getPlayer());
    }

    public static ItemStack getMainInventorySlot(final InventoryPlayer inventoryPlayer, final int slot) {
        return getMainInventory(inventoryPlayer)[slot];
    }

    public static ItemStack getMainInventorySlot(final EntityPlayer entityPlayer, final int slot) {
        return getMainInventorySlot(MappingUtil.getInventory(entityPlayer), slot);
    }

    public static ItemStack getMainInventorySlot(final int slot) {
        return getMainInventorySlot((EntityPlayer) Utility.getPlayer(), slot);
    }

    public static ItemStack[] getArmorInventory(final InventoryPlayer inventoryPlayer) {
        return inventoryPlayer.armorInventory;
    }

    public static ItemStack[] getArmorInventory(final EntityPlayer entityPlayer) {
        return getArmorInventory(MappingUtil.getInventory(entityPlayer));
    }

    public static ItemStack[] getArmorInventory() {
        return getArmorInventory((EntityPlayer) Utility.getPlayer());
    }

    public static ItemStack getArmorInventorySlot(final InventoryPlayer inventoryPlayer, final int slot) {
        return getArmorInventory(inventoryPlayer)[slot];
    }

    public static ItemStack getArmorInventorySlot(final EntityPlayer entityPlayer, final int slot) {
        return getArmorInventorySlot(MappingUtil.getInventory(entityPlayer), slot);
    }

    public static ItemStack getArmorInventorySlot(final int slot) {
        return getArmorInventorySlot((EntityPlayer) Utility.getPlayer(), slot);
    }

    public static ItemStack getCurrentItemStack(final InventoryPlayer inventoryPlayer) {
        if (getCurrentItemSlot(inventoryPlayer) < 0) {
            return null;
        }
        return getMainInventory(inventoryPlayer)[getCurrentItemSlot(inventoryPlayer)];
    }

    public static ItemStack getCurrentItemStack(final EntityPlayer entityPlayer) {
        return getCurrentItemStack(MappingUtil.getInventory(entityPlayer));
    }

    public static ItemStack getCurrentItemStack() {
        return getCurrentItemStack((EntityPlayer) Utility.getPlayer());
    }

    public static int findItemInInventory(final int... itemIDs) {
        final ItemStack currentItemStack = getCurrentItemStack();
        if (currentItemStack != null) {
            final int currentItemID = Item.getIdFromItem(currentItemStack.getItem());
            for (final int itemID : itemIDs) {
                if (currentItemID == itemID) {
                    return getCurrentItemSlot();
                }
            }
        }
        for (int slot = 0; slot < 9; ++slot) {
            if (getCurrentItemSlot() != slot) {
                final ItemStack mainInventorySlot = getMainInventorySlot(slot);
                if (mainInventorySlot != null) {
                    final int itemID = Item.getIdFromItem(mainInventorySlot.getItem());
                    for (final int item : itemIDs) {
                        if (itemID == item) {
                            return slot;
                        }
                    }
                }
            }
        }
        return -1;
    }
}
