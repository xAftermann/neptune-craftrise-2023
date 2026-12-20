
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.mapping.packets.C04Packet;
import neptune.mapping.packets.C03Packet;
import neptune.mapping.packets.C06Packet;
import neptune.mapping.packets.C05Packet;
import net.minecraft.network.Packet;

import java.util.Random;

import neptune.settings.BooleanSetting;

public class FakeRotation extends Module {
    public static BooleanSetting extraPackets;
    public static Random random;
    public boolean fake;

    static {
        FakeRotation.extraPackets = new BooleanSetting("Extra packets");
        FakeRotation.random = new Random();
    }

    public FakeRotation() {
        super(Category.TROLL);
    }

    @Override
    public boolean onSendPacketEvent(final Packet packet, final boolean boolean2) {
        if (this.isEnabled() && !boolean2 && !this.fake) {
            final Class<? extends Packet> class1 = packet.getClass();
            final boolean b = class1 == C05Packet.getClazz();
            final boolean b2 = class1 == C06Packet.j();
            final boolean b3 = class1 == C03Packet.getClazz();
            final boolean b4 = class1 == C04Packet.getClazz();
            if (b || b2 || b3 || b4) {
                final C03Packet c03Packet = new C03Packet(packet);
                if (b || b2) {
                    c03Packet.setYaw((float) FakeRotation.random.nextInt(360));
                    c03Packet.setPitch((float) (FakeRotation.random.nextInt(180) - 90));
                } else if (FakeRotation.extraPackets.enabled) {
                    final C03Packet c03Packet2 = b3 ? new C05Packet((float) FakeRotation.random.nextInt(360), (float) (FakeRotation.random.nextInt(180) - 90), c03Packet.isOnGround()) : new C06Packet(c03Packet.getX(), c03Packet.getY(), c03Packet.getZ(), (float) FakeRotation.random.nextInt(360), (float) (FakeRotation.random.nextInt(180) - 90), c03Packet.isOnGround());
                    this.fake = true;
                    MappingUtil.sendPacket((Packet) c03Packet2.packetPlayer);
                    this.fake = false;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void onEnable() {
        this.fake = false;
        super.onEnable();
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{FakeRotation.extraPackets};
    }

    @Override
    public String getName() {
        return "Fake Rotation";
    }
}
