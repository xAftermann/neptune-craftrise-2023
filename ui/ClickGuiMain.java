
package neptune.ui;

import neptune.helper.NeptuneFontRenderer;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.common.io.ByteStreams;

import neptune.NeptuneGUI;
import neptune.Utility;
import neptune.helper.NativeBufferHelper;
import neptune.modules.Module;
import neptune.settings.ColorSetting;
import neptune.settings.Setting;
import net.minecraft.client.gui.GuiScreen;

public class ClickGuiMain extends GuiScreen {
    public List<Setting> settings = new ArrayList<>();
    public Setting currentSetting;
    public int lastMouseX;
    public int lastMouseY;
    public boolean dragging;
    public boolean typing;
    public ColorSetting backgroundColor;
    public ColorSetting foregroundColor;

    public ClickGuiMain() {
        this.backgroundColor = new ColorSetting("Background", 16, 64, 64, 192);
        this.foregroundColor = new ColorSetting("Foreground", 0, 255, 192, 192);
    }

    public void initGui() {
        this.allowUserInput = false;
        this.dragging = false;
        this.typing = false;
        this.setCurrentSetting(null);
        for (Setting setting : this.settings) {
            setting.init(this);
        }
    }

    public void drawScreen(final int mouseX, final int mouseY, final float partialTicks) {
        NeptuneGUI.drawBackgroundRect(0, 0, NeptuneGUI.getScaledWidth(), NeptuneGUI.getScaledHeight());
        for (int i = this.settings.size() - 1; i >= 0; --i) {
            final Setting setting = this.settings.get(i);
            if (setting.isVisible()) {
                if (setting.enabled) {
                    setting.enabled = false;
                    setting.update();
                }
                setting.drawScreen(mouseX, mouseY, partialTicks, this);
            }
        }
    }

    protected void keyTyped(final char character, final int keyCode) throws IOException {
        super.keyTyped(character, keyCode);
        if (Utility.getCurrentScreen() == this && !this.dragging && this.currentSetting != null) {
            this.currentSetting.keyTyped(character, keyCode, this);
        }
    }

    protected void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;
        for (final Setting currentSetting : this.settings) {
            if (currentSetting.isVisible() && currentSetting.isHovered(mouseX, mouseY)) {
                currentSetting.onClicked(mouseX, mouseY, mouseButton, this);
                this.setCurrentSetting(currentSetting);
                return;
            }
        }
        this.setCurrentSetting(null);
        this.dragging = false;
    }

    protected void mouseReleased(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.typing) {
            this.typing = false;
        } else {
            for (final Setting setting : this.settings) {
                if (setting.isVisible() && setting.isHovered(mouseX, mouseY)) {
                    if (!this.dragging) {
                        setting.mouseClicked(mouseX, mouseY, mouseButton, this);
                    }
                    if (this.currentSetting == setting) {
                        setting.mouseReleased(mouseX, mouseY, mouseButton, this);
                    }
                    this.dragging = false;
                    return;
                }
            }
        }
        this.setCurrentSetting(null);
        this.dragging = false;
    }

    protected void mouseClickMove(final int mouseX, final int mouseY, final int mouseButton, long timeSinceLastClick) {
        if (this.currentSetting != null) {
            this.currentSetting.mouseDragged(mouseX - this.lastMouseX, mouseY - this.lastMouseY, mouseButton, this);
            if (!this.typing && !this.currentSetting.isHovered(mouseX, mouseY)) {
                this.typing = true;
            }
        }
        this.dragging = true;
    }

    public void close() {
        try {
            this.keyTyped('\0', 1);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void addSetting(final Setting setting) {
        setting.add(this);
    }

    public boolean isSettingOpen(final Setting setting) {
        return this.currentSetting == setting;
    }

    public void setCurrentSetting(final Setting setting) {
        if (this.currentSetting != setting) {
            if (this.currentSetting != null) {
                this.currentSetting.setOpened(false, this);
            }
            if (setting != null) {
                if (setting.setOpened(true, this)) {
                    this.currentSetting = setting;
                }
            } else {
                this.currentSetting = null;
            }
        }
    }

    public void loadConfig(final String fileName) {
        final File file = new File(fileName);
        if (file.exists()) {
            int n = 0;
            try {
                final FileInputStream fileInputStream = new FileInputStream(file);
                final byte[] byteArray = ByteStreams.toByteArray(fileInputStream);
                fileInputStream.close();
                for (final Module module : Module.modules) {
                    if (n + 3 >= byteArray.length) {
                        return;
                    }
                    if (byteArray[n] == 0 == module.isEnabled()) {
                        module.toggle();
                    }
                    module.bindKey(byteArray[n + 1], byteArray[n + 2] != 0, false);
                    n += 3;
                }
                for (final Setting setting : this.settings) {
                    if (n >= byteArray.length) {
                        return;
                    }
                    final byte b = byteArray[n];
                    ++n;
                    if (b > 0) {
                        if (byteArray.length <= n + b) {
                            return;
                        }
                        final int n2 = (b > 1) ? ((b > 2) ? NativeBufferHelper.getIntFromByteArray(Arrays.copyOfRange(byteArray, n, n + b)) : NativeBufferHelper.getUnsignedShort(NativeBufferHelper.getShortFromByteArray(Arrays.copyOfRange(byteArray, n, n + b)))) : NativeBufferHelper.getUnsignedByte(byteArray[n]);
                        final int from = n + b;
                        if (byteArray.length <= from + n2) {
                            return;
                        }
                        setting.readSettings(Arrays.copyOfRange(byteArray, from, from + n2));
                        n = from + n2;
                    } else {
                        setting.readSettings(new byte[0]);
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public void saveConfig(final String fileName) {
        final File file = new File(fileName);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            final FileOutputStream fileOutputStream = new FileOutputStream(file);
            for (final Module module : Module.modules) {
                fileOutputStream.write(module.isEnabled() ? 1 : 0);
                fileOutputStream.write(module.keybind);
                fileOutputStream.write(module.toggled ? 1 : 0);
            }
            for (Setting setting : this.settings) {
                final byte[] writeSettings = setting.writeSettings();
                if (writeSettings == null) {
                    fileOutputStream.write(0);
                } else {
                    final byte b = (byte) ((writeSettings.length > 0) ? ((writeSettings.length > 255) ? ((writeSettings.length > 65535) ? 4 : 2) : 1) : 0);
                    fileOutputStream.write(b);
                    if (b <= 0) {
                        continue;
                    }
                    if (b > 1) {
                        fileOutputStream.write((b > 2) ? NativeBufferHelper.convertIntArrayToByteArray(writeSettings.length) : NativeBufferHelper.convertShortArrayToByteArray((short) writeSettings.length));
                    } else {
                        fileOutputStream.write((byte) writeSettings.length);
                    }
                    fileOutputStream.write(writeSettings);
                }
            }
            fileOutputStream.close();
        } catch (IOException ex) {
            NeptuneGUI.logMessage(ex.toString());
            ex.printStackTrace();
        }
    }

    public int getBackgroundColor() {
        return this.backgroundColor.getColor();
    }

    public int getForegroundColor() {
        return this.foregroundColor.getColor();
    }

    public int getTextColor() {
        return NeptuneGUI.getColor();
    }

    public void drawString(final String string, final int x, final int y, final int color) {
        NeptuneFontRenderer.drawString(string, x, y, color);
    }

    public void drawString(final String string, final int x, final int y) {
        this.drawString(string, x, y, this.getTextColor());
    }

    public static void drawRect(final int x1, final int y1, final int x2, final int y2, final int color) {
        NeptuneGUI.drawRect(x1, y1, x2 + x1, y2 + y1, color);
    }

    public void drawRect(final int x1, final int y1, final int x2, final int y2, final boolean foreground) {
        drawRect(x1, y1, x2, y2, foreground ? this.getForegroundColor() : this.getBackgroundColor());
    }

    public void drawRect(final int x1, final int y1, final int x2, final int y2) {
        drawRect(x1, y1, x2, y2, this.getBackgroundColor());
    }

    public boolean isTyping() {
        return Utility.getCurrentScreen() == this;
    }
}
