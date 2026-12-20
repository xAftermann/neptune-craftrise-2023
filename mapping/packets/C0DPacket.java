
package neptune.mapping.packets;

import net.minecraft.network.play.client.C0DPacketCloseWindow;

public class C0DPacket {
    public C0DPacketCloseWindow packet;

    public C0DPacket() {
        this.packet = new C0DPacketCloseWindow();
    }

    public C0DPacketCloseWindow getPacket() {
        return packet;
    }

    public C0DPacket(final int integer) {
        this.packet = new C0DPacketCloseWindow(integer);
    }

    public static Class getClazz() {
        return C0DPacketCloseWindow.class;
    }
}
