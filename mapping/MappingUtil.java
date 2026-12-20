
package neptune.mapping;

import neptune.NeptunePlayerController;
import neptune.Utility;
import neptune.helper.BlockHelper;
import neptune.helper.TargetsHelper;
import neptune.modules.Module;
import neptune.mapping.packets.C02ActionEnum;
import neptune.mapping.packets.C02Packet;
import neptune.settings.FloatSetting;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.*;

public class MappingUtil {
    public static double a;
    public static FloatSetting velocity;

    static {
        MappingUtil.a = 57.2957795;
        MappingUtil.velocity = new FloatSetting("Velocity", -2.0f, 1.0f, 2.0f, 0.05f);
    }

    public static double getEntityID(final Entity entity) {
        return entity.getEntityId();
    }

    public static double getEntityID() {
        return getEntityID(Utility.getPlayer());
    }

    public static double getPosX(final Entity entity) {
        return entity.posX;
    }

    public static double getPosX() {
        return getPosX(Utility.getPlayer());
    }

    public static double getPosY(final Entity entity) {
        return entity.posY;
    }

    public static double getPosY() {
        return getPosY(Utility.getPlayer());
    }

    public static double getPrevPosZ(final Entity entity) {
        return entity.prevPosZ;
    }

    public static double getPrevPosZ() {
        return getPrevPosZ(Utility.getPlayer());
    }

    public static double getMotionX(final Entity entity) {
        return entity.motionX;
    }

    public static double getMotionX() {
        return getMotionX(Utility.getPlayer());
    }

    public static double getMotionY(final Entity entity) {
        return entity.motionY;
    }

    public static double getMotionY() {
        return getMotionY(Utility.getPlayer());
    }

    public static double getMotionZ(final Entity entity) {
        return entity.motionZ;
    }

    public static double getMotionZ() {
        return getMotionZ(Utility.getPlayer());
    }

    public static void setMotionX(final Entity entity, final double x) {
        entity.motionX = x;
    }

    public static void setMotionX(final double x) {
        setMotionX(Utility.getPlayer(), x);
    }

    public static void setMotionY(final Entity entity, final double y) {
        entity.motionY = y;
    }

    public static void setMotionY(final double y) {
        setMotionY(Utility.getPlayer(), y);
    }

    public static void setMotionZ(final Entity entity, final double z) {
        entity.motionZ = z;
    }

    public static void setMotionZ(final double z) {
        setMotionZ(Utility.getPlayer(), z);
    }

    public static float getRotationYaw(final Entity entity) {
        return entity.rotationYaw;
    }

    public static float getRotationYaw() {
        return getRotationYaw(Utility.getPlayer());
    }

    public static void setRotationYaw(final Entity entity, final float yaw) {
        entity.rotationYaw = yaw;
    }

    public static void setRotationYaw(final float yaw) {
        setRotationYaw(Utility.getPlayer(), yaw);
    }

    public static float getRotationPitch(final Entity entity) {
        return entity.rotationPitch;
    }

    public static float getRotationPitch() {
        return getRotationPitch(Utility.getPlayer());
    }

    public static void setRotationPitch(final Entity entity, final float pitch) {
        entity.rotationPitch = pitch;
    }

    public static void setRotationPitch(final float pitch) {
        setRotationPitch(Utility.getPlayer(), pitch);
    }

    public static AxisAlignedBB getEntityBoundingBox(final Entity entity) {
        return entity.boundingBox;
    }

    public static AxisAlignedBB getEntityBoundingBox() {
        return getEntityBoundingBox(Utility.getPlayer());
    }

    public static boolean isOnGround(final Entity entity) {
        return entity.onGround;
    }

    public static boolean isOnGround() {
        return isOnGround(Utility.getPlayer());
    }

    public static void setOnGround(final Entity entity, final boolean onGround) {
        entity.onGround = onGround;
    }

    public static void setOnGround(final boolean onGround) {
        setOnGround(Utility.getPlayer(), onGround);
    }

    public static boolean isInWeb(final Entity entity) {
        return entity.isInWeb;
    }

    public static boolean isInWeb() {
        return isInWeb(Utility.getPlayer());
    }

    public static void setIsInWeb(final Entity entity, final boolean isInWeb) {
        entity.isInWeb = isInWeb;
    }

    public static void setIsInWeb(final boolean isInWeb) {
        setIsInWeb(Utility.getPlayer(), isInWeb);
    }

    public static float getFallDistance(final Entity entity) {
        return entity.fallDistance;
    }

    public static float getFallDistance() {
        return getFallDistance(Utility.getPlayer());
    }

    public static void setFallDistance(final Entity entity, final float fallDistance) {
        entity.fallDistance = fallDistance;
    }

    public static void setFallDistance(final float fallDistance) {
        setFallDistance(Utility.getPlayer(), fallDistance);
    }

    public static double getLastTickPosX(final Entity entity) {
        return entity.lastTickPosX;
    }

    public static double getLastTickPosX() {
        return getLastTickPosX(Utility.getPlayer());
    }

    public static double getLastTickPosY(final Entity entity) {
        return entity.lastTickPosY;
    }

    public static double getLastTickPosY() {
        return getLastTickPosY(Utility.getPlayer());
    }

    public static double getLastTickPosZ(final Entity entity) {
        return entity.lastTickPosZ;
    }

    public static double getLastTickPosZ() {
        return getLastTickPosZ(Utility.getPlayer());
    }

    public static boolean isNoClip(final Entity entity) {
        return entity.noClip;
    }

    public static boolean isNoClip() {
        return isInWeb(Utility.getPlayer());
    }

    public static void setNoClip(final Entity entity, final boolean noClip) {
        entity.noClip = noClip;
    }

    public static void setNoClip(final boolean noClip) {
        setIsInWeb(Utility.getPlayer(), noClip);
    }

    public static void setPositionAndRotation(final Entity entity, final double x, final double y, final double z, final float yaw, final float pitch) {
        entity.setPositionAndRotation(x, y, z, yaw, pitch);
    }

    public static void setPositionAndRotation(final double x, final double y, final double z, final float yaw, final float pitch) {
        setPositionAndRotation(Utility.getPlayer(), x, y, z, yaw, pitch);
    }

    public static String getProfileName(final Entity entity) {
        return entity.getName();
    }

    public static String getProfileName() {
        return getProfileName(Utility.getPlayer());
    }

    public static float getEyeHeight(final Entity entity) {
        return entity.getEyeHeight();
    }

    public static float getEyeHeight() {
        return getEyeHeight(Utility.getPlayer());
    }

    public static int getHurtTime(final EntityLivingBase entityLivingBase) {
        return entityLivingBase.hurtTime;
    }

    public static int getHurtTime() {
        return getHurtTime(Utility.getPlayer());
    }

    public static void setHurtTime(final EntityLivingBase entityLivingBase, final int hurtTime) {
        entityLivingBase.hurtTime = hurtTime;
    }

    public static void setHurtTime(final int hurtTime) {
        setHurtTime(Utility.getPlayer(), hurtTime);
    }

    public static boolean isDead(final EntityLivingBase entityLivingBase) {
        return entityLivingBase.isDead;
    }

    public static boolean isDead() {
        return isDead(Utility.getPlayer());
    }

    public static int getJumpTicks(final EntityLivingBase entityLivingBase) {
        return entityLivingBase.jumpTicks;
    }

    public static int getJumpTicks() {
        return getJumpTicks(Utility.getPlayer());
    }

    public static void addPotionEffect(final EntityLivingBase entityLivingBase, final PotionEffect potionEffect) {
        entityLivingBase.addPotionEffect(potionEffect);
    }

    public static void addPotionEffect(final PotionEffect potionEffect) {
        addPotionEffect(Utility.getPlayer(), potionEffect);
    }

    public static void removePotionEffect(final EntityLivingBase entityLivingBase, final int potionId) {
        entityLivingBase.removePotionEffect(potionId);
    }

    public static void removePotionEffect(final int potionId) {
        removePotionEffect(Utility.getPlayer(), potionId);
    }

    public static void swingItem(final EntityLivingBase entityLivingBase) {
        entityLivingBase.swingItem();
    }

    public static void swingItem() {
        swingItem(Utility.getPlayer());
    }

    public static float getMaxHealth(final EntityLivingBase entityLivingBase) {
        return entityLivingBase.getMaxHealth();
    }

    public static float getMaxHealth() {
        return getMaxHealth(Utility.getPlayer());
    }

    public static float getHealth(final EntityLivingBase entityLivingBase) {
        return entityLivingBase.getHealth();
    }

    public static float getHealth() {
        return getHealth(Utility.getPlayer());
    }

    public static InventoryPlayer getInventory(final EntityPlayer entityPlayer) {
        return entityPlayer.inventory;
    }

    public static InventoryPlayer getInventory() {
        return getInventory(Utility.getPlayer());
    }

    public static Container getInventoryContainer(final EntityPlayer entityPlayer) {
        return entityPlayer.inventoryContainer;
    }

    public static Container getInventoryContainer() {
        return getInventoryContainer(Utility.getPlayer());
    }

    public static PlayerCapabilities getCapabilities(final EntityPlayer entityPlayer) {
        return entityPlayer.capabilities;
    }

    public static PlayerCapabilities getCapabilities() {
        return getCapabilities(Utility.getPlayer());
    }

    public static void onCriticalHit(final EntityPlayer entityPlayer, final Entity entity) {
        entityPlayer.onCriticalHit(entity);
    }

    public static void onCriticalHit(final Entity entity) {
        onCriticalHit(Utility.getPlayer(), entity);
    }

    public static void jump(final EntityPlayer entityPlayer) {
        entityPlayer.jump();
    }

    public static void jump() {
        jump(Utility.getPlayer());
    }

    public static ResourceLocation getSkin(final AbstractClientPlayer abstractClientPlayer) {
        return abstractClientPlayer.getLocationSkin();
    }

    public static ResourceLocation getSkin() {
        return getSkin(Utility.getPlayer());
    }

    public static MovementInput getMovementInput() {
        return Utility.getPlayer().movementInput;
    }

    public static void sendMessage(final String message) {
        Utility.getPlayer().sendChatMessage(message);
    }

    public static void addChatMessage(final IChatComponent chatComponent) {
        Utility.getPlayer().addChatMessage(chatComponent);
    }

    public static void addChatMessage(final String message) {
        addChatMessage(new ChatComponentText(message));
    }

    public static boolean checkAdjacentAndPerformAction(final ItemStack itemStack, final int x, final int y, final int z) {
        for (int i = 0; i < 6; ++i) {
            int newX = x;
            int newY = y;
            int newZ = z;
            if (i == 0) {
                ++newY;
            } else if (i == 1) {
                --newY;
            } else if (i == 2) {
                ++newZ;
            } else if (i == 3) {
                --newZ;
            } else if (i == 4) {
                ++newX;
            } else {
                --newX;
            }
            final BlockPos blockPos = new BlockPos(newX, newY, newZ);
            if (BlockHelper.getBlockID(blockPos) != 0) {
                if (NeptunePlayerController.onPlayerRightClick(itemStack, blockPos, EnumFacing.values()[i], new Vec3((double) newX, (double) newY, (double) newZ))) {
                    swingItem();
                }
                return true;
            }
        }
        return false;
    }

    public static void updateEntityMotionAndCollision(final Entity entity) {
        final boolean isAttacked = entity.attackEntityFrom(DamageSource.causePlayerDamage(Utility.getPlayer()), 0.5f);
        setMotionX(getMotionX() * MappingUtil.velocity.getValue());
        setMotionZ(getMotionZ() * MappingUtil.velocity.getValue());
        if (getFallDistance() > 0.0f && isAttacked) {
            onCriticalHit(entity);
        }
    }

    public static void attack(final Entity entity) {
        if (entity != null && !(entity instanceof EntityPlayerSP) && !Module.canAttack(entity)) {
            NeptunePlayerController.syncCurrentPlayItem0();
            swingItem();
            TargetsHelper.setTarget(entity);
            final C02Packet c02Packet = new C02Packet();
            c02Packet.setAction(C02ActionEnum.ATTACK);
            c02Packet.setEntityID(entity.getEntityId());
            sendPacket(c02Packet.packet);
            updateEntityMotionAndCollision(entity);
            Module.attackEvent(entity);
        }
    }

    public static void smoothlyAdjustEntityRotation(final double targetX, final double targetY, final double targetZ, final float smoothing) {
        final double xDiff = targetX - getPosX();
        final double zDiff = targetZ - getPrevPosZ();
        float yaw = (float) (Math.atan2(zDiff, xDiff) * MappingUtil.a - 90.0);
        final float pitch = (float) (-1.0 * Math.atan2(targetY - getPosY(), Math.sqrt(xDiff * xDiff + zDiff * zDiff)) * MappingUtil.a);
        if (getRotationYaw() - yaw < -180.0f) {
            yaw -= 360.0f;
        } else if (getRotationYaw() - yaw > 180.0f) {
            yaw += 360.0f;
        }
        setRotationYaw(getRotationYaw() - (getRotationYaw() - yaw) * smoothing);
        setRotationPitch(getRotationPitch() - (getRotationPitch() - pitch) * smoothing);
    }

    public static void updateEntityRotation(final double targetX, final double targetY, final double targetZ) {
        final double xDiff = targetX - getPosX();
        final double zDiff = targetZ - getPrevPosZ();
        setRotationYaw((float) (Math.atan2(zDiff, xDiff) * MappingUtil.a - 90.0));
        setRotationPitch((float) (-1.0 * Math.atan2(targetY - getPosY(), Math.sqrt(xDiff * xDiff + zDiff * zDiff)) * MappingUtil.a));
    }

    public static void updateEntityRotation(final Entity entity) {
        updateEntityRotation(getPosX(entity), getPosY(entity), getPrevPosZ(entity));
    }

    public static void sendPacket(final Packet packet) {
        Utility.getPlayer().sendQueue.addToSendQueue(packet);
    }
}
