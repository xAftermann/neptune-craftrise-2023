
package neptune.modules.impl;

import java.util.List;

import neptune.modules.Category;
import neptune.modules.Module;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import neptune.NeptuneGUI;
import neptune.helper.NeptuneFontRenderer;

public class TabGUI extends Module {
    public static int xOffset;
    public static int yOffset;
    private byte[] categoryIndices;
    private byte moduleIndex;
    private boolean isModuleListVisible;

    static {
        TabGUI.xOffset = 3;
        TabGUI.yOffset = 5;
    }

    public TabGUI() {
        super(Category.RENDER);
        this.categoryIndices = new byte[2];
        this.moduleIndex = 0;
        this.isModuleListVisible = false;
    }

    @Override
    public void onDisable() {
        this.moduleIndex = (byte) ((this.moduleIndex == 1) ? -1 : 0);
        super.onDisable();
    }

    @Override
    public void onRender2DEvent(final float partialTicks) {
        if (this.isEnabled()) {
            final Category[] categories = Category.values();
            final List<Module> modulesInCategory = Module.getAllModulesInCategory(Category.values()[this.categoryIndices[0]]);
            final int categoryListHeight = categories.length * (NeptuneFontRenderer.getFontHeight() + 6);
            int categoryLabelWidth = 0;
            final int moduleListHeight = modulesInCategory.size() * (NeptuneFontRenderer.getFontHeight() + 6);
            int moduleLabelWidth = 0;

            for (Category category : categories) {
                final int categoryWidth = NeptuneFontRenderer.getStringWidth(category.name());
                if (categoryWidth > categoryLabelWidth) {
                    categoryLabelWidth = categoryWidth;
                }
            }

            final int categoryListWidth = TabGUI.xOffset + categoryLabelWidth + 8;
            NeptuneGUI.drawBackgroundRect(TabGUI.xOffset, TabGUI.yOffset, categoryListWidth, TabGUI.yOffset + categoryListHeight);

            for (byte categoryIndex = 0; categoryIndex < categories.length; ++categoryIndex) {
                final String categoryName = categories[categoryIndex].name();
                final int categoryYOffset = categoryIndex * (NeptuneFontRenderer.getFontHeight() + 6);
                NeptuneFontRenderer.drawString(categoryName, TabGUI.xOffset + 4, 4 + categoryYOffset + TabGUI.yOffset);

                if (categoryIndex == this.categoryIndices[0] && !this.isModuleListVisible) {
                    NeptuneGUI.drawRect(categoryListWidth - 2, categoryYOffset + TabGUI.yOffset, categoryListWidth, 6 + NeptuneFontRenderer.getFontHeight() + categoryYOffset + TabGUI.yOffset, NeptuneGUI.getColor());
                }
            }

            for (Module module : modulesInCategory) {
                final int moduleWidth = NeptuneFontRenderer.getStringWidth(module.getName());
                if (moduleWidth > moduleLabelWidth) {
                    moduleLabelWidth = moduleWidth;
                }
            }

            final int moduleListXOffset = categoryListWidth + moduleLabelWidth + 16;
            NeptuneGUI.drawBackgroundRect(categoryListWidth, TabGUI.yOffset + this.categoryIndices[0] * (NeptuneFontRenderer.getFontHeight() + 6), moduleListXOffset, TabGUI.yOffset + this.categoryIndices[0] * (NeptuneFontRenderer.getFontHeight() + 6) + moduleListHeight);

            for (byte moduleIndex = 0; moduleIndex < modulesInCategory.size(); ++moduleIndex) {
                final Module module = modulesInCategory.get(moduleIndex);
                final String moduleName = module.getName();
                final int moduleYOffset = moduleIndex * (NeptuneFontRenderer.getFontHeight() + 6);
                final int moduleStartY = TabGUI.yOffset + this.categoryIndices[0] * (NeptuneFontRenderer.getFontHeight() + 6) + moduleYOffset;
                final int moduleEndY = moduleStartY + 6 + NeptuneFontRenderer.getFontHeight();

                NeptuneFontRenderer.drawString(moduleName, TabGUI.xOffset + categoryLabelWidth + 12, 4 + TabGUI.yOffset + this.categoryIndices[0] * (NeptuneFontRenderer.getFontHeight() + 6) + moduleYOffset, NeptuneGUI.getColor());
                NeptuneGUI.drawRect(moduleListXOffset - 2, moduleStartY, moduleListXOffset, moduleEndY, module.isEnabled() ? -16711936 : -65536);

                if (this.categoryIndices[1] == moduleIndex && this.isModuleListVisible) {
                    NeptuneGUI.drawRect(moduleListXOffset - 4, moduleStartY, moduleListXOffset - 2, moduleEndY, NeptuneGUI.getColor());
                }

                if (module.keybind > 0 || module.toggled) {
                    final String keybindLabel = module.toggled ? Mouse.getButtonName(module.keybind) : Keyboard.getKeyName(module.keybind);
                    NeptuneGUI.drawBackgroundRect(moduleListXOffset, moduleStartY, moduleListXOffset + NeptuneFontRenderer.getStringWidth(keybindLabel) + 4, moduleEndY);
                    NeptuneFontRenderer.drawString(keybindLabel, moduleListXOffset + 2, moduleStartY + 4);
                }
            }
        }
    }

    @Override
    public void onDisabling() {
        if (this.isEnabled() && this.isModuleListVisible) {
            this.moduleIndex = (byte) ((this.moduleIndex != -1) ? 1 : 0);
        }
    }

    @Override
    public void onMouseBindEvent(final int button, final boolean pressed) {
        if (pressed) {
            if (this.moduleIndex == 1) {
                Module.getAllModulesInCategory(Category.values()[this.categoryIndices[0]]).get(this.categoryIndices[1]).bindKey(button, true, true);
                this.moduleIndex = 0;
            } else {
                super.onMouseBindEvent(button, pressed);
            }
        }
    }

    @Override
    public void onKeyboardEvent(final int key, final boolean pressed) {
        if (pressed) {
            if (this.moduleIndex == 1) {
                Module.getAllModulesInCategory(Category.values()[this.categoryIndices[0]]).get(this.categoryIndices[1]).bindKey(key, false, true);
                this.moduleIndex = 0;
            } else {
                super.onKeyboardEvent(key, pressed);
                if (this.isEnabled()) {
                    final byte categoryIndex = (byte) (this.isModuleListVisible ? 1 : 0);

                    if (key == 200) {
                        if (!this.isModuleListVisible) {
                            this.categoryIndices[1] = 0;
                        }

                        final byte[] categoryIndices = this.categoryIndices;
                        final byte categoryIndex2 = categoryIndex;
                        --categoryIndices[categoryIndex2];

                        if (this.categoryIndices[categoryIndex] < 0) {
                            final byte[] categoryIndices2 = this.categoryIndices;
                            final byte categoryIndex3 = categoryIndex;
                            categoryIndices2[categoryIndex3] += (byte) (this.isModuleListVisible ? Module.getAllModulesInCategory(Category.values()[this.categoryIndices[0]]).size() : Category.values().length);
                        }
                    } else if (key == 208) {
                        if (!this.isModuleListVisible) {
                            this.categoryIndices[1] = 0;
                        }

                        final byte[] categoryIndices = this.categoryIndices;
                        final byte categoryIndex2 = categoryIndex;
                        ++categoryIndices[categoryIndex2];

                        if (this.isModuleListVisible) {
                            if (this.categoryIndices[categoryIndex] >= Module.getAllModulesInCategory(Category.values()[this.categoryIndices[0]]).size()) {
                                this.categoryIndices[categoryIndex] = 0;
                            }
                        } else if (this.categoryIndices[categoryIndex] >= Category.values().length) {
                            this.categoryIndices[categoryIndex] = 0;
                        }
                    } else if (key == 205) {
                        if (this.isModuleListVisible) {
                            Module.getAllModulesInCategory(Category.values()[this.categoryIndices[0]]).get(this.categoryIndices[1]).toggle();
                        } else if (Module.getAllModulesInCategory(Category.values()[this.categoryIndices[0]]).size() > 0) {
                            this.isModuleListVisible = true;
                        }
                    } else if (key == 203) {
                        this.isModuleListVisible = false;
                    }
                }
            }
        }
    }

    @Override
    public String getName() {
        return "Tab Gui";
    }
}
