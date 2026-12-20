
package neptune.modules.impl;

import java.io.File;

import neptune.settings.interfaces.IRunnable;

class SaveConfigRunnable implements IRunnable {
    public void onRun() {
        final File file = new File(ConfigMod.configsDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        ClickGui.gui.saveConfig(ConfigMod.configsDir + "/" + ConfigMod.configName.getValue() + ".nc");
    }
}
