
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.Utility;
import neptune.mapping.MappingUtil;
import neptune.settings.StringSetting;
import neptune.settings.BooleanSetting;

public class FakeName extends SimpleModule {
    public static BooleanSetting reverse;
    public static StringSetting name;
    public String originalName;

    static {
        FakeName.reverse = new BooleanSetting("Reverse");
        FakeName.name = new StringSetting("Neptune");
    }

    public FakeName() {
        super(Category.TROLL, 1000, 3000);
        this.originalName = null;
    }

    @Override
    public void onEnable() {
        this.originalName = MappingUtil.getProfileName();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        Utility.getPlayer().setCustomNameTag(this.originalName);
        super.onDisable();
    }

    @Override
    public void updateDelay() {
        if (super.isEnabled()) {
            Utility.getPlayer().setCustomNameTag(name.getValue());
            super.updateDelay();
        }
    }

    @Override
    public boolean isEnabled() {
        return FakeName.reverse.enabled == (!super.isEnabled());
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{FakeName.reverse, FakeName.name};
    }

    @Override
    public String getName() {
        return "Fake Name";
    }
}
