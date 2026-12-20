
package neptune.mapping.packets;

import net.minecraft.network.Packet;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;

public class C08Packet {
    public C08PacketPlayerBlockPlacement packet;

    public C08Packet(final BlockPos blockPos, final int integer, final ItemStack itemStack, final float float4, final float float5, final float float6) {
        this.packet = null;
        this.packet = new C08PacketPlayerBlockPlacement(blockPos, integer, itemStack, float4, float5, float6);
    }

    public C08PacketPlayerBlockPlacement getPacket() {
        return packet;
    }

    public C08Packet(final ItemStack itemStack) {
        this.packet = new C08PacketPlayerBlockPlacement(itemStack);
    }

    public C08Packet() {
        this.packet = new C08PacketPlayerBlockPlacement();
    }

    public C08Packet(final Packet packet) {
        final C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement = (C08PacketPlayerBlockPlacement) packet;
        this.packet = c08PacketPlayerBlockPlacement;
    }

    public static Class getClazz() {
        return C08PacketPlayerBlockPlacement.class;
    }
}
