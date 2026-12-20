
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.ModuleParentSetting;
import neptune.settings.Setting;
import neptune.settings.ModuleSetting;
import neptune.NeptuneGUI;
import neptune.settings.DelaySetting;

public class SimpleModule extends Module
{
    private long a;
    private final DelaySetting b;
    
    public SimpleModule(final Category category, final int integer2, final boolean boolean3, final int integer4, final int integer5) {
        super(category, integer2, boolean3);
        this.b = new DelaySetting(integer4, integer5);
    }
    
    public SimpleModule(final Category category, final int integer2, final int integer3, final int integer4) {
        this(category, integer2, false, integer3, integer4);
    }
    
    public SimpleModule(final Category category, final int integer2, final int integer3) {
        this(category, 0, integer2, integer3);
    }
    
    public int getActivationDelay() {
        return this.b.getSelectedDelay();
    }
    
    public void setLastActivationTime(final long long1) {
        this.a = long1;
    }
    
    public void addDelay(final int integer) {
        this.a += integer;
    }
    
    public void updateDelay() {
        this.addDelay(this.getActivationDelay());
    }
    
    @Override
    public void onEnable() {
        this.a = 0L;
        super.onEnable();
    }
    
    @Override
    public void onRender2DEvent() {
        if (this.a <= NeptuneGUI.lastModuleOpen) {
            this.a = NeptuneGUI.lastModuleOpen;
            this.updateDelay();
        }
    }
    
    @Override
    public ModuleSetting getModuleSettings() {
        final Setting[] settings = this.getSettings();
        if (settings != null) {
            final Setting[] arr = new Setting[settings.length + 2];
            arr[0] = new ModuleParentSetting(this);
            System.arraycopy(settings, 0, arr, 1, settings.length);
            arr[arr.length - 1] = this.b;
            return new ModuleSetting(this, this.getName(), arr);
        }
        return new ModuleSetting(this, this.getName(), new Setting[] { new ModuleParentSetting(this), this.b });
    }
}
