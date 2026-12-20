
package neptune.modules.impl;

import java.io.IOException;
import java.awt.Desktop;
import java.io.File;

import neptune.settings.interfaces.IRunnable;

class OpenConfigRunnable implements IRunnable {
    public void onRun() {
        final File file = new File(ConfigMod.configsDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            Desktop.getDesktop().open(file);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
