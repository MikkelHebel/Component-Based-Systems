package dk.sdu.cbse.common.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public enum ServiceLocator {
    INSTANCE;

    private final Map<Class<?>, ServiceLoader<?>> cache = new HashMap<>();

    @SuppressWarnings("unchecked")
    public <T> List<T> locateAll(Class<T> service) {
        ServiceLoader<T> loader = (ServiceLoader<T>) cache
                .computeIfAbsent(service, s -> ServiceLoader.load(s));
        List<T> list = new ArrayList<>();
        try {
            for (T provider : loader) {
                list.add(provider);
            }
        } catch (ServiceConfigurationError e) {
            System.err.println("Failed to load service provider: " + e.getMessage());
        }
        return list;
    }
}
