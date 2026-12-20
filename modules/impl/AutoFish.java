
package neptune.modules.impl;

import neptune.NeptuneGUI;
import neptune.modules.Category;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

import java.util.List;

import neptune.helper.InventoryHelper;
import neptune.mapping.MappingUtil;
import net.minecraft.entity.Entity;
import neptune.mapping.packets.S29Packet;
import neptune.Utility;
import net.minecraft.network.Packet;

public class AutoFish extends SimpleModule {
    public int catchCount;
    public long startTime;

    public AutoFish() {
        super(Category.PLAYER, 5000, 1000);
    }

    @Override
    public boolean onReceivePacketEvent(final Packet packet, final boolean isClientPacket) {
        if (isEnabled() && !isClientPacket && Utility.getPlayer() != null && packet.getClass() == S29Packet.getClazz()) {
            final S29Packet s29Packet = new S29Packet(packet);
            if (s29Packet.soundName().equals("random.splash")) {
                final List<Entity> loadedEntities = Utility.getWorld().loadedEntityList;
                for (int i = loadedEntities.size() - 1; i >= 0; --i) {
                    if (loadedEntities.get(i) != null && loadedEntities.get(i) instanceof EntityFishHook) {
                        final EntityFishHook entity = (EntityFishHook) loadedEntities.get(i);
                        if (entity.angler == Utility.getPlayer()) {
                            final double dx = MappingUtil.getPosX(entity) - s29Packet.posX();
                            final double dy = MappingUtil.getPosY(entity) - s29Packet.posZ();
                            final double dz = MappingUtil.getPrevPosZ(entity) - s29Packet.posZ();
                            if (Math.sqrt(dx * dx + dy * dy + dz * dz) < 0.3) {
                                Utility.getPlayerController().sendUseItem(Utility.getPlayer(), Utility.getWorld(), InventoryHelper.getCurrentItemStack());
                                Utility.getPlayerController().sendUseItem(Utility.getPlayer(), Utility.getWorld(), InventoryHelper.getCurrentItemStack());
                                ++this.catchCount;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public void updateDelay() {
        super.updateDelay();
        if (isEnabled()) {
            final List<Entity> loadedEntities = Utility.getWorld().loadedEntityList;
            for (int i = loadedEntities.size() - 1; i >= 0; --i) {
                if (loadedEntities.get(i) != null && loadedEntities.get(i) instanceof EntityFishHook && ((EntityFishHook) loadedEntities.get(i)).angler == Utility.getPlayer()) {
                    return;
                }
            }
            final ItemStack currentItemStack = InventoryHelper.getCurrentItemStack();
            if (currentItemStack != null && Item.getIdFromItem(currentItemStack.getItem()) == 346) {
                Utility.getPlayerController().sendUseItem(Utility.getPlayer(), Utility.getWorld(), InventoryHelper.getCurrentItemStack());
            }
        }
    }

    @Override
    public void onEnable() {
        this.catchCount = 0;
        this.startTime = NeptuneGUI.lastModuleOpen;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        NeptuneGUI.logMessage("Catches: " + this.catchCount);
        NeptuneGUI.logMessage("Elapsed Time: " + (NeptuneGUI.lastModuleOpen - this.startTime) / 1000.0);
        super.onDisable();
    }

    @Override
    public String getName() {
        return "Auto Fish";
    }
}
