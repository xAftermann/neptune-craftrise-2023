
package neptune;

import io.netty.channel.ChannelHandlerContext;
import neptune.modules.Module;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import io.netty.channel.ChannelHandler;
import neptune.helper.ReflectFields;

@ChannelHandler.Sharable
public class NeptuneNetworkManager extends NetworkManager {
    public NeptuneNetworkManager(final NetworkManager networkManager) {
        super(null);
        ReflectFields.copyNonStaticField(this, networkManager);
        try {
            this.channel.pipeline().replace(networkManager, "packet_handler", this);
        } catch (Exception ex) {
        }
    }

    public void sendPacket(final Packet packet) {
        if (!Module.sendPacketEvent(packet)) {
            super.sendPacket(packet);
        }
    }

    protected void channelRead0(final ChannelHandlerContext channelHandlerContext, final Packet packet) throws Exception {
        if (!Module.channelRead0Event(packet)) {
            super.channelRead0(channelHandlerContext, packet);
        }
    }
}
