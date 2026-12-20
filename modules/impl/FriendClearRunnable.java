
package neptune.modules.impl;

import neptune.settings.interfaces.IRunnable;

class FriendClearRunnable implements IRunnable {
    public void onRun() {
        FriendAdder.clearFriends();
    }
}
