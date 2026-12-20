
package neptune.settings;

import neptune.helper.RenderHelper;
import neptune.NeptuneGUI;
import neptune.helper.NeptuneFontRenderer;
import neptune.ui.ClickGuiMain;

public class StringSetting extends Setting {
    private String val;
    private long c;
    private int width;
    private int height;
    private boolean visible;

    public StringSetting(final String string) {
        this.c = 0L;
        this.visible = false;
        this.val = string;
        this.width = string.length();
    }

    public void setValue(final String string) {
        if (this.width > string.length()) {
            this.width = string.length();
            this.m();
        }
        this.val = string;
    }

    public String getValue() {
        return this.val;
    }

    private void m() {
        for (int i = this.width - 1; i >= 0; --i) {
            if (NeptuneFontRenderer.getStringWidth(this.val.substring(i, this.width)) >= this.getWidth() - 8) {
                this.height = i + 1;
                break;
            }
        }
    }

    @Override
    public void drawScreen(final int integer1, final int integer2, final float float3, final ClickGuiMain b) {
        super.drawScreen(integer1, integer2, float3, b);
        if (b.isSettingOpen(this) && this.c + 500L < NeptuneGUI.lastModuleOpen) {
            this.c = NeptuneGUI.lastModuleOpen;
            this.visible = !this.visible;
        }
        RenderHelper.drawBorderedRect(this.getX(), this.getY(), this.getWidth(), this.getHeight(), b.getForegroundColor());
        if (this.visible) {
            int stringWidth = NeptuneFontRenderer.getStringWidth(this.val.substring(this.height, this.width));
            if (stringWidth == 0) {
                stringWidth = -2;
            }
            b.drawRect(this.getX() + 4 + stringWidth, this.getY() + 4, 1, this.getHeight() - 8, true);
        }
        int endIndex;
        for (endIndex = this.height + 1; endIndex <= this.val.length() && NeptuneFontRenderer.getStringWidth(this.val.substring(this.height, endIndex)) < this.getWidth() - 8; ++endIndex) {
        }
        b.drawString(this.val.substring(this.height, endIndex - 1), this.getX() + 4, this.getY() + 4);
    }

    @Override
    public void mouseClicked(int integer1, final int integer2, final int integer3, final ClickGuiMain b) {
        integer1 -= this.getX() + 4;
        String string = "";
        int stringWidth = 0;
        for (int i = this.height; i < this.val.length(); ++i) {
            final int n = stringWidth;
            string = String.valueOf(string) + this.val.charAt(i);
            stringWidth = NeptuneFontRenderer.getStringWidth(string);
            if (stringWidth > integer1) {
                if (stringWidth - integer1 < integer1 - n) {
                    ++i;
                }
                this.width = i;
                return;
            }
        }
        this.width = this.val.length();
    }

    @Override
    public void keyTyped(final char character, final int integer, final ClickGuiMain b) {
        if (integer == 28) {
            b.setCurrentSetting(null);
        } else if (integer == 14) {
            if (this.val.length() > 0) {
                if (NeptuneGUI.getKeybind(29)) {
                    this.val = this.val.substring(this.width, this.val.length());
                    this.width = 0;
                    this.height = 0;
                } else {
                    if (this.width == this.height) {
                        --this.height;
                    }
                    this.val = String.valueOf(this.val.substring(0, this.width - 1)) + this.val.substring(this.width, this.val.length());
                    --this.width;
                }
            }
        } else if (integer == 205) {
            if (this.val.length() > this.width) {
                if (NeptuneFontRenderer.getStringWidth(this.val.substring(this.height, this.width + 1)) >= this.getWidth() - 8) {
                    this.m();
                }
                ++this.width;
            }
        } else if (integer == 203) {
            if (this.width > 0) {
                if (this.height == this.width) {
                    --this.height;
                }
                --this.width;
            }
        } else if (integer == 199) {
            this.width = 0;
            this.height = 0;
        } else if (integer == 207) {
            this.width = this.val.length();
            this.m();
        } else if (integer == 47 && NeptuneGUI.getKeybind(29)) {
            final String string = String.valueOf(this.val.substring(0, this.width)) + NeptuneGUI.getClipboard();
            this.val = String.valueOf(string) + this.val.substring(this.width, this.val.length());
            this.width = string.length();
            if (NeptuneFontRenderer.getStringWidth(string.substring(this.height, this.width)) >= this.getWidth() - 8) {
                this.m();
            }
        } else if (character > '\u001f') {
            this.c = NeptuneGUI.lastModuleOpen;
            this.visible = true;
            this.val = String.valueOf(this.val.substring(0, this.width)) + character + this.val.substring(this.width, this.val.length());
            ++this.width;
            if (this.width == this.val.length() && NeptuneFontRenderer.getStringWidth(this.val.substring(this.height, this.width)) >= this.getWidth() - 8) {
                this.m();
            }
        }
    }

    @Override
    public boolean setOpened(final boolean boolean1, final ClickGuiMain b) {
        this.visible = boolean1;
        this.c = NeptuneGUI.lastModuleOpen;
        return super.setOpened(boolean1, b);
    }

    @Override
    public void readSettings(final byte[] arr) {
        this.val = new String(arr);
    }

    @Override
    public byte[] writeSettings() {
        return this.val.getBytes();
    }
}
