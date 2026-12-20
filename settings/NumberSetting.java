
package neptune.settings;

import neptune.helper.NeptuneFontRenderer;

public class NumberSetting extends Setting {
    public String label;
    public int value;
    public boolean enabled;

    public NumberSetting(final String string) {
        super(0, 0, 0, getDefaultHeight(), null);
        this.value = 0;
        this.enabled = false;
        this.label = string;
    }

    public static int getDefaultHeight() {
        return NeptuneFontRenderer.getFontHeight() + 13;
    }
}
