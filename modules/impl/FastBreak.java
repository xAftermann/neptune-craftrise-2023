
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.Utility;
import neptune.settings.FloatSetting;

public class FastBreak extends Module {
    public static FloatSetting speed = new FloatSetting("Speed", 0.3f, 0.7f, 0.95f, 0.05f);

    public FastBreak() {
        super(Category.PLAYER);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            Utility.getPlayerController().blockHitDelay = 0;
            if (Utility.getPlayerController().curBlockDamageMP > 1.0f - FastBreak.speed.getValue()) {
                Utility.getPlayerController().curBlockDamageMP = 1.0f;
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{FastBreak.speed};
    }

    @Override
    public String getName() {
        return "Fast Break";
    }
}
