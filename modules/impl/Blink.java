
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.helper.RenderHelper;
import neptune.mapping.packets.C02ActionEnum;
import neptune.mapping.packets.C02Packet;
import neptune.Utility;
import java.util.Iterator;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;
import neptune.mapping.MappingUtil;
import java.util.ArrayList;
import java.util.List;
import neptune.settings.ColorSetting;
import neptune.settings.ModeSetting;

public class Blink extends SimpleModule
{
    public static ModeSetting type;
    public static ColorSetting color;
    public List packetList;
    public double minX;
    public double minY;
    public double minZ;
    public double sizeX;
    public double sizeY;
    public double sizeZ;
    public boolean isBlinking;
    
    static {
        Blink.type = new ModeSetting("Type", 0, ModeSetting.a("Delay", "Attack", "Attack And Delay", "Just Disable"));
        Blink.color = new ColorSetting("Color", 128, 128, 128, 192);
    }
    
    public Blink() {
        super(Category.COMBAT, 2000, 10000);
        this.packetList = new ArrayList();
    }
    
    public void saveBoundingBox() {
        final AxisAlignedBB entityBoundingBox = MappingUtil.getEntityBoundingBox();
        this.minX = entityBoundingBox.minX;
        this.minY = entityBoundingBox.minY;
        this.minZ = entityBoundingBox.minZ;
        this.sizeX = entityBoundingBox.maxX - this.minX;
        this.sizeY = entityBoundingBox.maxY - this.minY;
        this.sizeZ = entityBoundingBox.maxZ - this.minZ;
    }
    
    public void sendSavedPackets() {
        this.isBlinking = true;
        final Iterator<Packet> iterator = this.packetList.iterator();
        while (iterator.hasNext()) {
            MappingUtil.sendPacket(iterator.next());
        }
        this.isBlinking = false;
        this.packetList.clear();
        this.saveBoundingBox();
    }
    
    @Override
    public void onWorldChangeEvent() {
        this.saveBoundingBox();
    }
    
    @Override
    public boolean onSendPacketEvent(final Packet packet, final boolean boolean2) {
        if (!this.isEnabled() || this.isBlinking || boolean2) {
            return false;
        }
        if (Utility.getPlayer() == null) {
            this.packetList.clear();
            return false;
        }
        this.packetList.add(packet);
        if ((Blink.type.getSelectedIndex() == 1 || Blink.type.getSelectedIndex() == 2) && packet.getClass() == C02Packet.getClazz() && new C02Packet(packet).getAction() == C02ActionEnum.ATTACK) {
            this.sendSavedPackets();
        }
        return true;
    }
    
    @Override
    public void updateDelay() {
        if (this.isEnabled() && (Blink.type.getSelectedIndex() == 0 || Blink.type.getSelectedIndex() == 2)) {
            this.sendSavedPackets();
            super.updateDelay();
        }
    }
    
    @Override
    public void onRenderParticlesEvent(final float float1) {
        if (this.isEnabled()) {
            RenderHelper.drawOutlinedBoundingBox(this.minX, this.minY, this.minZ, this.sizeX, this.sizeY, this.sizeZ, Blink.color.getRed(), Blink.color.getGreen(), Blink.color.getBlue(), Blink.color.getAlpha());
        }
    }
    
    @Override
    public void onEnable() {
        this.isBlinking = false;
        this.saveBoundingBox();
        super.onEnable();
    }
    
    @Override
    public void onDisable() {
        this.sendSavedPackets();
        super.onDisable();
    }
    
    @Override
    public Setting[] getSettings() {
        return new Setting[] { Blink.type, Blink.color };
    }
    
    @Override
    public String getName() {
        return "Blink";
    }
}
