
package neptune.modules.impl;

import java.util.List;

import neptune.Utility;
import neptune.helper.FriendHelper;
import neptune.mapping.MappingUtil;
import neptune.helper.ESPHelper;
import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.SeparatorSetting;
import neptune.helper.TargetsHelper;
import neptune.NeptuneGUI;
import neptune.settings.TextSetting;
import neptune.helper.NeptuneFontRenderer;
import neptune.settings.Setting;
import neptune.settings.RunnableSetting;
import neptune.ui.ClickGuiMain;

public class ClickGui extends Module {
    public static ClickGuiMain gui;
    public static RunnableSetting reloadNeptune;

    static {
        gui = null;
        reloadNeptune = new RunnableSetting("Reload Neptune", new NeptuneReloadRunnable());
    }

    public ClickGui() {
        super(Category.RENDER, 54);
    }

    @Override
    public void onEnable() {
        if (gui == null) {
            gui = new ClickGuiMain();
            int x = 20;
            int y = 20;
            Category[] categories = Category.values();
            for (final Category category : categories) {
                final List<Module> modulesInCategory = Module.getAllModulesInCategory(category);
                final Setting[] moduleSettings = new Setting[modulesInCategory.size()];
                for (int j = 0; j < moduleSettings.length; j++) {
                    moduleSettings[j] = modulesInCategory.get(j).getModuleSettings();
                }
                gui.addSetting(new TextSetting(x, y, 120, 6 + NeptuneFontRenderer.getFontHeight(), category.toString(), moduleSettings));
                x += 140;
                if (x + 120 > NeptuneGUI.getScaledWidth()) {
                    x = 20;
                    y += 150;
                }
            }
            gui.addSetting(new TextSetting(x, y, 120, 6 + NeptuneFontRenderer.getFontHeight(), "UTIL", new SeparatorSetting(null, "Entity Colors", TargetsHelper.targetColorSetting, TargetsHelper.vipColorSetting, TargetsHelper.playerColorSetting, TargetsHelper.mobColorSetting, TargetsHelper.friendColorSetting, TargetsHelper.naturalColorSetting, TargetsHelper.otherColorSetting),
                    new SeparatorSetting(null, "Block Colors", ESPHelper.chestsSetting, ESPHelper.specialsSetting, ESPHelper.othersSetting),
                    new SeparatorSetting(null, "Target", TargetsHelper.enabled, TargetsHelper.delaySetting, MappingUtil.velocity),
                    new SeparatorSetting(null, "Friends", FriendHelper.friends, FriendHelper.bots),
                    reloadNeptune));
        }
        Utility.displayGuiScreen(gui);
        super.onEnable();
    }

    @Override
    public void onDisable() {
        if (gui != null) {
            gui.close();
        }
        super.onDisable();
    }

    @Override
    public void onRender2DEvent() {
        if (gui != null && !gui.isTyping() && this.isEnabled()) {
            super.onDisable();
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{NeptuneGUI.useRGB, NeptuneGUI.textColor, gui.foregroundColor, gui.backgroundColor};
    }

    @Override
    public String getName() {
        return "Click Gui";
    }
}
