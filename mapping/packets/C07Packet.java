
package neptune.mapping.packets;

import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockPos;

public class C07Packet {
    public C07PacketPlayerDigging packetDigging;

    public C07Packet() {
        this.packetDigging = new C07PacketPlayerDigging();
    }

    public C07Packet(final C07ActionEnum k, final BlockPos blockPos, final EnumFacing enumFacing) {
        this.packetDigging = new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.values()[k.ordinal()], blockPos, enumFacing);
    }

    public static Class getClazz() {
        return C07PacketPlayerDigging.class;
    }
}
