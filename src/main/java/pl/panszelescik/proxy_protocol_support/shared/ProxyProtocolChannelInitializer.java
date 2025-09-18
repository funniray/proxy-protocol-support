package pl.panszelescik.proxy_protocol_support.shared;

import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;
import io.netty.handler.codec.haproxy.HAProxyMessageDecoder;

import java.lang.reflect.Method;

/**
 * Initializes HAProxyMessageDecoder and ProxyProtocolHandler
 *
 * @author PanSzelescik
 * @see io.netty.handler.codec.haproxy.HAProxyMessageDecoder
 * @see pl.panszelescik.proxy_protocol_support.shared.ProxyProtocolHandler
 */
public class ProxyProtocolChannelInitializer extends ChannelInitializer<Channel> {

    private static final Method INIT_CHANNEL_INITIALIZER;

    static {
        try {
            INIT_CHANNEL_INITIALIZER = ChannelInitializer.class.getDeclaredMethod("initChannel", Channel.class);
            INIT_CHANNEL_INITIALIZER.setAccessible(true);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    private final ChannelInitializer<?> originalChannelInitializer;

    public ProxyProtocolChannelInitializer(ChannelInitializer<?> originalChannelInitializer) {
        this.originalChannelInitializer = originalChannelInitializer;
    }

    @Override
    protected void initChannel(Channel channel) throws Exception {
        INIT_CHANNEL_INITIALIZER.invoke(originalChannelInitializer, channel);

        if (!ProxyProtocolSupport.enableProxyProtocol) {
            return;
        }

        channel.pipeline()
                .addAfter("timeout", "haproxy-decoder", new HAProxyMessageDecoder())
                .addAfter("haproxy-decoder", "haproxy-handler", new ProxyProtocolHandler());
    }
}
