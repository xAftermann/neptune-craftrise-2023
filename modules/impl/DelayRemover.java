
package neptune.modules.impl;

import neptune.Utility;
import neptune.modules.Category;
import neptune.modules.Module;

public class DelayRemover extends Module {
    public DelayRemover() {
        super(Category.COMBAT);
    }

    @Override
    public void onRender2DEvent() {
        if (this.isEnabled()) {
            Utility.getMinecraft().leftClickCounter = 0;
        }
    }

    @Override
    public String getName() {
        return "Delay Remover";
    }
}
