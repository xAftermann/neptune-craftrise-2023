
package neptune.modules.impl;

import java.util.List;

import neptune.helper.RenderHelper;
import neptune.helper.ESPHelper;
import neptune.modules.Category;
import neptune.modules.Module;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import neptune.Utility;

public class TileEntityESP extends Module {
    public TileEntityESP() {
        super(Category.RENDER);
    }

    @Override
    public void onRenderParticlesEvent(final float float1) {
        if (this.isEnabled()) {
            final List<TileEntity> entities = Utility.getWorld().loadedTileEntityList;
            for (int i = entities.size() - 1; i >= 0; --i) {
                RenderHelper.calculateAdjustedEntityBoundingBox(entities.get(i).getPos(), ESPHelper.getESPHelper(Block.getIdFromBlock((entities.get(i)).getBlockType())));
            }
        }
    }

    @Override
    public String getName() {
        return "Tile Entity ESP";
    }
}
