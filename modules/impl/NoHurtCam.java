
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.modules.Category;
import neptune.modules.Module;

public class NoHurtCam extends Module {
    public NoHurtCam() {
        super(Category.RENDER);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            MappingUtil.setHurtTime(0);
        }
    }

    @Override
    public String getName() {
        return "No HurtCam";
    }
}
