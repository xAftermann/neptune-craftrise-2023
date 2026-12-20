
package neptune.settings;

import neptune.helper.NativeBufferHelper;
import neptune.ui.ClickGuiMain;

public class FloatSetting extends NumberSetting {
    private float maxValue;
    private float current;
    private float min;
    private float step;

    public FloatSetting(final String string, final float float2, final float float3, final float float4, final float float5) {
        super(string);
        this.min = float2;
        this.current = float3;
        this.maxValue = float4;
        this.step = float5;
    }

    public int calculateSliderPos() {
        return (int) ((this.getWidth() - 8) / ((this.maxValue - this.min) / (double) this.step) * ((this.current - this.min) / this.step) + this.getX() + 4.0);
    }

    public void setValue(final int integer) {
        final int y = this.getX() + 4;
        final int y2 = y + this.getWidth() - 8;
        if (integer >= y2) {
            this.current = this.maxValue;
            this.value = y2;
        } else if (integer <= y) {
            this.current = this.min;
            this.value = y;
        } else {
            double n;
            double n2;
            double n3;
            for (n = integer - y, n2 = (y2 - y) / ((this.maxValue - this.min) / (double) this.step), n3 = 0.0; n > n2; n -= n2, ++n3) {
            }
            if (n > n2 / 2.0) {
                ++n3;
            }
            this.current = (float) (this.step * n3 + this.min);
            this.value = (int) (n2 * n3 + y);
        }
    }

    public float getValue() {
        return this.current;
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        this.renderComponent(false, b);
        b.drawString(String.format("%s; %.2f", this.label, this.current), this.getX() + 4, this.getY() + 4);
        final int integer3 = this.getY() + this.getHeight() - 6;
        b.drawRect(this.getX() + 4, integer3, this.getWidth() - 8, 1, true);
        b.drawRect(value - 1, integer3 - 3, 2, 7, true);
    }

    @Override
    public void mouseClicked(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        this.mouseDragged(integer1 - b.lastMouseX, integer2, integer3, b);
    }

    @Override
    public void onClicked(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        this.enabled = integer2 < this.getY() + this.getHeight() - 2 && integer2 > this.getY() + this.getHeight() - 10 && integer1 > this.getX() + 3 && integer1 < this.getX() + this.getWidth() - 3;
    }

    @Override
    public void mouseDragged(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        if (this.enabled) {
            this.setValue(b.lastMouseX + integer1);
        }
    }

    @Override
    public void setX(final int integer) {
        super.setX(integer);
        value = this.calculateSliderPos();
    }

    @Override
    public void setWidth(final int integer) {
        super.setWidth(integer);
        value = this.calculateSliderPos();
    }

    @Override
    public void readSettings(final byte[] arr) {
        if (arr.length > 3) {
            this.current = NativeBufferHelper.getFloatFromByteArray(arr);
            value = this.calculateSliderPos();
        }
    }

    @Override
    public byte[] writeSettings() {
        return NativeBufferHelper.convertFloatArrayToByteArray(this.current);
    }
}
