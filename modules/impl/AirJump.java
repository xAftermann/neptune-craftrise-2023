
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.modules.Category;
import neptune.modules.Module;

public class AirJump extends Module {
    public boolean isJumping;

    public AirJump() {
        super(Category.PLAYER);
        this.isJumping = false;
    }

    @Override
    public void onRender2DEvent() {
        if (NeptuneGUI.keybindJump.isKeyDown()) {
            if (!this.isJumping) {
                this.isJumping = true;
                if (isEnabled() && !MappingUtil.isOnGround() && MappingUtil.getJumpTicks() == 0) {
                    MappingUtil.jump();
                }
            }
        } else {
            this.isJumping = false;
        }
    }

    @Override
    public String getName() {
        return "Air Jump";
    }
}
