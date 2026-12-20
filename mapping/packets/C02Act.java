
package neptune.mapping.packets;

import net.minecraft.network.play.client.C02PacketUseEntity;

class C02Act {
    public static C02PacketUseEntity.Action getAction(final C02ActionEnum n) {
        return C02PacketUseEntity.Action.values()[n.ordinal()];
    }
}
