package pl.panszelescik.proxy_protocol_support.forge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import pl.panszelescik.proxy_protocol_support.shared.ProxyProtocolSupport;
import pl.panszelescik.proxy_protocol_support.shared.config.Config;
import pl.panszelescik.proxy_protocol_support.shared.config.Configuration;

import java.io.File;
import java.io.IOException;

@Mod(value = ProxyProtocolSupport.MODID, dist= Dist.DEDICATED_SERVER)
public class ForgeProxyProtocolInitializer {
    public ForgeProxyProtocolInitializer(IEventBus modEventBus) {
        try {
            Config config = Configuration.loadConfig(new File("./config"));
            ProxyProtocolSupport.initialize(config);
        } catch (IOException e) {
            ProxyProtocolSupport.errorLogger.accept("Error loading config file:");
            throw new RuntimeException(e);
        }
    }
}
