
package neptune;

import java.lang.reflect.Field;

import neptune.helper.ReflectFields;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.network.NetworkManager;
import net.minecraft.util.Timer;

public class NeptuneTimer extends Timer {
    public NeptuneTimer(final Timer timer) {
        super(20.0f);
        ReflectFields.copyNonStaticField(this, timer);
    }

    public NeptuneTimer() {
        this(Utility.getMinecraft().timer);
    }

    public void updateTimer() {
        if (Utility.getCurrentScreen() != null && Utility.getCurrentScreen() instanceof GuiConnecting) {
            final GuiConnecting h = (GuiConnecting) Utility.getCurrentScreen();
            if (h.networkManager != null && !(h.networkManager instanceof NeptuneNetworkManager) && h.networkManager.getIsencrypted()) {
                h.networkManager = new NeptuneNetworkManager(h.networkManager);
            }
        }
        super.updateTimer();
    }

    public static void initTimer() {
        Utility.getMinecraft().timer = new NeptuneTimer();
    }
}
