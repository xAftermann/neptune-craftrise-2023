
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.helper.BlockHelper;
import net.minecraft.util.BlockPos;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;
import neptune.settings.IntegerSetting;

public class SafeWalk extends Module {
    public static IntegerSetting yDist;
    public boolean safe;

    static {
        SafeWalk.yDist = new IntegerSetting("BlockY distance", 0, 2, 50);
    }

    public SafeWalk() {
        super(Category.PLAYER);
        this.safe = false;
    }

    @Override
    public void onDisable() {
        if (this.safe) {
            NeptuneGUI.keybindSneak.pressed = false;
            this.safe = false;
        }
        super.onDisable();
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            final double n = (MappingUtil.getPosY() == (int) MappingUtil.getPosY()) ? (MappingUtil.getPosY() - 1.0) : MappingUtil.getPosY();
            if (MappingUtil.isOnGround()) {
                BlockPos blockPos;
                int n2;
                for (blockPos = new BlockPos(MappingUtil.getPosX(), n, MappingUtil.getPrevPosZ()), n2 = 0; n2 <= SafeWalk.yDist.getValue() && BlockHelper.getBlockID(BlockHelper.getX(blockPos), BlockHelper.getY(blockPos) - n2, BlockHelper.getZ(blockPos)) == 0; ++n2) {
                }
                if (n2 == SafeWalk.yDist.getValue() + 1) {
                    NeptuneGUI.keybindSneak.pressed = true;
                    this.safe = true;
                    return;
                }
            }
            if (this.safe) {
                NeptuneGUI.keybindSneak.pressed = false;
                this.safe = false;
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{SafeWalk.yDist};
    }

    @Override
    public String getName() {
        return "Safe Walk";
    }
}
