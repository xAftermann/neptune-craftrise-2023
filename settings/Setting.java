
package neptune.settings;

import neptune.ui.ClickGuiMain;

public class Setting {
    private int x;
    private int y;
    private int width;
    private int height;
    private boolean visible;
    private Setting parent;
    public boolean enabled;

    public Setting(final int integer1, final int integer2, final int integer3, final int integer4, final boolean boolean5, final Setting setting) {
        this.enabled = false;
        this.x = integer1;
        this.y = integer2;
        this.width = integer3;
        this.height = integer4;
        this.visible = boolean5;
        this.parent = setting;
    }

    public Setting(final int integer1, final int integer2, final int integer3, final int integer4, final Setting setting) {
        this(integer1, integer2, integer3, integer4, false, setting);
    }

    public Setting(final Setting setting) {
        this(0, 0, 0, 0, setting);
    }

    public Setting() {
        this(null);
    }

    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        this.renderComponent(false, b);
    }

    public void update() {
        this.clear();
    }

    public void onChange() {
    }

    public void clear() {
        if (this.parent != null) {
            this.parent.enabled = true;
        }
    }

    public int getX() {
        return this.x;
    }

    public void setX(final int integer) {
        this.x = integer;
    }

    public int getY() {
        return this.y;
    }

    public void setY(final int integer) {
        this.y = integer;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(final int integer) {
        if (this.width != integer) {
            this.clear();
            this.width = integer;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(final int integer) {
        if (this.height != integer) {
            this.clear();
            this.height = integer;
        }
    }

    public int getBottom() {
        return this.height;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setVisible(final boolean boolean1) {
        if (this.visible != boolean1) {
            this.clear();
            this.visible = boolean1;
        }
    }

    public boolean isHovered(final int integer1, final int integer2) {
        return integer1 > this.x && integer2 > this.y && integer1 <= this.width + this.x && integer2 <= this.height + this.y;
    }

    public void renderComponent(final int integer) {
        ClickGuiMain.drawRect(this.x, this.y, this.width, this.height, integer);
    }

    public void renderComponent(final boolean boolean1, final ClickGuiMain b) {
        this.renderComponent(boolean1 ? b.getForegroundColor() : b.getBackgroundColor());
    }

    public void setParent(final Setting setting) {
        this.parent = setting;
    }

    public Setting getParent() {
        return this.parent;
    }

    public void keyTyped(final char character, final int integer, final ClickGuiMain b) {
    }

    public void onClicked(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
    }

    public void mouseReleased(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
    }

    public boolean setOpened(final boolean boolean1, final ClickGuiMain b) {
        return true;
    }

    public void mouseClicked(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
    }

    public void mouseDragged(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
    }

    public void add(final ClickGuiMain b) {
        b.settings.add(this);
    }

    public void init(final ClickGuiMain b) {
    }

    public void readSettings(final byte[] arr) {
    }

    public byte[] writeSettings() {
        return null;
    }
}
