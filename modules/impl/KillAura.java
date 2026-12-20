
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.helper.FriendHelper;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import neptune.mapping.MappingUtil;
import neptune.Utility;
import neptune.NeptuneGUI;
import neptune.settings.FloatSetting;
import neptune.settings.BooleanSetting;
import net.minecraft.entity.player.EntityPlayer;

public class KillAura extends SimpleModule {
    public static BooleanSetting lookTargetSetting;
    public static FloatSetting rangeSetting;

    static {
        KillAura.lookTargetSetting = new BooleanSetting("Look target", false);
        KillAura.rangeSetting = new FloatSetting("Range", 1.0f, 4.15f, 10.0f, 0.05f);
    }

    public KillAura() {
        super(Category.COMBAT, 3, true, 140, 500);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            if (NeptuneGUI.foundTarget) {
                Object entity = null;
                double n = KillAura.rangeSetting.getValue();
                for (final EntityPlayer entityPlayer : Utility.getWorld().playerEntities) {
                    if (!(entityPlayer instanceof EntityPlayerSP) && (!NeptuneGUI.foundTarget || NeptuneGUI.target != entityPlayer) && !MappingUtil.isDead(entityPlayer) && MappingUtil.getHealth(entityPlayer) > 0.0f && !FriendHelper.isBlack(MappingUtil.getProfileName(entityPlayer))) {
                        final double n2 = MappingUtil.getPosX(entityPlayer) - MappingUtil.getPosX();
                        final double n3 = MappingUtil.getPosY(entityPlayer) - MappingUtil.getPosY();
                        final double n4 = MappingUtil.getPrevPosZ(entityPlayer) - MappingUtil.getPrevPosZ();
                        final double sqrt = Math.sqrt(n2 * n2 + n3 * n3 + n4 * n4);
                        if (sqrt >= n) {
                            continue;
                        }
                        n = sqrt;
                        entity = entityPlayer;
                    }
                }
                if (entity != null) {
                    MappingUtil.attack((Entity) entity);
                    super.updateDelay();
                }
            } else if (NeptuneGUI.range <= KillAura.rangeSetting.getValue() && NeptuneGUI.range >= 0.0) {
                if (KillAura.lookTargetSetting.enabled) {
                    MappingUtil.updateEntityRotation(NeptuneGUI.target);
                }
                MappingUtil.attack(NeptuneGUI.target);
                super.updateDelay();
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{KillAura.lookTargetSetting, KillAura.rangeSetting};
    }

    @Override
    public String getName() {
        return "Kill Aura";
    }
}
