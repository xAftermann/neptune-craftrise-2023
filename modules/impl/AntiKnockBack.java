
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.mapping.packets.S12Packet;
import neptune.Utility;
import net.minecraft.network.Packet;
import neptune.settings.FloatSetting;

public class AntiKnockBack extends Module {
    public static FloatSetting knockbackMultiplier = new FloatSetting("Knockback Multiplier", 0.0f, 0.0f, 3.0f, 0.05f);


    public AntiKnockBack() {
        super(Category.COMBAT);
    }

    @Override
    public boolean onReceivePacketEvent(final Packet packet, final boolean isCancelled) {
        if (isEnabled() && !isCancelled && Utility.getPlayer() != null && packet.getClass() == S12Packet.getClazz()) {
            final S12Packet s12Packet = new S12Packet(packet);
            if (s12Packet.getEntityID() == MappingUtil.getEntityID()) {
                if (knockbackMultiplier.getValue() == 0.0f) {
                    return true;
                }
                s12Packet.setMotionX((int) (s12Packet.getMotionX() * knockbackMultiplier.getValue()));
                s12Packet.setMotionY((int) (s12Packet.getMotionY() * knockbackMultiplier.getValue()));
                s12Packet.setMotionZ((int) (s12Packet.getMotionZ() * knockbackMultiplier.getValue()));
            }
        }
        return false;
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{knockbackMultiplier};
    }

    @Override
    public String getName() {
        return "Anti Knockback";
    }
}
