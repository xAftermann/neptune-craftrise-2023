
package neptune.settings;

import neptune.helper.NativeBufferHelper;
import neptune.helper.NeptuneFontRenderer;
import neptune.ui.ClickGuiMain;

public class TextSetting extends DragSetting {
    public TextSetting(final int x, final int y, final int width, final int height, final String label, final Setting... children) {
        super(x, y, width, height, true, null, true, label, children);
    }

    @Override
    public void drawScreen(final int mouseX, final int mouseY, final float partialTicks, final ClickGuiMain clickGui) {
        this.renderComponent(false, clickGui);
        clickGui.drawString(this.label, this.getX() + (this.getWidth() - NeptuneFontRenderer.getStringWidth(this.label)) / 2, this.getY() + 4);
    }

    @Override
    public void readSettings(final byte[] data) {
        if (data.length > 3) {
            this.setX(NativeBufferHelper.getIntFromByteArray(data));
            if (data.length > 7) {
                this.setY(NativeBufferHelper.getIntFromByteArray(data, 1));
            }
        }
    }

    @Override
    public byte[] writeSettings() {
        return NativeBufferHelper.convertIntArrayToByteArray(this.getX(), this.getY());
    }
}
