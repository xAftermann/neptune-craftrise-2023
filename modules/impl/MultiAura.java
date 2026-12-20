
package neptune.modules.impl;

import neptune.NeptuneGUI;
import neptune.Utility;
import neptune.helper.FriendHelper;
import neptune.mapping.MappingUtil;
import neptune.modules.Category;
import neptune.settings.FloatSetting;
import neptune.settings.IntegerSetting;
import neptune.settings.Setting;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;

import java.util.List;

public class MultiAura extends SimpleModule {
    public static IntegerSetting limitSetting;
    public static FloatSetting rangeSetting;

    static {
        MultiAura.limitSetting = new IntegerSetting("Limit", 1, 5, 20);
        MultiAura.rangeSetting = new FloatSetting("Range", 1.0f, 4.15f, 10.0f, 0.05f);
    }

    public MultiAura() {
        super(Category.COMBAT, 140, 500);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            int n = MultiAura.limitSetting.getValue();
            final List<EntityPlayer> playerEntities = Utility.getWorld().playerEntities;
            for (int i = playerEntities.size() - 1; i >= 0; --i) {
                final EntityPlayer entity = playerEntities.get(i);
                if (n > 0 && !(entity instanceof EntityPlayerSP) && (!NeptuneGUI.foundTarget || NeptuneGUI.target != entity) && !MappingUtil.isDead(entity) && MappingUtil.getHealth(entity) > 0.0f && !FriendHelper.isBlack(MappingUtil.getProfileName(entity))) {
                    final double n2 = MappingUtil.getPosX(entity) - MappingUtil.getPosX();
                    final double n3 = MappingUtil.getPosY(entity) - MappingUtil.getPosY();
                    final double n4 = MappingUtil.getPrevPosZ(entity) - MappingUtil.getPrevPosZ();
                    if (Math.sqrt(n2 * n2 + n3 * n3 + n4 * n4) <= MultiAura.rangeSetting.getValue()) {
                        MappingUtil.attack(entity);
                        if (--n < 1) {
                            break;
                        }
                    }
                }
            }
            if (n < MultiAura.limitSetting.getValue()) {
                super.updateDelay();
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{MultiAura.limitSetting, MultiAura.rangeSetting};
    }

    @Override
    public String getName() {
        return "Multi Aura";
    }
}
