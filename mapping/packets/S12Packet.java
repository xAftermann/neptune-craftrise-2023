
package neptune.mapping.packets;

import net.minecraft.network.Packet;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.server.S12PacketEntityVelocity;

import java.lang.reflect.Field;

public class S12Packet {
    public static Field[] fields;
    public S12PacketEntityVelocity packet;

    static {
        S12Packet.fields = new Field[4];
        final Field[] declaredFields = getClazz().getDeclaredFields();
        for (int i = 0; i < 4; ++i) {
            declaredFields[i].setAccessible(true);
            S12Packet.fields[i] = declaredFields[i];
        }
    }

    public S12Packet() {
        this.packet = new S12PacketEntityVelocity();
    }

    public S12Packet(final Entity entity) {
        this.packet = new S12PacketEntityVelocity(entity);
    }

    public S12Packet(final int integer, final double double2, final double double3, final double double4) {
        this.packet = new S12PacketEntityVelocity(integer, double2, double3, double4);
    }

    public S12Packet(final Packet packet) {
        this.packet = (S12PacketEntityVelocity) packet;
    }

    private Object getField(final int integer) {
        try {
            return S12Packet.fields[integer].get(this.packet);
        } catch (IllegalArgumentException | IllegalAccessException ex) {
            return null;
        }
    }

    private void setField(final int integer, final Object object) {
        try {
            S12Packet.fields[integer].set(this.packet, object);
        } catch (IllegalArgumentException ex) {
        } catch (IllegalAccessException ex2) {
        }
    }

    public int getEntityID() {
        return (int) this.getField(0);
    }

    public void setEntityID(final int integer) {
        this.setField(0, integer);
    }

    public int getMotionX() {
        return (int) this.getField(1);
        //return ((S12Protection) this.getField(1)).get(Neptune.zkmParam);
    }

    public void setMotionX(final int integer) {
        this.setField(1, integer);
        //((S12Protection) this.getField(1)).set(integer);
    }

    public int getMotionY() {
        //return ((S12Protection) this.getField(2)).get(Neptune.zkmParam);
        return (int) this.getField(2);
    }

    public void setMotionY(final int integer) {
        //((S12Protection) this.getField(2)).set(integer);
        this.setField(2, integer);
    }

    public int getMotionZ() {
        //return ((S12Protection) this.getField(3)).get(Neptune.zkmParam);
        return (int) this.getField(3);
    }

    public void setMotionZ(final int integer) {
        //((S12Protection) this.getField(3)).set(integer);
        this.setField(3, integer);
    }

    public static Class getClazz() {
        return S12PacketEntityVelocity.class;
    }
}
