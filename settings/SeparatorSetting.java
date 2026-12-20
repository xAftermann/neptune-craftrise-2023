
package neptune.settings;

import neptune.ui.ClickGuiMain;

public class SeparatorSetting extends ComponentSetting {
    public SeparatorSetting(final Setting setting, final String string, final Setting... arr) {
        super(setting, string, arr);
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        super.drawScreen(integer1, integer2, float3, b);
        b.drawRect(this.getX(), this.getY(), 2, this.getHeight(), true);
    }
}
