
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.Utility;
import neptune.modules.Category;
import neptune.modules.Module;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.AxisAlignedBB;

public class Tracers extends Module {
    public Tracers() {
        super(Category.RENDER);
    }

    @Override
    public boolean onDrawOutlinedBoundingBoxEvent(final AxisAlignedBB axisAlignedBB, final int integer2, final int integer3, final int integer4, final int integer5) {
        if (this.isEnabled()) {
            GL11.glPushMatrix();
            GL11.glLineWidth(1.5f);
            GL11.glColor4f(integer2 / 255.0f, integer3 / 255.0f, integer4 / 255.0f, integer5 / 255.0f);
            GL11.glBegin(1);
            GL11.glVertex3d(0.0, MappingUtil.getEyeHeight(Utility.getRenderViewEntity()), 0.0);
            GL11.glVertex3d((axisAlignedBB.minX + axisAlignedBB.maxX) / 2.0, (axisAlignedBB.minY + axisAlignedBB.maxY) / 2.0, (axisAlignedBB.minZ + axisAlignedBB.maxZ) / 2.0);
            GL11.glEnd();
            GL11.glPopMatrix();
        }
        return false;
    }

    @Override
    public String getName() {
        return "Tracers";
    }
}
