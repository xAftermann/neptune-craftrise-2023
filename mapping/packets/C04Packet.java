
package neptune.mapping.packets;


import net.minecraft.network.play.client.C03PacketPlayer;

public class C04Packet extends C03Packet {
    public C04Packet(final double double1, final double double2, final double double3, final boolean boolean4) {
        this.packetPlayer = (C03PacketPlayer) new C03PacketPlayer.C04PacketPlayerPosition(double1, double2, double3, boolean4);
    }

    public C04Packet() {
        this.packetPlayer = (C03PacketPlayer) new C03PacketPlayer.C04PacketPlayerPosition();
    }

    public static Class getClazz() {
        return C03PacketPlayer.C04PacketPlayerPosition.class;
    }
}
