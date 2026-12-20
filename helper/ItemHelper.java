
package neptune.helper;

import net.minecraft.item.ItemStack;

public class ItemHelper {
    public static int getItemStackLevel(final int enchantmentID, final ItemStack itemStack) {
        final String enchantmentKey = enchantmentID + "s,lvl";
        final String itemStackTag = itemStack.getTagCompound().toString();
        final int index = itemStackTag.indexOf(enchantmentKey);
        if (index > 0) {
            StringBuilder levelString = new StringBuilder();
            for (int i = index + enchantmentKey.length() + 1; i < itemStackTag.length() && Character.isDigit(itemStackTag.charAt(i)); ++i) {
                levelString.append(itemStackTag.charAt(i));
            }
            return Integer.parseInt(levelString.toString());
        }
        return 0;
    }
}
