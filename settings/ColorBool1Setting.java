
package neptune.settings;

import neptune.helper.NeptuneFontRenderer;
import neptune.settings.enums.RGBA;
import neptune.ui.ClickGuiMain;

public class ColorBool1Setting extends ComponentSetting {
    private int color;

    public ColorBool1Setting(final String string, final boolean boolean2, final int integer3, final int integer4, final int integer5, final int integer6) {
        super(null, string, new BooleanSetting("Enable", boolean2), new RGBComponent(integer3, RGBA.RED), new RGBComponent(integer4, RGBA.GREEN), new RGBComponent(integer5, RGBA.BLUE), new RGBComponent(integer6, RGBA.ALPHA));
        this.onChange();
    }

    public boolean isEnabled() {
        return ((BooleanSetting) this.components[0]).enabled;
    }

    public int getRed() {
        return ((RGBComponent) this.components[1]).getValue();
    }

    public int getGreen() {
        return ((RGBComponent) this.components[2]).getValue();
    }

    public int getBlue() {
        return ((RGBComponent) this.components[3]).getValue();
    }

    public int getAlpha() {
        return ((RGBComponent) this.components[4]).getValue();
    }

    public int getColor() {
        return this.isEnabled() ? this.color : 0;
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        super.drawScreen(integer1, integer2, float3, b);
        final int fontHeight = NeptuneFontRenderer.getFontHeight();
        ClickGuiMain.drawRect(this.getX() + this.getWidth() - fontHeight * 2 - 8, this.getY() + 4, fontHeight, fontHeight, this.color);
    }

    @Override
    public void onChange() {
        this.color = (this.getAlpha() << 24) + (this.getRed() << 16) + (this.getGreen() << 8) + this.getBlue();
    }
}
