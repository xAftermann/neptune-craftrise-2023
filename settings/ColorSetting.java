
package neptune.settings;

import neptune.helper.NeptuneFontRenderer;
import neptune.settings.enums.RGBA;
import neptune.ui.ClickGuiMain;

public class ColorSetting extends ComponentSetting {
    private int colorValue;

    public ColorSetting(final String string, final int integer2, final int integer3, final int integer4, final int integer5) {
        super(null, string, new RGBComponent(integer2, RGBA.RED), new RGBComponent(integer3, RGBA.GREEN), new RGBComponent(integer4, RGBA.BLUE), new RGBComponent(integer5, RGBA.ALPHA));
        this.updateColorValue();
    }

    public ColorSetting(final String string, final int integer2, final int integer3, final int integer4) {
        this(string, integer2, integer3, integer4, 255);
    }

    public int getRed() {
        return ((RGBComponent) this.components[0]).getValue();
    }

    public int getGreen() {
        return ((RGBComponent) this.components[1]).getValue();
    }

    public int getBlue() {
        return ((RGBComponent) components[2]).getValue();
    }

    public int getAlpha() {
        return ((RGBComponent) components[3]).getValue();
    }

    public int getColor() {
        return this.colorValue;
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        super.drawScreen(integer1, integer2, float3, b);
        final int fontHeight = NeptuneFontRenderer.getFontHeight();
        ClickGuiMain.drawRect(this.getX() + this.getWidth() - fontHeight * 2 - 8, this.getY() + 4, fontHeight, fontHeight, this.colorValue);
    }

    public void updateColorValue() {
        this.colorValue = (this.getAlpha() << 24) + (this.getRed() << 16) + (this.getGreen() << 8) + this.getBlue();
    }
}
