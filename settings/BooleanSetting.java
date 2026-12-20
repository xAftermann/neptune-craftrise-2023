
package neptune.settings;

import neptune.helper.RenderHelper;
import neptune.helper.NeptuneFontRenderer;
import neptune.ui.ClickGuiMain;

public class BooleanSetting extends Setting {
    public String name;
    public boolean enabled;

    public BooleanSetting(final String string, final boolean boolean2, final Setting setting) {
        super(setting);
        this.name = string;
        this.enabled = boolean2;
    }

    public BooleanSetting(final String string, final boolean boolean2) {
        this(string, boolean2, null);
    }

    public BooleanSetting(final String string) {
        this(string, false, null);
    }

    public static BooleanSetting[] a(final String... arr) {
        final BooleanSetting[] array = new BooleanSetting[arr.length];
        for (int i = 0; i < arr.length; ++i) {
            array[i] = new BooleanSetting(arr[i]);
        }
        return array;
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        this.renderComponent(false, b);
        b.drawString(this.name, this.getX() + 4, this.getY() + 4);
        final boolean b2 = (this.enabled && !b.isSettingOpen(this)) || (!this.enabled && b.isSettingOpen(this));
        final int fontHeight = NeptuneFontRenderer.getFontHeight();
        if (b2) {
            b.drawRect(this.getX() + this.getWidth() - fontHeight - 4, this.getY() + 4, fontHeight, fontHeight, true);
        } else {
            RenderHelper.drawBorderedRect(this.getX() + this.getWidth() - fontHeight - 4, this.getY() + 4, fontHeight, fontHeight, b.getForegroundColor());
        }
    }

    @Override
    public void mouseReleased(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        this.enabled = !this.enabled;
        b.setCurrentSetting(null);
    }

    @Override
    public void readSettings(final byte[] arr) {
        if (arr.length > 0) {
            this.enabled = (arr[0] != 0);
        }
    }

    @Override
    public byte[] writeSettings() {
        return new byte[]{(byte) (this.enabled ? 1 : 0)};
    }
}
