
package neptune.settings;

import neptune.ui.ClickGuiMain;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import neptune.modules.Module;

public class ModuleParentSetting extends Setting {
    private Module module;
    private boolean isMouseReleased;

    public ModuleParentSetting(final Module module) {
        this.module = module;
    }

    public void handleKeyBinding(final int key, final boolean pressed, final ClickGuiMain clickGui) {
        if (clickGui.isSettingOpen(this) && this.isMouseReleased) {
            this.module.bindKey(key, pressed, false);
            clickGui.setCurrentSetting(null);
        }
        this.isMouseReleased = false;
    }

    @Override
    public void drawScreen(final int mouseX, final int mouseY, final float partialTicks, final ClickGuiMain clickGui) {
        this.renderComponent(clickGui.isSettingOpen(this), clickGui);
        clickGui.drawString(String.valueOf(this.module.getName()) + ": " + (this.module.toggled ? Mouse.getButtonName(this.module.keybind) : Keyboard.getKeyName(this.module.keybind)), this.getX() + 4, this.getY() + 4);
    }

    @Override
    public void keyTyped(final char character, final int keyCode, final ClickGuiMain clickGui) {
        this.handleKeyBinding(keyCode, false, clickGui);
    }

    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        this.handleKeyBinding(mouseButton, true, clickGui);
    }

    @Override
    public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton, final ClickGuiMain clickGui) {
        this.isMouseReleased = true;
    }

    @Override
    public void init(final ClickGuiMain clickGui) {
        this.isMouseReleased = false;
    }
}
