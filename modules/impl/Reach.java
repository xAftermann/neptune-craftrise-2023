
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;

public class Reach extends Module {
    public Reach() {
        super(Category.COMBAT);
    }

    @Override
    public boolean onIsNotCreativeEvent() {
        return this.isEnabled();
    }

    @Override
    public String getName() {
        return "Reach";
    }
}
