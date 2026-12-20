
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.MovementInputHelper;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.settings.FloatSetting;

public class Strafe extends Module {
    public static FloatSetting a;

    static {
        Strafe.a = new FloatSetting("Speed", 0.0f, 0.24f, 3.0f, 0.01f);
    }

    public Strafe() {
        super(Category.PLAYER);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled() && !Module.canMove()) {
            final boolean booleanValue = (NeptuneGUI.keybindForward).pressed;
            final boolean booleanValue2 = (NeptuneGUI.keybindRight).pressed;
            final boolean booleanValue3 = (NeptuneGUI.keybindBack).pressed;
            final boolean booleanValue4 = (NeptuneGUI.keybindLeft).pressed;
            if ((booleanValue2 != booleanValue4 || booleanValue != booleanValue3) && MappingUtil.getMotionX() != 0.0 && MappingUtil.getMotionZ() != 0.0) {
                final float movementInputMoveForward = MovementInputHelper.getMovementInputMoveForward();
                final float movementInputMoveStrafe = MovementInputHelper.getMovementInputMoveStrafe();
                float rotationYaw = MappingUtil.getRotationYaw();
                if (movementInputMoveStrafe != 0.0f && movementInputMoveForward != 0.0f) {
                    if (movementInputMoveStrafe >= 1.0f) {
                        rotationYaw += ((movementInputMoveForward > 0.0f) ? -45 : 45);
                    } else if (movementInputMoveStrafe <= -1.0f) {
                        rotationYaw += ((movementInputMoveForward > 0.0f) ? 45 : -45);
                    }
                }
                if (booleanValue == booleanValue3) {
                    if (booleanValue2) {
                        rotationYaw += 90.0f;
                    } else {
                        rotationYaw -= 90.0f;
                    }
                } else if (booleanValue2 == booleanValue4) {
                    if (booleanValue3) {
                        rotationYaw -= 180.0f;
                    }
                } else if (booleanValue) {
                    if (booleanValue4) {
                        rotationYaw -= 45.0f;
                    } else if (booleanValue2) {
                        rotationYaw += 45.0f;
                    }
                } else if (booleanValue3) {
                    if (booleanValue4) {
                        rotationYaw -= 135.0f;
                    } else if (booleanValue2) {
                        rotationYaw += 135.0f;
                    } else {
                        rotationYaw -= 180.0f;
                    }
                } else if (booleanValue2) {
                    rotationYaw += 90.0f;
                } else {
                    rotationYaw -= 90.0f;
                }
                MappingUtil.setMotionX(Math.cos(Math.toRadians(rotationYaw + 90.0f)) * Strafe.a.getValue());
                MappingUtil.setMotionZ(Math.sin(Math.toRadians(rotationYaw + 90.0f)) * Strafe.a.getValue());
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{Strafe.a};
    }

    @Override
    public String getName() {
        return "Strafe";
    }
}
