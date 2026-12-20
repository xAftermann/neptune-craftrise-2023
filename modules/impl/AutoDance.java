
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.settings.Setting;
import neptune.settings.StringSetting;

public class AutoDance extends SimpleModule
{
    public static StringSetting danceName;
    
    static {
        AutoDance.danceName = new StringSetting("Dance name");
    }
    
    public AutoDance() {
        super(Category.TROLL, 500, 2000);
    }
    
    @Override
    public void updateDelay() {
        if (this.isEnabled()) {
           /* final PacketServerEmote packetServerEmote = new PacketServerEmote();
            packetServerEmote.setName(AutoDance.danceName.l());
            packetServerEmote.setState(EmoteState.START);
            packetServerEmote.send();*/
            super.updateDelay();
        }
    }
    
    @Override
    public Setting[] getSettings() {
        return new Setting[] { AutoDance.danceName };
    }
    
    @Override
    public String getName() {
        return "Auto Dance";
    }
}
