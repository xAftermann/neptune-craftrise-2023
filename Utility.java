
package neptune;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.src.Config;
import net.minecraft.util.MovingObjectPosition;

public class Utility {
    private static Minecraft mc;

    static {
        Utility.mc = Config.getMinecraft();
    }

    public static Minecraft getMinecraft() {
        return Utility.mc;
    }


    public static EntityPlayerSP getPlayer() {
        return mc.thePlayer;
    }

    public static TextureManager getTextureManager() {
        return Config.getTextureManager();
    }

    public static PlayerControllerMP getPlayerController() {
        return Utility.mc.playerController;
    }

    public static void setPlayerController(final PlayerControllerMP playerControllerMP) {
        Utility.mc.playerController = playerControllerMP;
    }

    public static WorldClient getWorld() {
        return Utility.mc.theWorld;
    }

    public static RenderManager getRenderManager() {
        return Utility.mc.getRenderManager();
    }

    public static ItemRenderer getItemRenderer() {
        return Utility.mc.itemRenderer;
    }

    public static void setItemRenderer(final ItemRenderer itemRenderer) {
        Utility.mc.itemRenderer = itemRenderer;
    }

    public static EntityLivingBase getRenderViewEntity() {
        return (EntityLivingBase) Utility.mc.renderViewEntity;
    }

    public static void setRenderViewEntity(final EntityLivingBase entityLivingBase) {
        Utility.mc.renderViewEntity = entityLivingBase;
    }

    public static EffectRenderer getEffectRenderer() {
        return Utility.mc.effectRenderer;
    }

    public static void setEffectRenderer(final EffectRenderer effectRenderer) {
        Utility.mc.effectRenderer = effectRenderer;
    }

    public static FontRenderer getFontRenderer() {
        return Utility.mc.fontRendererObj;
    }

    public static GuiScreen getCurrentScreen() {
        return Utility.mc.currentScreen;
    }

    public static void displayGuiScreen(final GuiScreen guiScreen) {
        Utility.mc.displayGuiScreen(guiScreen
                //
        );
    }

    public static EntityRenderer getEntityRenderer() {
        return Utility.mc.entityRenderer;
    }

    public static void setEntityRenderer(final EntityRenderer entityRenderer) {
        Utility.mc.entityRenderer = entityRenderer;
    }

    public static GuiIngame getInGameGUI() {
        return Utility.mc.ingameGUI;
    }

    public static void setInGameGUI(final GuiIngame guiInGame) {
        Utility.mc.ingameGUI = guiInGame;
    }

    public static MovingObjectPosition getObjectMouseOver() {
        return Utility.mc.objectMouseOver;
    }

    public static GameSettings getGameSettings() {
        return Config.getGameSettings();
    }
}
