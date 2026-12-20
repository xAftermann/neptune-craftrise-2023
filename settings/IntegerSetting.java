
package neptune.settings;

import neptune.helper.NativeBufferHelper;
import neptune.ui.ClickGuiMain;

public class IntegerSetting extends NumberSetting {
    private final int minValue;
    private int maxValue;
    private int currentValue;
    private final int step;

    public IntegerSetting(final String name, final int minValue, final int currentValue, final int maxValue, final int step) {
        super(name);
        this.minValue = minValue;
        this.currentValue = currentValue;
        this.maxValue = maxValue;
        this.step = step;
    }

    public IntegerSetting(final String name, final int minValue, final int currentValue, final int maxValue) {
        this(name, minValue, currentValue, maxValue, 1);
    }

    public int calculateSliderPos() {
        return (int) ((getWidth() - 8) / ((maxValue - minValue) / (double) step) * ((currentValue - minValue) / step) + getX() + 4.0);
    }

    public void setValue(final int newValue) {
        final int minSliderPos = getX() + 4;
        final int maxSliderPos = minSliderPos + getWidth() - 8;
        if (newValue >= maxSliderPos) {
            currentValue = maxValue;
            value = maxSliderPos;
        } else if (newValue <= minSliderPos) {
            currentValue = minValue;
            value = minSliderPos;
        } else {
            double remainder;
            double stepSizeLength;
            double stepCount;
            for (remainder = newValue - minSliderPos, stepSizeLength = (maxSliderPos - minSliderPos) / ((maxValue - minValue) / (double) step), stepCount = 0.0; remainder > stepSizeLength; remainder -= stepSizeLength, ++stepCount) {
            }
            if (remainder > stepSizeLength / 2.0) {
                ++stepCount;
            }
            currentValue = (int) (step * stepCount + minValue);
            value = (int) (stepSizeLength * stepCount + minSliderPos);
        }
    }

    public int getValue() {
        return currentValue;
    }

    @Override
    public void drawScreen(final int mouseX, final int mouseY, final float partialTicks, final ClickGuiMain clickGui) {
        renderComponent(false, clickGui);
        clickGui.drawString(this.label + "; " + maxValue, getX() + 4, getY() + 4);
        final int lineY = getY() + getHeight() - 6;
        clickGui.drawRect(getX() + 4, lineY, getWidth() - 8, 1, true);
        clickGui.drawRect(value - 1, lineY - 3, 2, 7, true);
    }

    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        mouseDragged(mouseX - clickGui.lastMouseX, mouseY, mouseButton, clickGui);
    }

    @Override
    public void onClicked(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        this.enabled = mouseY < getY() + getHeight() - 2 && mouseY > getY() + getHeight() - 10 && mouseX > getX() + 3 && mouseX < getX() + getWidth() - 3;
    }

    @Override
    public void mouseDragged(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        if (this.enabled) {
            setValue(clickGui.lastMouseX + mouseX);
        }
    }

    @Override
    public void setX(final int x) {
        super.setX(x);
        value = calculateSliderPos();
    }

    @Override
    public void setWidth(final int width) {
        super.setWidth(width);
        value = calculateSliderPos();
    }

    @Override
    public void readSettings(final byte[] arr) {
        if (arr.length > 3) {
            maxValue = NativeBufferHelper.getIntFromByteArray(arr);
            value = calculateSliderPos();
        }
    }

    @Override
    public byte[] writeSettings() {
        return NativeBufferHelper.convertIntArrayToByteArray(maxValue);
    }
}
