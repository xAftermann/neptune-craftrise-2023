
package neptune.modules.impl;

import neptune.mapping.MappingUtil;
import neptune.modules.Category;
import neptune.modules.Module;

public class NoWeb extends Module {
    public NoWeb() {
        super(Category.PLAYER);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            MappingUtil.setIsInWeb(false);
        }
    }

    @Override
    public String getName() {
        return "No Web";
    }
}
