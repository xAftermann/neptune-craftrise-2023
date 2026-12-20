
package neptune.modules.impl;

import java.util.List;

import neptune.Utility;
import neptune.helper.RenderHelper;
import neptune.modules.Category;
import neptune.modules.Module;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;

public class EntityESP extends Module {
    public EntityESP() {
        super(Category.RENDER);
    }

    public static void renderEntityBoundingBox(final Entity entity, final float float2) {
        if (entity != null && !(entity instanceof EntityPlayerSP)) {
            RenderHelper.calculateAdjustedEntityBoundingBox(entity, float2);
        }
    }

    @Override
    public void onRenderParticlesEvent(final float float1) {
        if (this.isEnabled()) {
            final List<Entity> entityList = Utility.getWorld().loadedEntityList;
            for (int i = entityList.size() - 1; i >= 0; --i) {
                renderEntityBoundingBox(entityList.get(i), float1);
            }
        }
    }

    @Override
    public String getName() {
        return "Entity ESP";
    }
}
