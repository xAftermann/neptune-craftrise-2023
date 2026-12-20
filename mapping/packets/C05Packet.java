
package neptune.mapping.packets;


import net.minecraft.network.play.client.C03PacketPlayer;

public class C05Packet extends C03Packet {
    public C05Packet(final float float1, final float float2, final boolean boolean3) {
        this.packetPlayer = (C03PacketPlayer) new C03PacketPlayer.C05PacketPlayerLook(float1, float2, boolean3);
    }

    public C05Packet() {
        this.packetPlayer = (C03PacketPlayer) new C03PacketPlayer.C05PacketPlayerLook();
    }

    public static Class getClazz() {
        return C03PacketPlayer.C05PacketPlayerLook.class;
    }
}
