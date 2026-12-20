
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.settings.IntegerSetting;
import net.minecraft.potion.PotionEffect;

public class HighJump extends SimpleModule {
    private static IntegerSetting a;

    static {
        HighJump.a = new IntegerSetting("Level", 0, 5, 127);
    }

    public HighJump() {
        super(Category.WORLD, 100, 1000);
    }

    @Override
    public void onDisable() {
        MappingUtil.removePotionEffect(8);
        super.onDisable();
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            MappingUtil.removePotionEffect(8);
            MappingUtil.addPotionEffect(new PotionEffect(8, Integer.MAX_VALUE, HighJump.a.getValue(), false, false));
            super.updateDelay();
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{HighJump.a};
    }

    @Override
    public String getName() {
        return "High Jump";
    }
}
