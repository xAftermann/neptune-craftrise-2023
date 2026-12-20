
package neptune.modules.impl;

import neptune.Utility;
import neptune.modules.Category;
import neptune.modules.Module;

public class FastPlace extends Module {
    public FastPlace() {
        super(Category.WORLD);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            Utility.getMinecraft().rightClickDelayTimer = 0;
        }
    }

    @Override
    public String getName() {
        return "Fast Place";
    }
}
