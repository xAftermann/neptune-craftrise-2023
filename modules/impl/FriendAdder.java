
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.modules.Category;
import neptune.modules.Module;
import net.minecraft.entity.Entity;
import neptune.helper.FriendHelper;
import neptune.NeptuneGUI;
import neptune.settings.Setting;
import neptune.settings.RunnableSetting;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class FriendAdder extends Module {
    public static RunnableSetting clearFriends;
    public double lastInteractionTime;

    static {
        FriendAdder.clearFriends = new RunnableSetting("Clear friends", new FriendClearRunnable(), null);
    }

    public static void clearFriends() {
        NeptuneGUI.addNotification("Friends", "Friends Cleared!", 2000);
        FriendHelper.friends.clearValues();
    }

    public FriendAdder() {
        super(Category.WORLD, 38);
        this.lastInteractionTime = 0.0;
    }

    @Override
    public boolean onInteractWithEntitySendPacketEvent(final EntityPlayer entityPlayer, final Entity entity) {
        if (this.isEnabled() && NeptuneGUI.lastModuleOpen - this.lastInteractionTime >= 250.0 && entity instanceof EntityPlayer && !MappingUtil.isDead((EntityLivingBase) entity)) {
            final String profileName = MappingUtil.getProfileName(entity);
            for (String s : FriendHelper.bots.getValues()) {
                if (profileName.contains(s)) {
                    return false;
                }
            }
            this.lastInteractionTime = (double) NeptuneGUI.lastModuleOpen;
            for (int i = 0; i < FriendHelper.friends.getValues().size(); ++i) {
                if (FriendHelper.friends.getValue(i).equals(profileName)) {
                    FriendHelper.friends.setValue(i, "");
                    FriendHelper.friends.removeValue(i);
                    NeptuneGUI.addNotification("Friends", profileName + " removed!", 1000);
                    return true;
                }
            }
            FriendHelper.addFriend(profileName);
            NeptuneGUI.addNotification("Friends", profileName + " added!", 1000);
            return true;
        }
        return false;
    }

    @Override
    public void onDisabling() {
        clearFriends();
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{FriendAdder.clearFriends};
    }

    @Override
    public String getName() {
        return "Friend Adder";
    }
}
