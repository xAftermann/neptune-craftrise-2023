
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.modules.Category;
import neptune.modules.Module;
import net.minecraft.potion.PotionEffect;

public class NightVision extends Module {
    public static PotionEffect a;

    static {
        NightVision.a = new PotionEffect(16, Integer.MAX_VALUE, 0, false, false);
    }

    public NightVision() {
        super(Category.PLAYER);
    }

    @Override
    public void onDisable() {
        MappingUtil.removePotionEffect(16);
        super.onDisable();
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            MappingUtil.addPotionEffect(NightVision.a);
        }
    }

    @Override
    public String getName() {
        return "Night Vision";
    }
}
