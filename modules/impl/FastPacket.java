
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.mapping.packets.C06Packet;
import neptune.mapping.packets.C05Packet;
import neptune.mapping.packets.C04Packet;
import neptune.mapping.packets.C03Packet;
import neptune.mapping.MappingUtil;
import neptune.settings.IntegerSetting;
import neptune.settings.ModeSetting;
import neptune.settings.BooleanSetting;

public class FastPacket extends SimpleModule {
    public static String modName;
    public static BooleanSetting click;
    public static ModeSetting type;
    public static IntegerSetting packetCount;

    static {
        FastPacket.modName = "Fast Packet";
        FastPacket.click = new BooleanSetting("Click " + FastPacket.modName, true);
        FastPacket.type = new ModeSetting("Type", 0, ModeSetting.a("Player", "Position", "Look", "PosLook"));
        FastPacket.packetCount = new IntegerSetting("Packet count", 1, 30, 200);
    }

    public FastPacket() {
        super(Category.PLAYER, 500, 2000);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            final boolean onGround = MappingUtil.isOnGround();
            for (int i = 0; i < FastPacket.packetCount.getValue(); ++i) {
                if (FastPacket.type.getSelectedIndex() == 0) {
                    MappingUtil.sendPacket(new C03Packet(onGround).packetPlayer);
                } else if (FastPacket.type.getSelectedIndex() == 1) {
                    MappingUtil.sendPacket(new C04Packet(MappingUtil.getPosX(), MappingUtil.getPosY(), MappingUtil.getPrevPosZ(), onGround).packetPlayer);
                } else if (FastPacket.type.getSelectedIndex() == 2) {
                    MappingUtil.sendPacket(new C05Packet(MappingUtil.getRotationYaw(), MappingUtil.getRotationPitch(), onGround).packetPlayer);
                } else if (FastPacket.type.getSelectedIndex() == 3) {
                    MappingUtil.sendPacket(new C06Packet(MappingUtil.getPosX(), MappingUtil.getPosY(), MappingUtil.getPrevPosZ(), MappingUtil.getRotationYaw(), MappingUtil.getRotationPitch(), onGround).packetPlayer);
                }
            }
            if (FastPacket.click.enabled) {
                this.onDisable();
            } else {
                super.updateDelay();
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{FastPacket.click, FastPacket.type, FastPacket.packetCount};
    }

    @Override
    public String getName() {
        return FastPacket.modName;
    }
}
