
package neptune.settings;

import neptune.ui.ClickGuiMain;

public class BoolModeSetting extends BooleanSetting {
    public BoolModeSetting(final String string) {
        super(string);
    }

    @Override
    public void mouseReleased(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        super.mouseReleased(integer1, integer2, integer3, b);
        this.getParent().onChange();
    }

    @Override
    public void readSettings(final byte[] arr) {
    }

    @Override
    public byte[] writeSettings() {
        return null;
    }
}
