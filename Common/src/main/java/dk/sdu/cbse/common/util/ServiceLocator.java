package dk.sdu.cbse.common.util;

import java.lang.module.Configuration;
import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleFinder;
import java.lang.module.ModuleReference;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public enum ServiceLocator {
    INSTANCE;
    private final Map<Class<?>, ServiceLoader<?>> loaderCache = new HashMap<>();
    private final ModuleLayer pluginLayer;

    ServiceLocator() {
        Path pluginsDir = Path.of("plugins");
        ModuleFinder finder = ModuleFinder.of(pluginsDir);

        List<String> moduleNames = finder.findAll().stream()
            .map(ModuleReference::descriptor)
            .map(ModuleDescriptor::name)
            .toList();

        Configuration config = ModuleLayer.boot()
            .configuration()
            .resolve(finder, ModuleFinder.of(), moduleNames);

        pluginLayer = ModuleLayer.boot()
            .defineModulesWithOneLoader(config, ClassLoader.getSystemClassLoader());
    }

    public ModuleLayer getPluginLayer() {
        return pluginLayer;
    }

    public <T> List<T> locateAll(Class<T> service) {
        @SuppressWarnings("unchecked")
        ServiceLoader<T> loader = (ServiceLoader<T>) loaderCache
            .computeIfAbsent(service, s -> ServiceLoader.load(pluginLayer, service));
        List<T> providers = new ArrayList<>();

        try {
            for (T provider : loader) {
                providers.add(provider);
            }
        } catch (ServiceConfigurationError e) {
            System.err.println("Failed to load service provider: " + e.getMessage());
        }

        return providers;
    }
}