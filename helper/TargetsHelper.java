
package neptune.helper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

import neptune.NeptuneGUI;
import neptune.settings.BooleanSetting;
import neptune.settings.ColorBool1Setting;
import neptune.settings.DelaySetting;

public enum TargetsHelper {
    TARGET,
    VIP,
    PLAYER,
    MOB,
    FRIEND,
    NATURAL,
    OTHER;

    public static DelaySetting delaySetting;
    public static BooleanSetting enabled;
    public static ColorBool1Setting targetColorSetting;
    public static ColorBool1Setting vipColorSetting;
    public static ColorBool1Setting playerColorSetting;
    public static ColorBool1Setting mobColorSetting;
    public static ColorBool1Setting friendColorSetting;
    public static ColorBool1Setting naturalColorSetting;
    public static ColorBool1Setting otherColorSetting;
    public static double lastModuleOpenTime;
    private static Entity currentTarget;
    private static Map<Entity, Long> vipTargets;

    static {
        TargetsHelper.delaySetting = new DelaySetting(3000, 10000);
        TargetsHelper.enabled = new BooleanSetting("Enable", true);
        TargetsHelper.targetColorSetting = new ColorBool1Setting("Target", true, 255, 0, 0, 192);
        TargetsHelper.vipColorSetting = new ColorBool1Setting("VIP", true, 0, 255, 255, 192);
        TargetsHelper.playerColorSetting = new ColorBool1Setting("Players", true, 0, 255, 0, 192);
        TargetsHelper.mobColorSetting = new ColorBool1Setting("Mobs", false, 0, 0, 0, 192);
        TargetsHelper.friendColorSetting = new ColorBool1Setting("Friends", true, 0, 0, 255, 192);
        TargetsHelper.naturalColorSetting = new ColorBool1Setting("Naturals", false, 255, 175, 175, 192);
        TargetsHelper.otherColorSetting = new ColorBool1Setting("Others", false, 255, 255, 255, 192);
        TargetsHelper.currentTarget = null;
        TargetsHelper.vipTargets = new HashMap<>();
    }

    public int getColor() {
        if (this == TargetsHelper.TARGET) {
            return TargetsHelper.targetColorSetting.getColor();
        }
        if (this == TargetsHelper.VIP) {
            return TargetsHelper.vipColorSetting.getColor();
        }
        if (this == TargetsHelper.PLAYER) {
            return TargetsHelper.playerColorSetting.getColor();
        }
        if (this == TargetsHelper.MOB) {
            return TargetsHelper.mobColorSetting.getColor();
        }
        if (this == TargetsHelper.FRIEND) {
            return TargetsHelper.friendColorSetting.getColor();
        }
        if (this == TargetsHelper.NATURAL) {
            return TargetsHelper.naturalColorSetting.getColor();
        }
        return TargetsHelper.otherColorSetting.getColor();
    }

    public static TargetsHelper getCategory(final Entity entity, final boolean includeCurrentTarget) {
        if (entity == TargetsHelper.currentTarget && includeCurrentTarget) {
            return TargetsHelper.TARGET;
        }
        if (TargetsHelper.vipTargets.containsKey(entity)) {
            return TargetsHelper.VIP;
        }
        if (!(entity instanceof EntityLivingBase)) {
            return TargetsHelper.OTHER;
        }
        final String entityName = entity.getName();
        if (FriendHelper.isBot(entityName)) {
            return TargetsHelper.NATURAL;
        }
        if (FriendHelper.isFriend(entityName)) {
            return TargetsHelper.FRIEND;
        }
        return (entity instanceof EntityPlayer) ? TargetsHelper.PLAYER : TargetsHelper.MOB;
    }

    public static TargetsHelper getCategory(final Entity entity) {
        return getCategory(entity, true);
    }

    public static void setTarget(final Entity entity) {
        if (TargetsHelper.enabled.enabled) {
            TargetsHelper.currentTarget = entity;
            TargetsHelper.lastModuleOpenTime = (double) NeptuneGUI.lastModuleOpen;
        }
    }

    public static void addVIP(final Entity entity, final long timestamp) {
        if (TargetsHelper.vipTargets.containsKey(entity)) {
            TargetsHelper.vipTargets.replace(entity, timestamp);
        } else {
            TargetsHelper.vipTargets.put(entity, timestamp);
        }
    }

    public static void removeExpiredVIPs() {
        final ArrayList<Entity> expiredVIPs = new ArrayList<>();
        for (final Map.Entry<Entity, Long> entry : TargetsHelper.vipTargets.entrySet()) {
            if (NeptuneGUI.lastModuleOpen >= entry.getValue()) {
                expiredVIPs.add(entry.getKey());
            }
        }
        for (Entity expiredVIP : expiredVIPs) {
            TargetsHelper.vipTargets.remove(expiredVIP);
        }
        expiredVIPs.clear();
        if (!TargetsHelper.enabled.enabled || (TargetsHelper.currentTarget != null && NeptuneGUI.lastModuleOpen - TargetsHelper.lastModuleOpenTime >= TargetsHelper.delaySetting.getSelectedDelay())) {
            TargetsHelper.currentTarget = null;
        }
    }

    public static Entity getTarget() {
        return TargetsHelper.currentTarget;
    }
}
