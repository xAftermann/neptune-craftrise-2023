
package neptune.helper;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import neptune.modules.Module;
import neptune.NeptuneGUI;
import neptune.Utility;
import neptune.mapping.MappingUtil;

public class RenderHelper {
    public static AxisAlignedBB calculateAdjustedEntityBoundingBox(final Entity entity, double offsetX, double offsetY, double offsetZ) {
        final AxisAlignedBB entityBoundingBox = MappingUtil.getEntityBoundingBox(entity);
        offsetX -= MappingUtil.getPosX(entity);
        offsetY -= MappingUtil.getPosY(entity);
        offsetZ -= MappingUtil.getPrevPosZ(entity);
        return new AxisAlignedBB(entityBoundingBox.minX + offsetX, entityBoundingBox.minY + offsetY, entityBoundingBox.minZ + offsetZ, entityBoundingBox.maxX + offsetX, entityBoundingBox.maxY + offsetY, entityBoundingBox.maxZ + offsetZ);
    }

    public static AxisAlignedBB calculateAdjustedEntityBoundingBox(final Entity entity, final float partialTicks) {
        return calculateAdjustedEntityBoundingBox(entity, MappingUtil.getLastTickPosX(entity) + (MappingUtil.getPosX(entity) - MappingUtil.getLastTickPosX(entity)) * partialTicks - Utility.getRenderManager().renderPosX, MappingUtil.getLastTickPosY(entity) + (MappingUtil.getPosY(entity) - MappingUtil.getLastTickPosY(entity)) * partialTicks - Utility.getRenderManager().renderPosY, MappingUtil.getLastTickPosZ(entity) + (MappingUtil.getPrevPosZ(entity) - MappingUtil.getLastTickPosZ(entity)) * partialTicks - Utility.getRenderManager().renderPosZ);
    }

    public static void enableTransparencyAndBlend() {
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glEnable(GL11.GL_LINE_SMOOTH);
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glDepthMask(false);
    }

    public static void disableTransparencyAndEnableDepth() {
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glDisable(GL11.GL_LINE_SMOOTH);
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glDepthMask(true);
    }

    public static void drawBorderedRect(final int x1, final int y1, final int x2, final int y2, final int color) {
        NeptuneGUI.drawRect(x1, y1, x2 + x1, 1 + y1, color);
        NeptuneGUI.drawRect(x1, y1 + 1, 1 + x1, y2 + y1, color);
        NeptuneGUI.drawRect(x1 + 1, y1 + y2 - 1, x2 + x1, y2 + y1, color);
        NeptuneGUI.drawRect(x1 + x2 - 1, y1 + 1, x1 + x2, y2 + y1 - 1, color);
    }

    public static void drawOutlinedBoundingBox(final AxisAlignedBB axisAlignedBB, final int red, final int green, final int blue, final int alpha) {
        if (alpha > 0 && !Module.drawOutlinedBoundingBoxEvent(axisAlignedBB, red, green, blue, alpha)) {
            GL11.glPushMatrix();
            RenderGlobal.drawOutlinedBoundingBox(axisAlignedBB, red, green, blue, alpha);
            GL11.glPopMatrix();
        }
    }

    public static void drawOutlinedBoundingBox(final AxisAlignedBB axisAlignedBB, final int rgb) {
        drawOutlinedBoundingBox(axisAlignedBB, NativeBufferHelper.getUnsignedByte(rgb >> 16), NativeBufferHelper.getUnsignedByte(rgb >> 8), NativeBufferHelper.getUnsignedByte(rgb), NativeBufferHelper.getUnsignedByte(rgb >> 24));
    }

    public static void drawOutlinedBoundingBox(double x, double y, double z, final double width, final double height, final double depth, final int red, final int green, final int blue, final int alpha) {
        final RenderManager renderManager = Utility.getRenderManager();
        x -= renderManager.renderPosX;
        y -= renderManager.renderPosY;
        z -= renderManager.renderPosZ;
        drawOutlinedBoundingBox(new AxisAlignedBB(x, y, z, x + width, y + height, z + depth), red, green, blue, alpha);
    }

    public static void drawOutlinedBoundingBox(double x, double y, double z, final double width, final double height, final double depth, final int color) {
        final RenderManager renderManager = Utility.getRenderManager();
        x -= renderManager.renderPosX;
        y -= renderManager.renderPosY;
        z -= renderManager.renderPosZ;
        drawOutlinedBoundingBox(new AxisAlignedBB(x, y, z, x + width, y + height, z + depth), color);
    }

    public static void drawOutlinedBoundingBox(final Entity entity, final double x, final double y, final double z) {
        drawOutlinedBoundingBox(calculateAdjustedEntityBoundingBox(entity, x, y, z), TargetsHelper.getCategory(entity).getColor());
    }

    public static void calculateAdjustedEntityBoundingBox(final double x, final double y, final double z, final int color) {
        drawOutlinedBoundingBox(x, y, z, 1.0, 1.0, 1.0, color);
    }

    public static void calculateAdjustedEntityBoundingBox(final BlockPos blockPos, final int color) {
        calculateAdjustedEntityBoundingBox(BlockHelper.getX(blockPos), BlockHelper.getY(blockPos), BlockHelper.getZ(blockPos), color);
    }

    public static void calculateAdjustedEntityBoundingBox(final BlockPos blockPos, final ESPHelper espHelper) {
        calculateAdjustedEntityBoundingBox(blockPos, espHelper.getColor());
    }
}
