
package neptune.mapping.packets;

import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;

import java.lang.reflect.Field;

public class C03Packet {
    public static Field[] fields;
    public C03PacketPlayer packetPlayer;

    static {
        C03Packet.fields = new Field[8];
        final Field[] declaredFields = getClazz().getDeclaredFields();
        for (int i = 0; i < 8; ++i) {
            declaredFields[i].setAccessible(true);
            C03Packet.fields[i] = declaredFields[i];
        }
    }

    public C03Packet(final boolean boolean1) {
        this.packetPlayer = null;
        this.packetPlayer = new C03PacketPlayer(boolean1);
    }

    public C03Packet() {
        this.packetPlayer = new C03PacketPlayer();
    }

    public C03Packet(final Packet packet) {
        this.packetPlayer = (C03PacketPlayer) packet;
    }

    private Object getField(final int integer) {
        try {
            return C03Packet.fields[integer].get(this.packetPlayer);
        } catch (IllegalArgumentException | IllegalAccessException ex) {
            return null;
        }
    }

    private void setField(final int integer, final Object object) {
        try {
            C03Packet.fields[integer].set(this.packetPlayer, object);
        } catch (IllegalArgumentException ex) {
        } catch (IllegalAccessException ex2) {
        }
    }

    public double getX() {
        return (double) this.getField(0);
    }

    public void setX(final double double1) {
        this.setField(0, double1);
    }

    public double getY() {
        return (double) this.getField(1);
    }

    public void setY(final double double1) {
        this.setField(1, double1);
    }

    public double getZ() {
        return (double) this.getField(2);
    }

    public void setZ(final double double1) {
        this.setField(2, double1);
    }

    public float getYaw() {
        return (float) this.getField(3);
    }

    public void setYaw(final float float1) {
        this.setField(3, float1);
    }

    public float getPitch() {
        return (float) this.getField(4);
    }

    public void setPitch(final float float1) {
        this.setField(4, float1);
    }

    public boolean isOnGround() {
        return (boolean) this.getField(5);
    }

    public void setOnGround(final boolean boolean1) {
        this.setField(5, boolean1);
    }

    public boolean isMoving() {
        return (boolean) this.getField(6);
    }

    public void setMoving(final boolean boolean1) {
        this.setField(6, boolean1);
    }

    public boolean isRotating() {
        return (boolean) this.getField(7);
    }

    public void setRotating(final boolean boolean1) {
        this.setField(7, boolean1);
    }

    public static Class getClazz() {
        return C03PacketPlayer.class;
    }
}
