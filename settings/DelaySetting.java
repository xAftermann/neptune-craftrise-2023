
package neptune.settings;

import neptune.helper.NativeBufferHelper;
import neptune.ui.ClickGuiMain;

public class DelaySetting extends Setting {
    private int range;
    private int width;
    private int height;
    public boolean dragging;

    public DelaySetting(final int integer1, final int integer2) {
        super(0, 0, 0, NumberSetting.getDefaultHeight(), null);
        this.height = 0;
        this.dragging = false;
        this.range = integer2;
        this.width = integer1;
    }

    public int getDelay() {
        final int n = this.getX() + 4;
        return (int) ((n + this.getWidth() - 8 - n) / (double) this.range * this.width) + n;
    }

    public void setDelay(final int integer) {
        final int height = this.getX() + 4;
        final int height2 = height + this.getWidth() - 8;
        if (integer >= height2) {
            this.width = this.range;
            this.height = height2;
        } else if (integer <= height) {
            this.width = 0;
            this.height = height;
        } else {
            double n = integer - height;
            final double n2 = (height2 - height) / (double) this.range;
            this.width = 0;
            while (n > n2) {
                n -= n2;
                ++this.width;
            }
            if (n > n2 / 2.0) {
                ++this.width;
            }
            this.height = (int) (n2 * this.width + height);
        }
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        this.renderComponent(false, b);
        b.drawString("Delay; " + this.width + "ms", this.getX() + 4, this.getY() + 4);
        final int integer3 = this.getY() + this.getHeight() - 6;
        b.drawRect(this.getX() + 4, integer3, this.getWidth() - 8, 1, true);
        b.drawRect(this.height - 1, integer3 - 3, 2, 7, true);
    }

    @Override
    public void mouseClicked(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        this.mouseDragged(integer1 - b.lastMouseX, integer2, integer3, b);
    }

    @Override
    public void onClicked(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        this.dragging = integer2 < this.getY() + this.getHeight() - 2 && integer2 > this.getY() + this.getHeight() - 10 && integer1 > this.getX() + 3 && integer1 < this.getX() + this.getWidth() - 3;
    }

    @Override
    public void mouseDragged(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        if (this.dragging) {
            this.setDelay(b.lastMouseX + integer1);
        }
    }

    @Override
    public void setX(final int integer) {
        super.setX(integer);
        this.height = this.getDelay();
    }

    @Override
    public void setWidth(final int integer) {
        super.setWidth(integer);
        this.height = this.getDelay();
    }

    public int getSelectedDelay() {
        return this.width;
    }

    @Override
    public void readSettings(final byte[] arr) {
        if (arr.length > 3) {
            this.width = NativeBufferHelper.getIntFromByteArray(arr);
            this.height = this.getDelay();
        }
    }

    @Override
    public byte[] writeSettings() {
        return NativeBufferHelper.convertIntArrayToByteArray(this.width);
    }
}
