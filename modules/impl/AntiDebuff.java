
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.modules.Category;

public class AntiDebuff extends SimpleModule {
    public AntiDebuff() {
        super(Category.PLAYER, 100, 1000);
    }

    @Override
    public void updateDelay() {
        if (isEnabled()) {
            MappingUtil.removePotionEffect(2); // Remove Poison effect
            MappingUtil.removePotionEffect(4); // Remove Slowness effect
            MappingUtil.removePotionEffect(9); // Remove Nausea effect
            MappingUtil.removePotionEffect(15); // Remove Blindness effect
            MappingUtil.removePotionEffect(17); // Remove Hunger effect
            super.updateDelay();
        }
    }

    @Override
    public String getName() {
        return "Anti Debuff";
    }
}
