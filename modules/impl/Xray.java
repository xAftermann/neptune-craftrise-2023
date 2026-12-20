
package neptune.modules.impl;

import neptune.helper.RenderHelper;
import neptune.modules.Category;
import neptune.mapping.packets.C07Packet;
import neptune.settings.*;
import neptune.settings.interfaces.IRunnable;
import net.minecraft.network.Packet;
import net.minecraft.util.EnumFacing;
import neptune.mapping.packets.C07ActionEnum;
import neptune.helper.BlockHelper;
import net.minecraft.util.BlockPos;
import neptune.mapping.MappingUtil;
import neptune.NeptuneGUI;

import java.util.ArrayList;
import java.util.List;

public class Xray extends SimpleModule {
    private static List<XrayBlock> highlightedBlocks;
    private static final BooleanSetting bypass = new BooleanSetting("Bypass Anti Xray", false);
    private static final BooleanSetting render = new BooleanSetting("Render", true);
    private static final IntegerSetting range = new IntegerSetting("Xray range", 2, 8, 32);
    private static final IntegerSetting delay = new IntegerSetting("Packet Delay", 0, 15, 30);
    private static final ComponentSetting blocks = new ComponentSetting(null, "Blocks",
            new ColorBool1Setting("Diamond", true, 0, 0, 255, 96),
            new ColorBool1Setting("Iron", false, 128, 128, 128, 96),
            new ColorBool1Setting("Gold", true, 255, 255, 0, 96),
            new ColorBool1Setting("Ametist", true, 255, 0, 255, 96),
            new ColorBool1Setting("Lapis", true, 0, 255, 255, 96),
            new ColorBool1Setting("Redstone", true, 255, 0, 0, 96),
            new ColorBool1Setting("Coal", true, 0, 0, 0, 96),
            new ColorBool1Setting("Emerald", true, 0, 255, 0, 96),
            new ColorBool1Setting("Quartz", false, 128, 0, 0, 96),
            new ColorBool1Setting("Web", false, 255, 255, 255, 96));
    private static final int[] blockIDs = {56, 15, 14, 557, 21, 73, 16, 129, 153, 30};

    private long lastTime;
    private final List<BlockPos> interactedBlocks;
    private final List<Packet> interactPackets;
    private final RunnableSetting clearInteracts;

    public Xray() {
        super(Category.RENDER, 1000, 10000);
        this.lastTime = 0L;
        this.interactedBlocks = new ArrayList<>();
        this.interactPackets = new ArrayList<>();
        this.clearInteracts = new RunnableSetting("Clear Interacts", new XrayRemoveInteractsRunnable(this));
    }

    @Override
    public void onEnable() {
        this.lastTime = NeptuneGUI.lastModuleOpen;
        super.onEnable();
    }

    @Override
    public void onWorldChangeEvent() {
        this.interactedBlocks.clear();
        this.interactPackets.clear();
    }

    @Override
    public void updateDelay() {
        if (isEnabled()) {
            final BlockPos playerPos = new BlockPos(MappingUtil.getPosX(), MappingUtil.getPosY(), MappingUtil.getPrevPosZ());
            final List<BlockPos> nearbyBlocks = BlockHelper.getBlockPositions(BlockHelper.getX(playerPos),
                    BlockHelper.getY(playerPos),
                    BlockHelper.getZ(playerPos),
                    (char) range.getValue());
            List<XrayBlock> highlightedBlocks = null;
            if (render.enabled) {
                highlightedBlocks = new ArrayList<>();
            }
            for (final BlockPos blockPos : nearbyBlocks) {
                if (BlockHelper.getY(blockPos) > 0) {
                    final int blockID = BlockHelper.getBlockID(blockPos);
                    if (bypass.enabled && !interactedBlocks.contains(blockPos)) {
                        interactedBlocks.add(blockPos);
                        if (blockID != 0 && (blockID < 7 || blockID > 11)) {
                            interactPackets.add(new C07Packet(C07ActionEnum.ABORT_DESTROY_BLOCK, blockPos, EnumFacing.UP).packetDigging);
                        }
                    }
                    if (!render.enabled) {
                        continue;
                    }
                    for (int i = 0; i < blockIDs.length; ++i) {
                        if (blockID == blockIDs[i]) {
                            highlightedBlocks.add(new XrayBlock(blockPos, i));
                            break;
                        }
                    }
                }
            }
            if (render.enabled) {
                Xray.highlightedBlocks = highlightedBlocks;
            }
            super.updateDelay();
        }
    }

    @Override
    public void onRender2DEvent() {
        super.onRender2DEvent();
        if (isEnabled() && lastTime + delay.getValue() <= NeptuneGUI.lastModuleOpen) {
            for (long n = lastTime + delay.getValue(); n < NeptuneGUI.lastModuleOpen && !interactPackets.isEmpty(); n += delay.getValue()) {
                MappingUtil.sendPacket(interactPackets.get(0));
                interactPackets.remove(0);
            }
            lastTime = NeptuneGUI.lastModuleOpen;
        }
    }

    @Override
    public void onRenderParticlesEvent(float float1) {
        if (highlightedBlocks != null && render.enabled && isEnabled()) {
            for (final XrayBlock xrayBlock : highlightedBlocks) {
                RenderHelper.calculateAdjustedEntityBoundingBox(xrayBlock.pos,
                        ((ColorBool1Setting) blocks.components[xrayBlock.id]).getColor());
            }
        }
    }

    @Override
    public Setting[] getSettings() {
        return new Setting[]{bypass, render, clearInteracts, blocks, range, delay};
    }

    @Override
    public String getName() {
        return "Xray";
    }

    static class XrayBlock {
        public BlockPos pos;
        public int id;

        public XrayBlock(BlockPos pos, int id) {
            this.pos = pos;
            this.id = id;
        }
    }

    static class XrayRemoveInteractsRunnable implements IRunnable {
        private final Xray xray;

        public XrayRemoveInteractsRunnable(Xray xray) {
            this.xray = xray;
        }

        @Override
        public void onRun() {
            xray.interactedBlocks.clear();
            xray.interactPackets.clear();
        }
    }
}
