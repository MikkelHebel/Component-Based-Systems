package dk.sdu.cbse;

import dk.sdu.cbse.common.services.IEntityProcessingService;
import dk.sdu.cbse.common.services.IGamePluginService;
import dk.sdu.cbse.common.services.IPostEntityProcessingService;
import dk.sdu.cbse.common.util.ServiceLocator;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class GameConfig {

    @Bean
    public List<IGamePluginService> pluginServices() {
        return ServiceLocator.INSTANCE.locateAll(IGamePluginService.class);
    }

    @Bean
    public List<IEntityProcessingService> entityProcessors() {
        return ServiceLocator.INSTANCE.locateAll(IEntityProcessingService.class);
    }

    @Bean
    public List<IPostEntityProcessingService> postEntityProcessors() {
        return ServiceLocator.INSTANCE.locateAll(IPostEntityProcessingService.class);
    }

    @Bean
    public Game game(List<IGamePluginService> pluginServices,
                     List<IEntityProcessingService> entityProcessors,
                     List<IPostEntityProcessingService> postEntityProcessors) {
        return new Game(pluginServices, entityProcessors, postEntityProcessors);
    }
}