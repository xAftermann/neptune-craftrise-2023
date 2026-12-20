
package neptune.mapping.packets;

import net.minecraft.network.play.client.C07PacketPlayerDigging;

class C07Action {
    public static C07PacketPlayerDigging.Action getAction(final C07ActionEnum k) {
        return C07PacketPlayerDigging.Action.values()[k.ordinal()];
    }
}
