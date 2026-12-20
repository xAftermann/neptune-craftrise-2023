
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.NeptuneGUI;
import neptune.Utility;
import neptune.settings.BooleanSetting;

public class GuiMove extends Module {
    public static BooleanSetting forward;
    public static BooleanSetting right;
    public static BooleanSetting back;
    public static BooleanSetting left;
    public static BooleanSetting jump;
    public static BooleanSetting sneak;

    static {
        GuiMove.forward = new BooleanSetting("Forward", true);
        GuiMove.right = new BooleanSetting("Right", true);
        GuiMove.back = new BooleanSetting("Back", true);
        GuiMove.left = new BooleanSetting("Left", true);
        GuiMove.jump = new BooleanSetting("Jump", true);
        GuiMove.sneak = new BooleanSetting("Sneak", false);
    }

    public GuiMove() {
        super(Category.PLAYER);
    }

    @Override
    public void onKeyEvent(final int integer, final boolean boolean2) {
        if (Utility.getCurrentScreen() != null && this.isEnabled()) {
            if (GuiMove.forward.enabled && integer == NeptuneGUI.keybindForward.getKeyCode()) {
                NeptuneGUI.keybindForward.pressed = true;
            }
            if (GuiMove.right.enabled && integer == NeptuneGUI.keybindRight.getKeyCode()) {
                NeptuneGUI.keybindRight.pressed = true;
            }
            if (GuiMove.back.enabled && integer == NeptuneGUI.keybindBack.getKeyCode()) {
                NeptuneGUI.keybindBack.pressed = true;
            }
            if (GuiMove.left.enabled && integer == NeptuneGUI.keybindLeft.getKeyCode()) {
                NeptuneGUI.keybindLeft.pressed = true;
            }
            if (GuiMove.jump.enabled && integer == NeptuneGUI.keybindJump.getKeyCode()) {
                NeptuneGUI.keybindJump.pressed = true;
            }
            if (GuiMove.sneak.enabled && integer == NeptuneGUI.keybindSneak.getKeyCode()) {
                NeptuneGUI.keybindSneak.pressed = true;
            }
        }
        super.onKeyboardEvent(integer, boolean2);
    }

    @Override
    public void onReleaseEvent(final int integer, final boolean boolean2) {
        if (Utility.getCurrentScreen() != null && this.isEnabled()) {
            if (GuiMove.forward.enabled && integer == NeptuneGUI.keybindForward.getKeyCode()) {
                NeptuneGUI.keybindForward.pressed = false;
            }
            if (GuiMove.right.enabled && integer == NeptuneGUI.keybindRight.getKeyCode()) {
                NeptuneGUI.keybindRight.pressed = false;
            }
            if (GuiMove.back.enabled && integer == NeptuneGUI.keybindBack.getKeyCode()) {
                NeptuneGUI.keybindBack.pressed = false;
            }
            if (GuiMove.left.enabled && integer == NeptuneGUI.keybindLeft.getKeyCode()) {
                NeptuneGUI.keybindLeft.pressed = false;
            }
            if (GuiMove.jump.enabled && integer == NeptuneGUI.keybindJump.getKeyCode()) {
                NeptuneGUI.keybindJump.pressed = false;
            }
            if (GuiMove.sneak.enabled && integer == NeptuneGUI.keybindSneak.getKeyCode()) {
                NeptuneGUI.keybindSneak.pressed = false;
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{GuiMove.forward, GuiMove.right, GuiMove.back, GuiMove.left, GuiMove.jump, GuiMove.sneak};
    }

    @Override
    public String getName() {
        return "Gui Move";
    }
}
