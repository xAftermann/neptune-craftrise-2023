
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import net.minecraft.entity.Entity;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.settings.FloatSetting;
import neptune.settings.BooleanSetting;

public class TargetStrafe extends Module {
    public static BooleanSetting look;
    public static BooleanSetting yOff;
    public static FloatSetting range;
    public static FloatSetting radius;

    static {
        TargetStrafe.look = new BooleanSetting("Look target");
        TargetStrafe.yOff = new BooleanSetting("Y Offset", true);
        TargetStrafe.range = new FloatSetting("Range", 1.0f, 5.0f, 10.0f, 0.1f);
        TargetStrafe.radius = new FloatSetting("Radius", 0.0f, 3.0f, 7.0f, 0.1f);
    }

    public TargetStrafe() {
        super(Category.COMBAT);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled() && NeptuneGUI.range >= 0.0 && NeptuneGUI.range <= TargetStrafe.range.getValue()) {
            final double y = MappingUtil.getPosX((Entity) NeptuneGUI.target) - MappingUtil.getPosX();
            final double x = MappingUtil.getPrevPosZ((Entity) NeptuneGUI.target) - MappingUtil.getPrevPosZ();
            final double n = Math.atan2(y, x) + 3.141592653589793;
            MappingUtil.setPositionAndRotation(MappingUtil.getPosX((Entity) NeptuneGUI.target) + TargetStrafe.radius.getValue() * Math.sin(n), TargetStrafe.yOff.enabled ? MappingUtil.getPosY((Entity) NeptuneGUI.target) : MappingUtil.getPosY(), MappingUtil.getPrevPosZ((Entity) NeptuneGUI.target) + TargetStrafe.radius.getValue() * Math.cos(n), TargetStrafe.look.enabled ? ((float) (180.0 - n * MappingUtil.a)) : MappingUtil.getRotationYaw(), TargetStrafe.look.enabled ? (TargetStrafe.yOff.enabled ? 0.0f : ((float) (-1.0 * Math.atan2(MappingUtil.getPosY((Entity) NeptuneGUI.target) - MappingUtil.getPosY(), Math.sqrt(y * y + x * x)) * MappingUtil.a))) : MappingUtil.getRotationPitch());
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{TargetStrafe.look, TargetStrafe.yOff, TargetStrafe.range, TargetStrafe.radius};
    }

    @Override
    public String getName() {
        return "Target Strafe";
    }
}
