
package neptune.modules.impl;

import neptune.Utility;
import neptune.helper.BlockHelper;
import neptune.NeptunePlayerController;
import neptune.modules.Category;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class AutoBreak extends SimpleModule {
    public BlockPos blockPos;
    public EnumFacing enumFacing;
    public boolean breaking;

    public AutoBreak() {
        super(Category.PLAYER, 20, 100);
        this.breaking = true;
    }

    @Override
    public void onDisable() {
        this.breaking = true;
        super.onDisable();
        NeptunePlayerController.resetBlockRemoving0();
    }

    @Override
    public void onClickBlockEvent(final BlockPos blockPos, final EnumFacing enumFacing) {
        if (this.isEnabled() && BlockHelper.getBlockID(blockPos) != 0) {
            NeptunePlayerController.resetBlockRemoving0();
            this.blockPos = blockPos;
            this.enumFacing = enumFacing;
            this.breaking = false;
        }
    }

    @Override
    public void updateDelay() {
        if (this.isEnabled() && !this.breaking) {
            if (BlockHelper.getBlockID(this.blockPos) == 0) {
                this.breaking = true;
            }
            Utility.getPlayerController().onPlayerDamageBlock(this.blockPos, this.enumFacing);
            super.updateDelay();
        }
    }

    @Override
    public String getName() {
        return "Auto Break";
    }
}
