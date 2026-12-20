
package neptune;

import neptune.modules.Module;
import neptune.helper.ReflectFields;
import net.minecraft.client.renderer.ItemRenderer;

public class NeptuneItemRenderer extends ItemRenderer {
    public NeptuneItemRenderer(final ItemRenderer itemRenderer) {
        super(Utility.getMinecraft());
        ReflectFields.copyNonStaticField(this, itemRenderer);
    }

    public void renderItemInFirstPerson(final float float1) {
        if (!Module.renderItemInFirstPersonEvent(float1)) {
            super.renderItemInFirstPerson(float1);
        }
    }
}
