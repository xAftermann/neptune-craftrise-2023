
package neptune;

import java.awt.Color;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import neptune.helper.NeptuneFontRenderer;
import neptune.helper.FriendHelper;
import neptune.helper.ReflectFields;
import neptune.helper.TargetsHelper;
import neptune.mapping.MappingUtil;
import neptune.modules.Module;
import neptune.settings.*;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class NeptuneGUI extends GuiIngame {
    public static int color = 0;
    public static long lastModuleOpen = 0;
    public static List<String> chatMessages = new ArrayList<>();
    public static boolean[] keybinds = new boolean[256];
    public static boolean trueTarget = false;
    public static boolean foundTarget = false;
    public static boolean[] mouseButtons = new boolean[Mouse.getButtonCount()];
    public static KeyBinding keybindForward = Utility.getGameSettings().keyBindForward;
    public static KeyBinding keybindLeft = Utility.getGameSettings().keyBindLeft;
    public static KeyBinding keybindBack = Utility.getGameSettings().keyBindBack;
    public static KeyBinding keybindRight = Utility.getGameSettings().keyBindRight;
    public static KeyBinding keybindJump = Utility.getGameSettings().keyBindJump;
    public static KeyBinding keybindSneak = Utility.getGameSettings().keyBindSneak;
    public static List<Notification> notifications = new ArrayList<>();
    public static double delay = 0.0;
    public static EntityPlayer target;
    public static double range = 0.0;
    public static ScaledResolution resolution;
    public static Object currentWorld;
    public static BooleanSetting useRGB = new BooleanSetting("RGB", false);
    public static ColorRGBSetting textColor = new ColorRGBSetting("Text", 238, 238, 238);
    public static FloatSetting rangeSetting = new FloatSetting("Range", 1.0f, 4.15f, 10.0f, 0.05f);
    public static StringSetting playerName = new StringSetting("Woldan");

    public NeptuneGUI(GuiIngame guiInGame) {
        super(Utility.getMinecraft());
        ReflectFields.copyNonStaticField(this, guiInGame);
        delay = 0.0;
    }

    public void renderGameOverlay(float partialTicks /*, final long toXor*/) {
        lastModuleOpen = System.currentTimeMillis();
        resolution = new ScaledResolution(Utility.getMinecraft());
        color = getColor(4.0f, 0.8f, 1.0f);
        //Neptune.zkmParam = toXor;
        final PlayerControllerMP playerController = Utility.getPlayerController();
        if (playerController != null && !(playerController instanceof NeptunePlayerController)) {
            Utility.setPlayerController(new NeptunePlayerController(playerController));
        }
        super.renderGameOverlay(partialTicks);
        final WorldClient world = Utility.getWorld();
        if (currentWorld != world) {
            currentWorld = world;
            Module.worldChange();
        }
        range = -1.0;
        foundTarget = false;
        int index = 0;
        final List<EntityPlayer> playerEntities = Utility.getWorld().playerEntities;
        for (int i = playerEntities.size() - 1; i >= 0; --i) {
            final EntityPlayer entityPlayer = playerEntities.get(i);
            final String profileName = MappingUtil.getProfileName(entityPlayer);
            if (!(entityPlayer instanceof EntityPlayerSP) && !MappingUtil.isDead(entityPlayer) && MappingUtil.getHealth(entityPlayer) > 0.0f && !FriendHelper.isBlack(profileName)) {
                final double distanceX = MappingUtil.getPosX(entityPlayer) - MappingUtil.getPosX();
                final double distanceY = MappingUtil.getPosY(entityPlayer) - MappingUtil.getPosY();
                final double distanceZ = MappingUtil.getPrevPosZ(entityPlayer) - MappingUtil.getPrevPosZ();
                final double sqrt = Math.sqrt(distanceX * distanceX + distanceY * distanceY + distanceZ * distanceZ);
                if (trueTarget && index == 0 && profileName.equals(playerName.getValue())) {
                    index = 1;
                    if (rangeSetting.getValue() > sqrt) {
                        foundTarget = true;
                        range = sqrt;
                        target = entityPlayer;
                        break;
                    }
                }
                if (range > sqrt || range < 0.0) {
                    range = sqrt;
                    target = entityPlayer;
                }
            }
        }
        NeptuneFontRenderer.drawString("Neptune", 4, resolution.getScaledHeight() - 20);
        for (String value : chatMessages) {
            MappingUtil.addChatMessage(new ChatComponentText(value));
        }
        chatMessages.clear();
        if (delay != 0.0) {
            final Notification notification = notifications.get(0);
            if (lastModuleOpen - notification.c - delay >= 0.0) {
                delay = 0.0;
                notifications.remove(notification);
            } else {
                final int height = 2 * NeptuneFontRenderer.getFontHeight() + 12;
                final int stringWidth = NeptuneFontRenderer.getStringWidth(notification.title);
                final int stringWidth2 = NeptuneFontRenderer.getStringWidth(notification.message);
                final int maxWidth = Math.max(stringWidth, stringWidth2);
                drawBackgroundRect(resolution.getScaledWidth() - maxWidth - 8, resolution.getScaledHeight(), resolution.getScaledWidth(), resolution.getScaledHeight() - height);
                NeptuneFontRenderer.drawString(notification.title, resolution.getScaledWidth() - maxWidth - 4, 4 + resolution.getScaledHeight() - height);
                NeptuneFontRenderer.drawString(notification.message, resolution.getScaledWidth() - maxWidth - 4, 4 + resolution.getScaledHeight() - height / 2);
            }
        } else if (notifications.size() > 0) {
            delay = lastModuleOpen;
        }
        final boolean allowUserInput = Utility.getCurrentScreen() == null || Utility.getCurrentScreen().allowUserInput;
        for (int j = 1; j < keybinds.length; ++j) {
            if (Keyboard.isKeyDown(j)) {
                if (!keybinds[j]) {
                    Module.onKeybindPress(j, allowUserInput);
                    keybinds[j] = true;
                }
                Module.onKeyPress(j, allowUserInput);
            } else if (keybinds[j]) {
                keybinds[j] = false;
                Module.onReleaseKey(j, allowUserInput);
            }
        }
        for (int k = 0; k < mouseButtons.length; ++k) {
            if (Mouse.isButtonDown(k)) {
                if (!mouseButtons[k]) {
                    Module.onMouseBind(k, allowUserInput);
                    mouseButtons[k] = true;
                }
                Module.onMouseClick(k, allowUserInput);
            } else if (mouseButtons[k]) {
                mouseButtons[k] = false;
                Module.onReleaseMouse(k, allowUserInput);
            }
        }
        Module.preRender2DEvent(partialTicks);
        Module.render2DEvent();
        TargetsHelper.removeExpiredVIPs();
    }

    public static int getScaledWidth() {
        return resolution.getScaledWidth();
    }

    public static int getScaledHeight() {
        return resolution.getScaledHeight();
    }

    public static boolean getKeybind(int key) {
        return keybinds[key];
    }

    public static int getColor(float hue, float saturation, float brightness) {
        return Color.HSBtoRGB(System.currentTimeMillis() % (int) (hue * 1000.0f) / (hue * 1000.0f), saturation, brightness);
    }

    public static String getClipboard() {
        try {
            return (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
        } catch (HeadlessException | UnsupportedFlavorException | IOException ex) {
            return "";
        }
    }

    public static void addNotification(Notification notification) {
        notifications.add(notification);
    }

    public static void addNotification(String message1, String message2, int duration) {
        addNotification(new Notification(message1, message2, duration));
    }

    public static void drawRect(int x1, int y1, int x2, int y2, int color) {
        Gui.drawRect(x1, y1, x2, y2, color);
    }

    public static void drawBackgroundRect(int x1, int y1, int x2, int y2) {
        drawRect(x1, y1, x2, y2, -1879048192);
    }

    public static int getColor() {
        return useRGB.enabled ? color : textColor.getColor();
    }

    public static boolean logMessage(String message) {
        if (Utility.getPlayer() == null) {
            chatMessages.add(message);
            return false;
        }
        MappingUtil.addChatMessage(message);
        return true;
    }

    public static boolean logMessage(Object object) {
        if (object == null) {
            return logMessage("null");
        }
        return logMessage(object.toString());
    }
}
