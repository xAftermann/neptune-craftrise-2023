
package neptune.modules.impl;

import neptune.Neptune;
import neptune.Utility;
import neptune.settings.interfaces.IRunnable;

class NeptuneReloadRunnable implements IRunnable {
    @Override
    public void onRun() {
        Utility.displayGuiScreen(null);
        Neptune.load_jar(Neptune.jarPath.substring(1), Neptune.class.getName());
    }
}
