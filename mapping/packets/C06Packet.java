
package neptune.mapping.packets;


import net.minecraft.network.play.client.C03PacketPlayer;

public class C06Packet extends C03Packet {
    public C06Packet(final double double1, final double double2, final double double3, final float float4, final float float5, final boolean boolean6) {
        this.packetPlayer = (C03PacketPlayer) new C03PacketPlayer.C06PacketPlayerPosLook(double1, double2, double3, float4, float5, boolean6);
    }

    public C06Packet() {
        this.packetPlayer = (C03PacketPlayer) new C03PacketPlayer.C06PacketPlayerPosLook();
    }

    public static Class j() {
        return C03PacketPlayer.C06PacketPlayerPosLook.class;
    }
}
