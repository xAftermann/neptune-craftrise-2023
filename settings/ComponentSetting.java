
package neptune.settings;

import neptune.helper.NeptuneFontRenderer;
import neptune.ui.ClickGuiMain;

public class ComponentSetting extends Setting
{
    public final Setting[] components;
    private boolean expanded;
    public String label;
    
    public ComponentSetting(final int integer1, final int integer2, final int integer3, final int integer4, final boolean boolean5, final Setting setting, final boolean boolean7, final String string, final Setting... arr) {
        this.components = arr;
        this.label = string;
        this.expanded = boolean7;
        this.setParent(setting);
        this.setX(integer1);
        this.setY(integer2);
        this.setWidth(integer3);
        this.setHeight(integer4);
        this.setVisible(boolean5);
        for (int length = arr.length, i = 0; i < length; ++i) {
            arr[i].setParent(this);
        }
        this.update();
    }
    
    public ComponentSetting(final int integer1, final int integer2, final Setting setting, final String string, final Setting... arr) {
        this(0, 0, integer1, integer2, false, setting, false, string, arr);
    }
    
    public ComponentSetting(final Setting setting, final String string, final Setting... arr) {
        this(0, 0, 0, 0, false, setting, false, string, arr);
    }
    
    public void expand() {
        this.expanded = true;
        Setting[] components;
        for (int length = (components = this.components).length, i = 0; i < length; ++i) {
            components[i].setVisible(true);
        }
    }
    
    public void collapse() {
        this.expanded = false;
        Setting[] components;
        for (int length = (components = this.components).length, i = 0; i < length; ++i) {
            components[i].setVisible(false);
        }
    }
    
    public void toggleExpandedState() {
        if (this.expanded) {
            this.collapse();
        }
        else {
            this.expand();
        }
        this.update();
    }
    
    public boolean isExpanded() {
        return this.expanded;
    }
    
    @Override
    public void update() {
        this.clear();
        int y = this.getBottom() + this.getY();
        Setting[] components;
        for (int length = (components = this.components).length, i = 0; i < length; ++i) {
            final Setting setting = components[i];
            if (setting.isVisible()) {
                setting.setY(y);
                y += setting.getHeight();
            }
        }
    }
    
    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        this.renderComponent(false, b);
        b.drawString(this.label, this.getX() + 4, this.getY() + 4);
        b.drawString(this.expanded ? "-" : "+", this.getX() + this.getWidth() - NeptuneFontRenderer.getFontHeight() - 4, this.getY() + 4);
    }
    
    @Override
    public void mouseReleased(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        if (integer3 == 0) {
            this.toggleExpandedState();
        }
    }
    
    @Override
    public void setX(final int integer) {
        super.setX(integer);
        Setting[] components;
        for (int length = (components = this.components).length, i = 0; i < length; ++i) {
            components[i].setX(integer);
        }
        this.update();
    }
    
    @Override
    public void setY(final int integer) {
        super.setY(integer);
        this.update();
    }
    
    @Override
    public void setWidth(final int integer) {
        super.setWidth(integer);
        Setting[] components;
        for (int length = (components = this.components).length, i = 0; i < length; ++i) {
            components[i].setWidth(integer);
        }
    }
    
    @Override
    public int getHeight() {
        if (this.expanded && this.components.length > 0) {
            final Setting setting = this.components[this.components.length - 1];
            return setting.getHeight() + setting.getY() - this.getY();
        }
        return this.getBottom();
    }
    
    @Override
    public void setHeight(final int integer) {
        super.setHeight(integer);
        Setting[] components;
        for (int length = (components = this.components).length, i = 0; i < length; ++i) {
            final Setting setting = components[i];
            if (setting.getHeight() == 0) {
                setting.setHeight(integer);
            }
        }
    }
    
    @Override
    public void setVisible(final boolean boolean1) {
        super.setVisible(boolean1);
        if (!boolean1) {
            Setting[] components;
            for (int length = (components = this.components).length, i = 0; i < length; ++i) {
                components[i].setVisible(boolean1);
            }
        }
        else if (this.expanded) {
            Setting[] components2;
            for (int length2 = (components2 = this.components).length, j = 0; j < length2; ++j) {
                components2[j].setVisible(boolean1);
            }
        }
    }
    
    @Override
    public void add(final ClickGuiMain b) {
        super.add(b);
        for (int i = this.components.length - 1; i >= 0; --i) {
            b.addSetting(this.components[i]);
        }
    }
}
