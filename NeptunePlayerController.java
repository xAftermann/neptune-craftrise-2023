
package neptune;

import neptune.mapping.MappingUtil;
import neptune.modules.Module;
import neptune.helper.ReflectFields;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;

public class NeptunePlayerController extends PlayerControllerMP {
    public NeptunePlayerController(final PlayerControllerMP playerControllerMP) {
        super(null, null);
        ReflectFields.copyNonStaticField(this, playerControllerMP);
    }

    public boolean clickBlock(final BlockPos blockPos, final EnumFacing enumFacing) {
        Module.clickBlockEvent(blockPos, enumFacing);
        return super.clickBlock(blockPos, enumFacing);
    }

    public boolean interactWithEntitySendPacket(final EntityPlayer entityPlayer, final Entity entity) {
        return !Module.interactWithEntitySendPacketEvent(entityPlayer, entity) && super.interactWithEntitySendPacket(entityPlayer, entity);
    }

    public boolean isNotCreative() {
        return super.isNotCreative() || Module.isNotCreativeEvent();
    }

    public boolean getIsHittingBlock() { //func_181040_m diger adi
        return false;
    }

    public void attackEntity(final EntityPlayer entityPlayer, final Entity entity
                             //, final String darelSpringsCheck, final long param
    ) {
        if (!Module.attackEntityEvent(entityPlayer, entity)) {
            MappingUtil.attack(entity);
        }
    }

    public boolean onPlayerRightClick(final EntityPlayerSP entityPlayerSP, final WorldClient worldClient, final ItemStack itemStack, final BlockPos blockPos, final EnumFacing enumFacing, final Vec3 vec3) {
        return Module.playerRightClickEvent(blockPos, enumFacing) || super.onPlayerRightClick(entityPlayerSP, worldClient, itemStack, blockPos, enumFacing, vec3);
    }

    public boolean onPlayerRightClickPlayer(final ItemStack itemStack, final BlockPos blockPos, final EnumFacing enumFacing, final Vec3 vec3) {
        return super.onPlayerRightClick(Utility.getPlayer(), Utility.getWorld(), itemStack, blockPos, enumFacing, vec3);
    }

    public static void resetBlockRemoving0() {
        Utility.getPlayerController().resetBlockRemoving(
                //Neptune.zkmParam
        );
    }

    public static void windowClick(final int integer1, final int integer2, final int integer3, final int integer4) {
        Utility.getPlayerController().windowClick(integer1, integer2, integer3, integer4, Utility.getPlayer());
    }

    public static void syncCurrentPlayItem0() {
        Utility.getPlayerController().syncCurrentPlayItem();
    }

    public static boolean onPlayerRightClick(final ItemStack itemStack, final BlockPos blockPos, final EnumFacing enumFacing, final Vec3 vec3) {
        final PlayerControllerMP playerController = Utility.getPlayerController();
        if (playerController instanceof NeptunePlayerController) {
            return ((NeptunePlayerController) playerController).onPlayerRightClickPlayer(itemStack, blockPos, enumFacing, vec3);
        }
        return playerController.onPlayerRightClick(Utility.getPlayer(), Utility.getWorld(), itemStack, blockPos, enumFacing, vec3);
    }
}
