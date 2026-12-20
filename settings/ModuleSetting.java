
package neptune.settings;

import neptune.modules.Module;
import neptune.ui.ClickGuiMain;

public class ModuleSetting extends ComponentSetting {
    public Module module;

    public ModuleSetting(final Module module, final String string, final Setting[] arr) {
        super(null, string, arr);
        this.module = module;
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        super.drawScreen(integer1, integer2, float3, b);
        ClickGuiMain.drawRect(this.getX(), this.getY(), 2, this.getBottom(), (this.module.isEnabled() ? 65280 : 16711680) + (b.foregroundColor.getAlpha() << 24));
        if (this.isExpanded()) {
            b.drawRect(this.getX(), this.getY() + this.getBottom(), 2, this.getHeight() - this.getBottom(), true);
        }
    }

    @Override
    public void mouseReleased(final int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        if (integer3 == 1) {
            this.module.toggle();
        }
        super.mouseReleased(integer1, integer2, integer3, b);
    }
}
