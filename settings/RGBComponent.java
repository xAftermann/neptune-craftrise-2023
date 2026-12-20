
package neptune.settings;

import neptune.helper.NativeBufferHelper;
import neptune.settings.enums.RGBA;
import neptune.ui.ClickGuiMain;

public class RGBComponent extends Setting {
    public static final int MAX_VALUE = 255;
    private final RGBA colorEnum;
    private byte value;
    private int sliderPosition;
    public boolean isDragging;

    public RGBComponent(final int value, final RGBA colorEnum) {
        super(0, 0, 0, NumberSetting.getDefaultHeight(), null);
        this.sliderPosition = 0;
        this.isDragging = false;
        this.value = (byte) value;
        this.colorEnum = colorEnum;
    }

    public int calculateSliderPosition() {
        final int minX = this.getX() + 4;
        final int maxX = minX + this.getWidth() - 8;
        return (int) ((maxX - minX) * (double) this.getValue() / MAX_VALUE) + minX;
    }

    public void setValue(final int value) {
        final int minX = this.getX() + 4;
        final int maxX = minX + this.getWidth() - 8;

        if (value >= maxX) {
            this.updateValue((byte) (-1));
            this.sliderPosition = maxX;
        } else if (value <= minX) {
            this.updateValue((byte) 0);
            this.sliderPosition = minX;
        } else {
            double offset;
            double interval;
            int index;

            for (offset = value - minX, interval = (maxX - minX) / (double) MAX_VALUE, index = 0; offset > interval; offset -= interval, ++index) {
            }

            if (offset > interval / 2.0) {
                ++index;
            }

            this.updateValue((byte) index);
            this.sliderPosition = (int) (interval * index + minX);
        }
    }

    public void updateValue(final byte newValue) {
        if (this.value != newValue) {
            this.value = newValue;
            if (this.getParent() != null) {
                this.getParent().onChange();
            }
        }
    }

    public int getValue() {
        return NativeBufferHelper.getUnsignedByte(this.value);
    }

    @Override
    public void drawScreen(final int mouseX, final int mouseY, final float partialTicks, final ClickGuiMain clickGui) {
        this.renderComponent(false, clickGui);
        clickGui.drawString(this.colorEnum.toString() + "; " + this.getValue(), this.getX() + 4, this.getY() + 4);
        final int sliderY = this.getY() + this.getHeight() - 6;
        clickGui.drawRect(this.getX() + 4, sliderY, this.getWidth() - 8, 1, true);
        clickGui.drawRect(this.sliderPosition - 1, sliderY - 3, 2, 7, true);
    }

    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        this.mouseDragged(mouseX - clickGui.lastMouseX, mouseY, mouseButton, clickGui);
    }

    @Override
    public void onClicked(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        this.isDragging = mouseY < this.getY() + this.getHeight() - 2 && mouseY > this.getY() + this.getHeight() - 10 && mouseX > this.getX() + 3 && mouseX < this.getX() + this.getWidth() - 3;
    }

    @Override
    public void mouseDragged(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        if (this.isDragging) {
            this.setValue(clickGui.lastMouseX + mouseX);
        }
    }

    @Override
    public void setX(final int x) {
        super.setX(x);
        this.sliderPosition = this.calculateSliderPosition();
    }

    @Override
    public void setWidth(final int width) {
        super.setWidth(width);
        this.sliderPosition = this.calculateSliderPosition();
    }

    @Override
    public void readSettings(final byte[] data) {
        if (data.length > 0) {
            this.updateValue(data[0]);
            this.sliderPosition = this.calculateSliderPosition();
        }
    }

    @Override
    public byte[] writeSettings() {
        return new byte[]{this.value};
    }
}
