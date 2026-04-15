package dk.sdu.cbse.common.data;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

public class World {
    private final ConcurrentHashMap<String, Entity> entities = new ConcurrentHashMap<>();

    public void addEntity(Entity entity) {
        entities.put(entity.getID().toString(), entity);
    }

    public void removeEntity(Entity entity) {
        entities.remove(entity.getID().toString());
    }

    public Collection<Entity> getEntities() {
        return entities.values();
    }
}