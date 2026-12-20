
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;

import java.util.List;

import neptune.mapping.MappingUtil;
import neptune.helper.TargetsHelper;
import net.minecraft.entity.Entity;
import neptune.Utility;
import neptune.settings.FloatSetting;
import neptune.settings.IntegerSetting;
import net.minecraft.entity.EntityLivingBase;

public class MobAura extends SimpleModule {
    public static IntegerSetting a;
    public static FloatSetting b;

    static {
        MobAura.a = new IntegerSetting("Limit", 1, 5, 20);
        MobAura.b = new FloatSetting("Range", 1.0f, 4.15f, 10.0f, 0.05f);
    }

    public MobAura() {
        super(Category.COMBAT, 140, 500);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            int n = MobAura.a.getValue();
            final List<Entity> g = Utility.getWorld().loadedEntityList;
            for (int i = g.size() - 1; i >= 0; --i) {
                final Entity entity = g.get(i);
                if (TargetsHelper.getCategory(entity, false) == TargetsHelper.MOB && entity instanceof EntityLivingBase && !MappingUtil.isDead((EntityLivingBase) entity) && MappingUtil.getHealth((EntityLivingBase) entity) > 0.0f) {
                    final double n2 = MappingUtil.getPosX(entity) - MappingUtil.getPosX();
                    final double n3 = MappingUtil.getPosY(entity) - MappingUtil.getPosY();
                    final double n4 = MappingUtil.getPrevPosZ(entity) - MappingUtil.getPrevPosZ();
                    if (Math.sqrt(n2 * n2 + n3 * n3 + n4 * n4) <= MobAura.b.getValue()) {
                        MappingUtil.attack(entity);
                        if (--n < 1) {
                            break;
                        }
                    }
                }
            }
            if (n < MobAura.a.getValue()) {
                super.updateDelay();
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{MobAura.a, MobAura.b};
    }

    @Override
    public String getName() {
        return "Mob Aura";
    }
}
