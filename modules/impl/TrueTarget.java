
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import net.minecraft.entity.Entity;
import neptune.settings.ModeSetting;
import net.minecraft.entity.player.EntityPlayer;

public class TrueTarget extends Module {
    public static ModeSetting type;

    static {
        TrueTarget.type = new ModeSetting("Type", 0, ModeSetting.a("Write Name", "Attack Player", "Use Player"));
    }

    public TrueTarget() {
        super(Category.WORLD);
    }

    @Override
    public boolean onInteractWithEntitySendPacketEvent(final EntityPlayer entityPlayer, final Entity entity) {
        if (this.isEnabled() && entity instanceof EntityPlayer && TrueTarget.type.getSelectedIndex() == 2) {
            NeptuneGUI.playerName.setValue(MappingUtil.getProfileName(entity));
        }
        return false;
    }

    @Override
    public boolean onAttackEntityEvent(final EntityPlayer entityPlayer, final Entity entity) {
        if (this.isEnabled() && entity instanceof EntityPlayer && TrueTarget.type.getSelectedIndex() == 1) {
            NeptuneGUI.playerName.setValue(MappingUtil.getProfileName(entity));
        }
        return false;
    }

    @Override
    public void onEnable() {
        NeptuneGUI.trueTarget = true;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        NeptuneGUI.trueTarget = false;
        NeptuneGUI.foundTarget = false;
        super.onDisable();
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{TrueTarget.type, NeptuneGUI.playerName, NeptuneGUI.rangeSetting};
    }

    @Override
    public String getName() {
        return "True Target";
    }
}
