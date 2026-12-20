
package neptune.modules.impl;

import neptune.settings.interfaces.IRunnable;

class RClearChest implements IRunnable {
    final ChestAura a;

    RClearChest(final ChestAura chestAura) {
        this.a = chestAura;
    }

    public void onRun() {
        this.a.chests.clear();
    }
}
