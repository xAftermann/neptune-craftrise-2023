
package neptune.settings;

import neptune.ui.ClickGuiMain;

public class DragSetting extends ComponentSetting {
    private int startX;
    private int startY;

    public DragSetting(final int integer1, final int integer2, final int integer3, final int integer4, final boolean boolean5, final Setting setting, final boolean boolean7, final String string, final Setting[] arr) {
        super(integer1, integer2, integer3, integer4, boolean5, setting, boolean7, string, arr);
    }

    @Override
    public void mouseClicked(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        super.mouseReleased(integer1, integer2, integer3, b);
    }

    @Override
    public void mouseReleased(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
    }

    @Override
    public void mouseDragged(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        if (integer3 == 0 || integer3 == 1) {
            if (!b.dragging) {
                this.startX = this.getX();
                this.startY = this.getY();
            }
            this.setX(this.startX + integer1);
            this.setY(this.startY + integer2);
        }
    }
}
