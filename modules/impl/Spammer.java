i
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.mapping.MappingUtil;
import neptune.settings.ListSetting;

public class Spammer extends SimpleModule {
    public static ListSetting msgSetting;
    public int b;

    static {
        Spammer.msgSetting = new ListSetting("!Neptune");
    }

    public Spammer() {
        super(Category.WORLD, 3000, 30000);
        this.b = 0;
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
            if (this.b >= Spammer.msgSetting.getValues().size()) {
                this.b = 0;
            }
            MappingUtil.sendMessage(Spammer.msgSetting.getValue(this.b));
            ++this.b;
            super.updateDelay();
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Spammer.msgSetting};
    }

    @Override
    public String getName() {
        return "Spammer";
    }
}
