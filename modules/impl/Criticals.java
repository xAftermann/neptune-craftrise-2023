
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import net.minecraft.entity.Entity;
import neptune.mapping.MappingUtil;
import neptune.mapping.packets.C02ActionEnum;
import neptune.mapping.packets.C02Packet;
import neptune.mapping.packets.C06Packet;
import neptune.mapping.packets.C05Packet;
import neptune.mapping.packets.C03Packet;
import neptune.mapping.packets.C04Packet;
import net.minecraft.network.Packet;

public class Criticals extends Module {
    public int criticalCount;
    public boolean isSendingPackets;
    public boolean isCooldown;

    public Criticals() {
        super(Category.COMBAT);
        this.criticalCount = 0;
    }

    @Override
    public boolean onSendPacketEvent(final Packet packet, final boolean boolean2) {
        if (!this.isCooldown && !boolean2) {
            final Class<? extends Packet> class1 = packet.getClass();
            final boolean isC04Packet = class1 == C04Packet.getClazz();
            final boolean isC03Packet = class1 == C03Packet.getClazz();
            final boolean isC05Packet = class1 == C05Packet.getClazz();
            final boolean isC06Packet = class1 == C06Packet.j();
            if (class1 == C02Packet.getClazz()) {
                if (this.isEnabled() && !this.isSendingPackets && new C02Packet(packet).getAction() == C02ActionEnum.ATTACK) {
                    this.isSendingPackets = true;
                    this.isCooldown = true;
                    MappingUtil.sendPacket(new C04Packet(MappingUtil.getPosX(), MappingUtil.getPosY() + 0.11, MappingUtil.getPrevPosZ(), false).packetPlayer);
                    MappingUtil.sendPacket(new C04Packet(MappingUtil.getPosX(), MappingUtil.getPosY() + 0.1100013579, MappingUtil.getPrevPosZ(), false).packetPlayer);
                    MappingUtil.sendPacket(new C04Packet(MappingUtil.getPosX(), MappingUtil.getPosY() + 1.3579E-6, MappingUtil.getPrevPosZ(), false).packetPlayer);
                    this.isCooldown = false;
                    this.criticalCount += 3;
                }
            } else if (isC04Packet || isC03Packet || isC05Packet || isC06Packet) {
                if (new C03Packet(packet).isOnGround()) {
                    this.isSendingPackets = false;
                }
                if (this.criticalCount > 0) {
                    --this.criticalCount;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean onCanAttackEvent(final Entity entity) {
        if (this.isEnabled() && MappingUtil.isOnGround()) {
            MappingUtil.setFallDistance(1.0E-4f);
        }
        return false;
    }

    @Override
    public void onEnable() {
        this.criticalCount = 0;
        this.isCooldown = false;
        super.onEnable();
    }

    @Override
    public String getName() {
        return "Criticals";
    }
}
