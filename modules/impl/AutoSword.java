
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.mapping.packets.C0DPacket;
import neptune.mapping.packets.C02ActionEnum;
import neptune.mapping.packets.C02Packet;
import neptune.helper.InventoryHelper;
import neptune.Utility;
import net.minecraft.network.Packet;
import neptune.settings.IntegerSetting;

public class AutoSword extends Module {
    public static IntegerSetting slot;
    public boolean changed;

    static {
        AutoSword.slot = new IntegerSetting("Slot", 1, 1, 9);
    }

    public AutoSword() {
        super(Category.COMBAT);
    }

    @Override
    public boolean onSendPacketEvent(final Packet packet, final boolean isClientPacket) {
        if (isEnabled() && !changed && Utility.getPlayer() != null && InventoryHelper.getCurrentItemSlot() != AutoSword.slot.getValue() - 1 && !isClientPacket && packet.getClass() == C02Packet.getClazz() && new C02Packet(packet).getAction() == C02ActionEnum.ATTACK) {
            changed = true;
            MappingUtil.sendPacket(new C0DPacket(AutoSword.slot.getValue() - 1).getPacket());
        }
        return false;
    }

    @Override
    public void onRender2DEvent() {
        if (isEnabled() && changed) {
            MappingUtil.sendPacket(new C0DPacket(InventoryHelper.getCurrentItemSlot()).getPacket());
            changed = false;
        }
    }

    @Override
    public void onEnable() {
        changed = false;
        super.onEnable();
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{AutoSword.slot};
    }

    @Override
    public String getName() {
        return "Auto Sword";
    }
}
