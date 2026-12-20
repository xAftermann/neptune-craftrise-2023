
package neptune.settings;

import neptune.settings.interfaces.IRunnable;
import neptune.ui.ClickGuiMain;

public class RunnableSetting extends Setting {
    public String name;
    private final IRunnable runnable;

    public RunnableSetting(final String string, final IRunnable iRunnable, final Setting setting) {
        super(setting);
        this.name = string;
        this.runnable = iRunnable;
    }

    public RunnableSetting(final String string, final IRunnable iRunnable) {
        this(string, iRunnable, null);
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        this.renderComponent(b.isSettingOpen(this), b);
        b.drawString(this.name, this.getX() + 4, this.getY() + 4);
    }

    @Override
    public void mouseReleased(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        this.runnable.onRun();
        b.setCurrentSetting(null);
    }
}
