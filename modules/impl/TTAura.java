
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.settings.BooleanSetting;

public class TTAura extends SimpleModule {
    public static BooleanSetting a;

    static {
        TTAura.a = new BooleanSetting("Look target", false);
    }

    public TTAura() {
        super(Category.COMBAT, 140, 500);
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled() && NeptuneGUI.foundTarget) {
            if (TTAura.a.enabled) {
                MappingUtil.updateEntityRotation(NeptuneGUI.target);
            }
            MappingUtil.attack(NeptuneGUI.target);
            super.updateDelay();
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{TTAura.a};
    }

    @Override
    public String getName() {
        return "TT Aura";
    }
}
