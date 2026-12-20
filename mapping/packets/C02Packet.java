
package neptune.mapping.packets;

import net.minecraft.network.Packet;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C02PacketUseEntity;

public class C02Packet {
    public C02PacketUseEntity packet;

    public C02Packet(final Entity entity, final C02ActionEnum n) {
        this.packet = null;
        this.packet = new C02PacketUseEntity(entity, C02Act.getAction(n));
    }

    public C02Packet() {
        this.packet = new C02PacketUseEntity();
    }

    public C02Packet(final Packet packet) {
        this.packet = (C02PacketUseEntity) packet;
    }

    public int getEntityID() {
        return this.packet.entityId;
    }

    public void setEntityID(final int integer) {
        this.packet.entityId = integer;
    }

    public C02ActionEnum getAction() {
        return C02ActionEnum.values()[(this.packet.getAction()).ordinal()];
    }

    public void setAction(final C02ActionEnum n) {
        this.packet.action = C02Act.getAction(n);
    }

    public static Class getClazz() {
        return C02PacketUseEntity.class;
    }
}
