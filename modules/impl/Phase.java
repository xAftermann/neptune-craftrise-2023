
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;

public class Phase extends Module {
    public Phase() {
        super(Category.WORLD);
    }

    @Override
    public boolean onRenderItemInFirstPersonEvent(final float float1) {
        return this.isEnabled();
    }

    @Override
    public String getName() {
        return "Phase";
    }
}
