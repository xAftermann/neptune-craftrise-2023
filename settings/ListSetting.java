
package neptune.settings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import neptune.helper.RenderHelper;
import neptune.NeptuneGUI;
import neptune.helper.NeptuneFontRenderer;
import neptune.ui.ClickGuiMain;

public class ListSetting extends Setting {
    private final List<String> values;
    private long lastToggleTime;
    private int width;
    private int height;
    private int startCharIndex;
    private boolean isCursorVisible;

    public ListSetting(String... strings) {
        this.values = new ArrayList<>();
        this.lastToggleTime = 0L;
        this.isCursorVisible = false;

        Collections.addAll(this.values, strings);
        if (strings.length == 0) {
            this.values.add("");
            this.height = 0;
        } else {
            this.height = strings.length - 1;
        }
        this.width = strings[this.height].length();
        this.calculateHeight();
    }

    public void setValue(int index, String value) {
        if (this.width > value.length() && this.height == index) {
            this.width = value.length();
            this.calculateCharIndex(index);
        }
        this.values.set(index, value);
    }

    public void calculateHeight() {
        this.setHeight((NeptuneFontRenderer.getFontHeight() + 6) * this.values.size());
    }

    public void addValue(String value) {
        this.setValue(this.height, value);
    }

    public List<String> getValues() {
        return this.values;
    }

    public String getValue(int index) {
        return this.values.get(index);
    }

    public String getCurrentValue() {
        return this.getValue(this.height);
    }

    public void addEmptyValue() {
        String substring = this.getCurrentValue().substring(this.width);
        this.addValue(this.getCurrentValue().substring(0, this.width));
        this.height++;
        this.values.add(this.height, substring);
        this.startCharIndex = 0;
        this.width = 0;
        this.calculateHeight();
    }

    public void removeValue(int index) {
        String currentValue = this.getCurrentValue();
        this.values.remove(index);
        this.calculateHeight();
        this.height--;
        this.width = this.getCurrentValue().length();
        this.calculateCharIndex(this.height);
        this.addValue(this.getCurrentValue() + currentValue);
    }

    private void calculateCharIndex(int index) {
        for (int i = this.width - 1; i >= 0; i--) {
            if (NeptuneFontRenderer.getStringWidth(this.values.get(index).substring(i, this.width)) >= this.getWidth() - 8) {
                this.startCharIndex = i + 1;
                return;
            }
        }
        this.startCharIndex = 0;
    }

    public void clearValues() {
        this.values.clear();
        this.values.add("");
        this.height = 0;
        this.width = 0;
        this.calculateHeight();
    }

    @Override
    public void drawScreen(int x, int y, float float3, ClickGuiMain clickGuiMain) {
        super.drawScreen(x, y, float3, clickGuiMain);
        if (clickGuiMain.isSettingOpen(this) && this.lastToggleTime + 500L < NeptuneGUI.lastModuleOpen) {
            this.lastToggleTime = NeptuneGUI.lastModuleOpen;
            this.isCursorVisible = !this.isCursorVisible;
        }
        RenderHelper.drawBorderedRect(this.getX(), this.getY(), this.getWidth(), this.getHeight(), clickGuiMain.getForegroundColor());
        if (this.isCursorVisible) {
            clickGuiMain.drawRect(this.getX() + 4 + ((this.startCharIndex < this.getCurrentValue().length()) ? NeptuneFontRenderer.getStringWidth(this.getCurrentValue().substring(this.startCharIndex, this.width)) : -2), this.getY() + 4 + (NeptuneFontRenderer.getFontHeight() + 6) * this.height, 1, NeptuneFontRenderer.getFontHeight() - 2, true);
        }
        for (int i = 0; i < this.values.size(); i++) {
            if (this.startCharIndex < this.getValue(i).length()) {
                int endIndex;
                for (endIndex = this.startCharIndex + 1; endIndex <= this.getValue(i).length() && NeptuneFontRenderer.getStringWidth(this.getValue(i).substring(this.startCharIndex, endIndex)) < this.getWidth() - 8; endIndex++) {
                }
                clickGuiMain.drawString(this.getValue(i).substring(this.startCharIndex, endIndex - 1), this.getX() + 4, this.getY() + 4 + (NeptuneFontRenderer.getFontHeight() + 6) * i);
            }
        }
    }

    @Override
    public void mouseClicked(int x, int y, int button, ClickGuiMain clickGuiMain) {
        x -= this.getX() + 4;
        String value = "";
        int stringWidth = 0;
        final float n = (float) ((y - this.getY()) / (NeptuneFontRenderer.getFontHeight() + 6));
        this.height = (int) n;
        if (this.height + 0.5f < n) {
            this.height++;
        }
        if (this.getCurrentValue().length() > this.startCharIndex) {
            for (int i = this.startCharIndex; i < this.getCurrentValue().length(); i++) {
                final int n2 = stringWidth;
                value = value + this.getCurrentValue().charAt(i);
                stringWidth = NeptuneFontRenderer.getStringWidth(value);
                if (stringWidth > x) {
                    if (stringWidth - x < x - n2) {
                        i++;
                    }
                    this.width = i;
                    return;
                }
            }
        }
        this.width = this.getCurrentValue().length();
        this.calculateCharIndex(this.height);
    }

    @Override
    public void keyTyped(char character, int keyCode, ClickGuiMain clickGuiMain) {
        if (keyCode == 28) {
            String substring = this.getCurrentValue().substring(this.width);
            this.addValue(this.getCurrentValue().substring(0, this.width));
            this.addEmptyValue();
            this.addValue(substring);
        } else if (keyCode == 14) {
            if (this.getCurrentValue().length() > 0 && this.width > 0) {
                if (NeptuneGUI.getKeybind(29)) {
                    this.addValue(this.getCurrentValue().substring(this.width));
                    this.width = 0;
                    this.startCharIndex = 0;
                } else {
                    if (this.width == this.startCharIndex) {
                        this.startCharIndex--;
                    }
                    if (this.width < this.getCurrentValue().length()) {
                        this.addValue(this.getCurrentValue().substring(0, this.width - 1) + this.getCurrentValue().substring(this.width));
                        this.width--;
                    } else {
                        this.addValue(this.getCurrentValue().substring(0, this.width - 1));
                    }
                }
            } else if (this.height > 0) {
                this.removeValue(this.height);
            }
        } else if (keyCode == 205) {
            if (this.getCurrentValue().length() > this.width) {
                if (NeptuneFontRenderer.getStringWidth(this.getCurrentValue().substring(this.startCharIndex, this.width + 1)) >= this.getWidth() - 8) {
                    this.calculateCharIndex(this.height);
                }
                this.width++;
            }
        } else if (keyCode == 203) {
            if (this.width > 0) {
                if (this.startCharIndex == this.width) {
                    this.startCharIndex--;
                }
                this.width--;
            }
        } else if (keyCode == 200) {
            if (this.height > 0) {
                this.height--;
                if (this.getCurrentValue().length() < this.width) {
                    this.width = this.getCurrentValue().length();
                    if (this.startCharIndex > this.width) {
                        this.calculateCharIndex(this.height);
                    }
                }
            }
        } else if (keyCode == 208) {
            if (this.height < this.values.size() - 1) {
                this.height++;
                if (this.getCurrentValue().length() < this.width) {
                    this.width = this.getCurrentValue().length();
                    if (this.startCharIndex > this.width) {
                        this.calculateCharIndex(this.height);
                    }
                }
            }
        } else if (keyCode == 199) {
            this.width = 0;
            this.startCharIndex = 0;
        } else if (keyCode == 207) {
            this.width = this.getCurrentValue().length();
            this.calculateCharIndex(this.height);
        } else if (keyCode == 47 && NeptuneGUI.getKeybind(29)) {
            String string = this.getCurrentValue().substring(0, this.width) + NeptuneGUI.getClipboard();
            this.addValue(string + this.getCurrentValue().substring(this.width));
            this.width = string.length();
            if (NeptuneFontRenderer.getStringWidth(string.substring(this.startCharIndex, this.width)) >= this.getWidth() - 8) {
                this.calculateCharIndex(this.height);
            }
        } else if (character > '\u001f') {
            this.lastToggleTime = NeptuneGUI.lastModuleOpen;
            this.isCursorVisible = true;
            this.addValue(this.getCurrentValue().substring(0, this.width) + character + this.getCurrentValue().substring(this.width));
            this.width++;
            if (this.width == this.getCurrentValue().length() && NeptuneFontRenderer.getStringWidth(this.getCurrentValue().substring(this.startCharIndex, this.width)) >= this.getWidth() - 8) {
                this.calculateCharIndex(this.height);
            }
        }
    }

    @Override
    public boolean setOpened(boolean isOpened, ClickGuiMain clickGuiMain) {
        this.isCursorVisible = isOpened;
        this.lastToggleTime = NeptuneGUI.lastModuleOpen;
        return true;
    }

    @Override
    public void readSettings(byte[] bytes) {
        this.values.clear();
        this.height = -1;
        String substring = new String(bytes);
        while (true) {
            int index = substring.indexOf(10);
            this.height++;
            if (index < 0) {
                break;
            }
            this.values.add(substring.substring(0, index));
            substring = substring.substring(index + 1);
        }
        this.values.add(substring);
        this.width = this.getCurrentValue().length();
        this.calculateHeight();
    }

    @Override
    public byte[] writeSettings() {
        int totalLength = -1;
        for (String s : this.values) {
            totalLength += s.getBytes().length + 1;
        }
        byte[] byteArray = new byte[totalLength];
        int currentIndex = 0;
        for (String value : this.values) {
            if (currentIndex > 0) {
                int newIndex = currentIndex++;
                byteArray[newIndex] += 10;
            }
            byte[] valueBytes;
            for (int i = 0; i < (valueBytes = value.getBytes()).length; i++) {
                byteArray[currentIndex++] = valueBytes[i];
            }
        }
        return byteArray;
    }
}
