
package neptune.modules.impl;

import neptune.NeptuneGUI;
import neptune.modules.Category;
import neptune.modules.Module;

public class AutoWalk extends Module {
    public AutoWalk() {
        super(Category.PLAYER);
    }

    @Override
    public void onDisable() {
        NeptuneGUI.keybindForward.pressed = false;
        super.onDisable();
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            NeptuneGUI.keybindForward.pressed = true;
        }
    }

    @Override
    public String getName() {
        return "Auto Walk";
    }
}
