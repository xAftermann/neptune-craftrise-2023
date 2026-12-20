
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.mapping.packets.C03Packet;
import net.minecraft.network.Packet;
import neptune.settings.FloatSetting;

public class NoFall extends Module {
    public static FloatSetting fallDist;

    static {
        NoFall.fallDist = new FloatSetting("Fall distance", 0.5f, 1.5f, 3.0f, 0.05f);
    }

    public NoFall() {
        super(Category.PLAYER);
    }

    @Override
    public boolean onSendPacketEvent(final Packet packet, final boolean boolean2) {
        if (this.isEnabled() && C03Packet.getClazz().isInstance(packet)) {
            final C03Packet c03Packet = new C03Packet(packet);
            if (!c03Packet.isOnGround() && MappingUtil.getFallDistance() > NoFall.fallDist.getValue()) {
                c03Packet.setOnGround(true);
                MappingUtil.setFallDistance(0.0f);
            }
        }
        return false;
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{NoFall.fallDist};
    }

    @Override
    public String getName() {
        return "No Fall";
    }
}
