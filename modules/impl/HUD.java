
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import neptune.NeptuneGUI;
import neptune.helper.NeptuneFontRenderer;
import neptune.settings.ColorRGBSetting;
import neptune.settings.ColorBool1Setting;
import neptune.settings.BooleanSetting;

public class HUD extends Module {
    public static BooleanSetting justBinded;
    public static BooleanSetting renderHud;
    public static ColorBool1Setting background;
    public static ColorRGBSetting foreground;

    static {
        HUD.justBinded = new BooleanSetting("Just Binded");
        HUD.renderHud = new BooleanSetting("Render Hud");
        HUD.background = new ColorBool1Setting("Background", false, 0, 0, 0, 96);
        HUD.foreground = new ColorRGBSetting("Foreground", 255, 255, 255);
    }

    public HUD() {
        super(Category.RENDER);
        this.onEnable();
    }

    @Override
    public void onRender2DEvent(final float float1) {
        if (this.isEnabled()) {
            Module module = null;
            float n = 0.0f;
            int n2 = 0;
            for (final Module module2 : Module.modules) {
                if (module2.isEnabled() && (!HUD.justBinded.enabled || module2.keybind > 0 || module2.toggled) && (HUD.renderHud.enabled || module2.getClass() != HUD.class)) {
                    ++n2;
                    if (module2.curBlockDamageMP <= n) {
                        continue;
                    }
                    n = module2.curBlockDamageMP;
                    module = module2;
                }
            }
            for (int i = 0; i < n2; ++i) {
                final int n3 = i * (NeptuneFontRenderer.getFontHeight() + 6);
                if (HUD.background.isEnabled()) {
                    NeptuneGUI.drawRect(NeptuneGUI.getScaledWidth() - (int) module.curBlockDamageMP - 8, n3, NeptuneGUI.getScaledWidth(), 6 + NeptuneFontRenderer.getFontHeight() + n3, HUD.background.getColor());
                }
                NeptuneGUI.drawRect(NeptuneGUI.getScaledWidth() - 2, n3, NeptuneGUI.getScaledWidth(), 6 + NeptuneFontRenderer.getFontHeight() + n3, HUD.foreground.getColor());
                NeptuneFontRenderer.drawString(module.getName(), NeptuneGUI.getScaledWidth() - (int) module.curBlockDamageMP - 4, 4 + n3, HUD.foreground.getColor());
                float n4 = Float.MAX_VALUE;
                for (final Module module3 : Module.modules) {
                    if (module3.isEnabled() && (!HUD.justBinded.enabled || module3.keybind > 0 || module3.toggled) && (HUD.renderHud.enabled || module3.getClass() != HUD.class)) {
                        final float n5 = n - module3.curBlockDamageMP;
                        if (n5 <= 0.0f || n5 >= n4) {
                            continue;
                        }
                        n4 = n5;
                        module = module3;
                    }
                }
                n = module.curBlockDamageMP;
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{HUD.justBinded, HUD.renderHud, HUD.background, HUD.foreground};
    }

    @Override
    public String getName() {
        return "Hud";
    }
}
