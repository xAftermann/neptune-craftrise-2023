
package neptune.settings;

import neptune.helper.NeptuneFontRenderer;
import neptune.settings.enums.RGBA;
import neptune.ui.ClickGuiMain;

public class ColorRGBSetting extends ComponentSetting {
    private int colorVal;

    public ColorRGBSetting(final String string, final int integer2, final int integer3, final int integer4) {
        super(null, string, new RGBComponent(integer2, RGBA.RED), new RGBComponent(integer3, RGBA.GREEN), new RGBComponent(integer4, RGBA.BLUE));
        this.onChange();
    }

    public int getRed() {
        return ((RGBComponent) components[0]).getValue();
    }

    public int getGreen() {
        return ((RGBComponent) components[1]).getValue();
    }

    public int getBlue() {
        return ((RGBComponent) components[2]).getValue();
    }

    public int getAlpha() {
        return 255;
    }

    public int getColor() {
        return this.colorVal;
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        super.drawScreen(integer1, integer2, float3, b);
        final int fontHeight = NeptuneFontRenderer.getFontHeight();
        ClickGuiMain.drawRect(this.getX() + this.getWidth() - fontHeight * 2 - 8, this.getY() + 4, fontHeight, fontHeight, this.colorVal);
    }

    @Override
    public void onChange() {
        this.colorVal = (this.getAlpha() << 24) + (this.getRed() << 16) + (this.getGreen() << 8) + this.getBlue();
    }
}
