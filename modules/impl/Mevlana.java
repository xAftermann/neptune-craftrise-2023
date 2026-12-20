
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.settings.FloatSetting;

public class Mevlana extends Module {
    public static FloatSetting mevlanaSpeedSetting;
    public float yaw;

    static {
        Mevlana.mevlanaSpeedSetting = new FloatSetting("Mevlana speed", 0.1f, 2.5f, 20.0f, 0.1f);
    }

    public Mevlana() {
        super(Category.TROLL);
    }

    @Override
    public void onEnable() {
        this.yaw = MappingUtil.getRotationYaw();
        super.onEnable();
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            this.yaw += Mevlana.mevlanaSpeedSetting.getValue();
            if (this.yaw >= 360.0f) {
                this.yaw = 0.0f;
            }
            MappingUtil.setRotationYaw(this.yaw);
            MappingUtil.setRotationPitch(-45.0f);
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Mevlana.mevlanaSpeedSetting};
    }

    @Override
    public String getName() {
        return "Mevlana";
    }
}
