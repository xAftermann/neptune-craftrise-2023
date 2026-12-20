
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.MovementInputHelper;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.settings.FloatSetting;

public class LucidFly extends Module {
    public static FloatSetting speedSetting;

    static {
        LucidFly.speedSetting = new FloatSetting("Speed", 0.0f, 2.0f, 7.0f, 0.1f);
    }

    public LucidFly() {
        super(Category.PLAYER);
    }


    @Override
    public void onRender2DEvent() {
        final boolean forwardPressed = NeptuneGUI.keybindForward.pressed;
        final boolean rightPressed = NeptuneGUI.keybindRight.pressed;
        final boolean backPressed = NeptuneGUI.keybindBack.pressed;
        final boolean leftPressed = NeptuneGUI.keybindLeft.pressed;

        if (this.isEnabled()) {
            if (MappingUtil.getMotionX() != 0.0 && MappingUtil.getMotionZ() != 0.0) {
                if (forwardPressed != backPressed || rightPressed != leftPressed) {
                    final float moveForwardInput = MovementInputHelper.getMovementInputMoveForward();
                    final float moveStrafeInput = MovementInputHelper.getMovementInputMoveStrafe();
                    float rotationYaw = MappingUtil.getRotationYaw();

                    if (moveStrafeInput != 0.0f && moveForwardInput != 0.0f) {
                        if (moveStrafeInput >= 1.0f) {
                            rotationYaw += (moveForwardInput > 0.0f) ? -45 : 45;
                        } else if (moveStrafeInput <= -1.0f) {
                            rotationYaw += (moveForwardInput > 0.0f) ? 45 : -45;
                        }
                    }

                    if (forwardPressed == backPressed) {
                        if (rightPressed) {
                            rotationYaw += 90.0f;
                        } else {
                            rotationYaw -= 90.0f;
                        }
                    } else if (rightPressed == leftPressed) {
                        if (backPressed) {
                            rotationYaw -= 180.0f;
                        }
                    } else if (forwardPressed) {
                        if (leftPressed) {
                            rotationYaw -= 45.0f;
                        } else {
                            rotationYaw += 45.0f;
                        }
                    } else {
                        if (leftPressed) {
                            rotationYaw -= 135.0f;
                        } else {
                            rotationYaw += 135.0f;
                        }
                    }

                    final double motionX = Math.cos(Math.toRadians(rotationYaw + 90.0f)) * LucidFly.speedSetting.getValue();
                    final double motionZ = Math.sin(Math.toRadians(rotationYaw + 90.0f)) * LucidFly.speedSetting.getValue();
                    MappingUtil.setMotionX(motionX);
                    MappingUtil.setMotionZ(motionZ);
                } else {
                    MappingUtil.setMotionX(0.0);
                    MappingUtil.setMotionZ(0.0);
                }
            }

            final boolean jumpPressed = NeptuneGUI.keybindJump.pressed;
            final boolean sneakPressed = NeptuneGUI.keybindSneak.pressed;

            if (jumpPressed != sneakPressed) {
                final double motionY = jumpPressed ? LucidFly.speedSetting.getValue() : -LucidFly.speedSetting.getValue();
                MappingUtil.setMotionY(motionY);
            } else {
                MappingUtil.setMotionY(0.0);
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{LucidFly.speedSetting};
    }

    @Override
    public String getName() {
        return "Lucid Fly";
    }
}
