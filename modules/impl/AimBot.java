
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import net.minecraft.entity.Entity;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.settings.IntegerSetting;
import neptune.settings.FloatSetting;
import neptune.settings.BooleanSetting;

public class AimBot extends SimpleModule {
    public static String name;
    public static BooleanSetting clickEnabled;
    public static FloatSetting yOffset;
    public static FloatSetting speed;
    public static IntegerSetting maxDistance;

    static {
        AimBot.name = "Aim Bot";
        AimBot.clickEnabled = new BooleanSetting("Click " + AimBot.name, false);
        AimBot.yOffset = new FloatSetting("Y Offset", -2.0f, 0.0f, 2.0f, 0.02f);
        AimBot.speed = new FloatSetting("Speed", 0.01f, 1.0f, 1.0f, 0.01f);
        AimBot.maxDistance = new IntegerSetting("Max distance", 1, 40, 80);
    }

    public AimBot() {
        super(Category.COMBAT, 0, 300);
    }

    @Override
    public void updateDelay() {
        if (isEnabled()) {
            if (NeptuneGUI.range >= 0.0 && NeptuneGUI.range <= AimBot.maxDistance.getValue()) {
                MappingUtil.smoothlyAdjustEntityRotation(MappingUtil.getPosX((Entity) NeptuneGUI.target), MappingUtil.getPosY((Entity) NeptuneGUI.target) + AimBot.yOffset.getValue(), MappingUtil.getPrevPosZ((Entity) NeptuneGUI.target), AimBot.speed.getValue());
                super.updateDelay();
            }
            if (AimBot.clickEnabled.enabled) {
                this.onDisable();
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{AimBot.clickEnabled, AimBot.yOffset, AimBot.speed, AimBot.maxDistance};
    }

    @Override
    public String getName() {
        return AimBot.name;
    }
}
