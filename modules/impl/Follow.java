
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.settings.FloatSetting;
import neptune.settings.BooleanSetting;

public class Follow extends Module {
    public static BooleanSetting look;
    public static FloatSetting range;
    public static FloatSetting radius;
    public static FloatSetting degree;

    static {
        Follow.look = new BooleanSetting("Look target");
        Follow.range = new FloatSetting("Range", 1.0f, 5.0f, 10.0f, 0.1f);
        Follow.radius = new FloatSetting("Radius", 0.0f, 3.0f, 7.0f, 0.1f);
        Follow.degree = new FloatSetting("Degree", 0.0f, 180.0f, 359.5f, 0.5f);
    }

    public Follow() {
        super(Category.COMBAT);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled() && NeptuneGUI.range >= 0.0 && NeptuneGUI.range <= Follow.range.getValue()) {
            final float n = 360.0f - MappingUtil.getRotationYaw(NeptuneGUI.target) + Follow.degree.getValue();
            final double radians = Math.toRadians(n);
            MappingUtil.setPositionAndRotation(MappingUtil.getPosX(NeptuneGUI.target) + Follow.radius.getValue() * Math.sin(radians), MappingUtil.getPosY(NeptuneGUI.target), MappingUtil.getPrevPosZ(NeptuneGUI.target) + Follow.radius.getValue() * Math.cos(radians), Follow.look.enabled ? (360.0f - n) : MappingUtil.getRotationYaw(), Follow.look.enabled ? 0.0f : MappingUtil.getRotationPitch());
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Follow.look, Follow.range, Follow.radius, Follow.degree};
    }

    @Override
    public String getName() {
        return "Follow";
    }
}
