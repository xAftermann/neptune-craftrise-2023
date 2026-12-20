
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.mapping.packets.C03Packet;
import neptune.mapping.MappingUtil;
import neptune.settings.FloatSetting;
import neptune.settings.BooleanSetting;

public class Flash extends SimpleModule {
    public static BooleanSetting click;
    public static BooleanSetting onGround;
    public static FloatSetting range;

    static {
        Flash.click = new BooleanSetting("Click Flash", true);
        Flash.onGround = new BooleanSetting("On ground");
        Flash.range = new FloatSetting("Flash range", 1.0f, 4.0f, 10.0f, 0.1f);
    }

    public Flash() {
        super(Category.PLAYER, 500, 2000);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            final double radians = Math.toRadians(MappingUtil.getRotationYaw() * -1.0f);
            final double radians2 = Math.toRadians(MappingUtil.getRotationPitch() * -1.0f);
            final double cos = Math.cos(radians2);
            MappingUtil.setPositionAndRotation(MappingUtil.getPosX() + Math.sin(radians) * cos * Flash.range.getValue(), MappingUtil.getPosY() + Math.sin(radians2) * Flash.range.getValue(), MappingUtil.getPrevPosZ() + Math.cos(radians) * cos * Flash.range.getValue(), MappingUtil.getRotationYaw(), MappingUtil.getRotationPitch());
            if (Flash.onGround.enabled) {
                MappingUtil.sendPacket(new C03Packet(true).packetPlayer);
            }
            if (Flash.click.enabled) {
                this.onDisable();
            } else {
                super.updateDelay();
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Flash.click, Flash.onGround, Flash.range};
    }

    @Override
    public String getName() {
        return "Flash";
    }
}
