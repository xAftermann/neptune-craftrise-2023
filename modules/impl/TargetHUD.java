
package neptune.modules.impl;

import neptune.modules.Category;
import neptune.modules.Module;
import neptune.settings.Setting;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import neptune.Utility;
import neptune.helper.NeptuneFontRenderer;
import net.minecraft.entity.Entity;
import neptune.NeptuneGUI;
import neptune.helper.TargetsHelper;
import neptune.mapping.MappingUtil;

import java.util.ArrayList;
import java.awt.Color;
import java.util.List;

import neptune.settings.IntegerSetting;
import neptune.settings.FloatSetting;
import neptune.settings.BooleanSetting;

public class TargetHUD extends Module {
    public static int hudWidth;
    public static BooleanSetting onTarget;
    public static BooleanSetting background;
    public static FloatSetting dist;
    public static FloatSetting speed;
    public static IntegerSetting xOff;
    public static IntegerSetting yOff;
    private static int colorWhite;
    public List potentialPositions;
    public int previousHurtTime;
    public int currentHurtTime;
    public float previousHealth;
    public float currentHealth;

    static {
        TargetHUD.hudWidth = 105;
        TargetHUD.onTarget = new BooleanSetting("On Target", true);
        TargetHUD.background = new BooleanSetting("Background", true);
        TargetHUD.dist = new FloatSetting("Distance", 2.0f, 6.0f, 40.0f, 0.5f);
        TargetHUD.speed = new FloatSetting("Speed", 0.005f, 0.05f, 0.1f, 0.005f);
        TargetHUD.xOff = new IntegerSetting("X Offset", -200, 0, 200);
        TargetHUD.yOff = new IntegerSetting("Y Offset", -200, 0, 200);
        TargetHUD.colorWhite = Color.white.getRGB();
    }

    public TargetHUD() {
        super(Category.RENDER);
        this.potentialPositions = new ArrayList();
        this.previousHealth = 0.0f;
        this.currentHealth = 0.0f;
    }

    @Override
    public void onWorldChangeEvent() {
        this.previousHealth = 0.0f;
        this.currentHealth = MappingUtil.getHealth();
        this.currentHurtTime = 0;
    }

    @Override
    public void onRender2DEvent(final float float1) {
        if (this.isEnabled()) {
            Object target = null;
            if (TargetHUD.onTarget.enabled) {
                if (TargetsHelper.getTarget() instanceof EntityLivingBase && !MappingUtil.isDead((EntityLivingBase) TargetsHelper.getTarget()) && MappingUtil.getHealth((EntityLivingBase) TargetsHelper.getTarget()) > 0.0f) {
                    target = TargetsHelper.getTarget();
                }
            } else if (NeptuneGUI.range >= 0.0 && NeptuneGUI.range <= TargetHUD.dist.getValue()) {
                target = NeptuneGUI.target;
            }
            if (target != null) {
                final int n = NeptuneGUI.getScaledWidth() / 2;
                final int n2 = NeptuneGUI.getScaledHeight() / 2;
                int n3 = -14336;
                final float previousHealth = MappingUtil.getHealth((EntityLivingBase) target) / 2.0f;
                final float a = (previousHealth - this.previousHealth) * TargetHUD.speed.getValue();
                if (Math.abs(a) < 0.001) {
                    this.previousHealth = previousHealth;
                } else {
                    this.previousHealth += a;
                }
                final float currentHealth = MappingUtil.getHealth() / 2.0f;
                final float a2 = (currentHealth - this.currentHealth) * TargetHUD.speed.getValue();
                if (Math.abs(a2) < 0.001) {
                    this.currentHealth = currentHealth;
                } else {
                    this.currentHealth += a2;
                }
                final float a3 = this.currentHealth - this.previousHealth;
                if (a3 > 0.0f) {
                    n3 = -16711936;
                } else if (a3 < 0.0f) {
                    n3 = -65536;
                }
                final String profileName = MappingUtil.getProfileName((Entity) target);
                final String format = String.format("%.1f/%.1f", Math.abs(a3), this.previousHealth);
                final int stringWidth = NeptuneFontRenderer.getStringWidth(format);
                int hudWidth = NeptuneFontRenderer.getStringWidth(profileName) + 20 + stringWidth;
                if (hudWidth < TargetHUD.hudWidth) {
                    hudWidth = TargetHUD.hudWidth;
                }
                if (TargetHUD.background.enabled) {
                    NeptuneGUI.drawBackgroundRect(n + TargetHUD.xOff.getValue() - 2, n2 + TargetHUD.yOff.getValue() - 2, n + TargetHUD.xOff.getValue() + hudWidth + 4, n2 + TargetHUD.yOff.getValue() + 19);
                }
                NeptuneFontRenderer.drawString(profileName, n + TargetHUD.xOff.getValue() + 17, n2 + TargetHUD.yOff.getValue() + 1, TargetHUD.colorWhite);
                NeptuneFontRenderer.drawString(format, n + TargetHUD.xOff.getValue() + hudWidth - stringWidth, n2 + TargetHUD.yOff.getValue(), n3);
                final int n4 = (int) ((hudWidth - 20) * this.previousHealth / MappingUtil.getMaxHealth() * 2.0f);
                NeptuneGUI.drawRect(n + TargetHUD.xOff.getValue() + 18, n2 + TargetHUD.yOff.getValue() + 12, n + TargetHUD.xOff.getValue() + 18 + n4, n2 + TargetHUD.yOff.getValue() + 14, n3);
                NeptuneGUI.drawRect(n + TargetHUD.xOff.getValue() + 18 + n4, n2 + TargetHUD.yOff.getValue() + 12, n + TargetHUD.xOff.getValue() + hudWidth - 2, n2 + TargetHUD.yOff.getValue() + 14, n3 + 1073741824);
                try {
                    Utility.getTextureManager().bindTexture((target instanceof AbstractClientPlayer) ? MappingUtil.getSkin((AbstractClientPlayer) target) : MappingUtil.getSkin());
                    if (MappingUtil.getHurtTime((EntityLivingBase) target) > 0) {
                        GL11.glColor4f(1.0f, 0.0f, 0.0f, 1.0f);
                    } else {
                        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    }
                    Gui.drawScaledCustomSizeModalRect(n + TargetHUD.xOff.getValue(), n2 + TargetHUD.yOff.getValue(), 8.0f, 8.0f, 8, 8, 16, 16, 64.0f, 64.0f);
                    if (MappingUtil.getHurtTime((EntityLivingBase) target) > this.currentHurtTime) {
                        TargetHUDPosition.generatePositions(n + TargetHUD.xOff.getValue() + 3, n2 + TargetHUD.yOff.getValue() + 3, 4, 4, 30, this.potentialPositions);
                    }
                    for (int i = this.potentialPositions.size() - 1; i >= 0; --i) {
                        if (((TargetHUDPosition) this.potentialPositions.get(i)).stage == 25) {
                            this.potentialPositions.remove(i);
                        } else {
                            ((TargetHUDPosition) this.potentialPositions.get(i)).update();
                            NeptuneGUI.drawRect((int) ((TargetHUDPosition) this.potentialPositions.get(i)).x, (int) ((TargetHUDPosition) this.potentialPositions.get(i)).y, (int) ((TargetHUDPosition) this.potentialPositions.get(i)).x + 1, (int) ((TargetHUDPosition) this.potentialPositions.get(i)).y + 1, -267403072);
                        }
                    }
                    this.currentHurtTime = MappingUtil.getHurtTime((EntityLivingBase) target);
                } catch (Exception ex) {
                }
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{TargetHUD.onTarget, TargetHUD.dist, TargetHUD.speed, TargetHUD.xOff, TargetHUD.yOff};
    }

    @Override
    public String getName() {
        return "Target Hud";
    }
}
