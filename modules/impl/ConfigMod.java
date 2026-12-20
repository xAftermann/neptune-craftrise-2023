
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.settings.RunnableSetting;
import neptune.settings.interfaces.IRunnable;
import neptune.Neptune;

public class ConfigMod extends Module implements IRunnable {
    public static String configsDir;
    public static ConfigNameSetting configName;
    public static RunnableSetting save;
    public static RunnableSetting open;
    public RunnableSetting load;
    public boolean cfgWrited;

    static {
        ConfigMod.configsDir = Neptune.jarPath.substring(1, Neptune.jarPath.length() - 11) + "configs";
        ConfigMod.configName = new ConfigNameSetting("default");
        ConfigMod.save = new RunnableSetting("Save config", new SaveConfigRunnable());
        ConfigMod.open = new RunnableSetting("Open configs", new OpenConfigRunnable());
    }

    public ConfigMod() {
        super(Category.RENDER);
        this.load = new RunnableSetting("Load config", this);
        this.cfgWrited = false;
    }

    @Override
    public void onDisable() {
        if (ClickGui.gui != null) {
            this.cfgWrited = true;
            ClickGui.gui.loadConfig(ConfigMod.configsDir + "/default.nc");
        }
        this.cfgWrited = false;
        super.onDisable();
    }

    @Override
    public void onEnable() {
        if (ClickGui.gui != null) {
            this.cfgWrited = true;
            ClickGui.gui.loadConfig(ConfigMod.configsDir + "/" + ConfigMod.configName.getValue() + ".nc");
        }
        this.cfgWrited = false;
        super.onEnable();
    }

    @Override
    public void toggle() {
        if (!this.cfgWrited) {
            super.toggle();
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{this.load, ConfigMod.save, ConfigMod.open, ConfigMod.configName};
    }

    @Override
    public String getName() {
        return "Configs";
    }

    public void onRun() {
        if (this.isEnabled()) {
            this.onEnable();
        } else {
            this.onEnable();
            super.onDisable();
        }
    }
}
