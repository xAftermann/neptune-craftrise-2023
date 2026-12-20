
package neptune.mapping.packets;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S29PacketSoundEffect;

import java.lang.reflect.Field;

public class S29Packet {
    public static Field[] fields;
    public S29PacketSoundEffect packet;

    static {
        S29Packet.fields = new Field[6];
        final Field[] declaredFields = getClazz().getDeclaredFields();
        for (int i = 0; i < 4; ++i) {
            declaredFields[i].setAccessible(true);
            S29Packet.fields[i] = declaredFields[i];
        }
    }

    public S29Packet() {
        this.packet = new S29PacketSoundEffect();
    }

    public S29Packet(final String string, final double double2, final double double3, final double double4, final float float5, final float float6) {
        this.packet = new S29PacketSoundEffect(string, double2, double3, double4, float5, float6);
    }

    public S29Packet(final Packet packet) {
        this.packet = (S29PacketSoundEffect) packet;
    }

    private Object getField(final int integer) {
        try {
            return S29Packet.fields[integer].get(this.packet);
        } catch (IllegalArgumentException | IllegalAccessException ex) {
            return null;
        }
    }

    public String soundName() {
        return (String) this.getField(0);
    }

    public double posX() {
        return (int) this.getField(1) / 8.0;
    }

    public double posY() {
        return (int) this.getField(2) / 8.0;
    }

    public double posZ() {
        return (int) this.getField(3) / 8.0;
    }

    public float soundVolume() {
        return (float) this.getField(4);
    }

    public float soundPitch() {
        return (int) this.getField(5) / 63.0f;
    }

    public static Class getClazz() {
        return S29PacketSoundEffect.class;
    }
}
