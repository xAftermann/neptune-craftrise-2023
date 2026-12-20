
package neptune.helper;

import java.util.ArrayList;
import java.util.List;

import neptune.settings.ColorBool1Setting;

public enum ESPHelper {
    CHEST,
    SPECIAL,
    OTHER;

    public static List<Integer> chestIDs;
    public static List<Integer> specialIDs;
    public static ColorBool1Setting chestsSetting;
    public static ColorBool1Setting specialsSetting;
    public static ColorBool1Setting othersSetting;

    static {
        ESPHelper.chestIDs = new ArrayList<>();
        ESPHelper.specialIDs = new ArrayList<>();
        ESPHelper.chestsSetting = new ColorBool1Setting("Chest", true, 255, 200, 0, 192);
        ESPHelper.specialsSetting = new ColorBool1Setting("Specials", true, 255, 0, 0, 192);
        ESPHelper.othersSetting = new ColorBool1Setting("Others", false, 255, 255, 255, 192);
        ESPHelper.chestIDs.add(54);
        ESPHelper.specialIDs.add(26);
        ESPHelper.specialIDs.add(122);
        ESPHelper.specialIDs.add(146);
    }

    public int getColor() {
        if (this == ESPHelper.CHEST) {
            return ESPHelper.chestsSetting.getColor();
        }
        if (this == ESPHelper.SPECIAL) {
            return ESPHelper.specialsSetting.getColor();
        }
        return ESPHelper.othersSetting.getColor();
    }

    public static ESPHelper getESPHelper(int id) {
        if (ESPHelper.chestIDs.contains(id)) {
            return ESPHelper.CHEST;
        }
        if (ESPHelper.specialIDs.contains(id)) {
            return ESPHelper.SPECIAL;
        }
        return ESPHelper.OTHER;
    }
}
