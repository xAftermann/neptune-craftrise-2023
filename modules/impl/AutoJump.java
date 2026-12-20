
package neptune.modules.impl;

import neptune.NeptuneGUI;
import neptune.modules.Category;
import neptune.modules.Module;

public class AutoJump extends Module {
    public AutoJump() {
        super(Category.PLAYER);
    }

    @Override
    public void onDisable() {
        NeptuneGUI.keybindJump.pressed = false;
        super.onDisable();
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            NeptuneGUI.keybindJump.pressed = true;
        }
    }

    @Override
    public String getName() {
        return "Auto Jump";
    }
}
