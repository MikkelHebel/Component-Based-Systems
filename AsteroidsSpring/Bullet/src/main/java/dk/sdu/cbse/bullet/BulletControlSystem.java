package dk.sdu.cbse.bullet;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;
import java.util.ArrayList;
import java.util.List;

public class BulletControlSystem implements IEntityProcessingService {
    
    @Override
    public void process(GameData gameData, World world) {
        List<Entity> toRemove = new ArrayList<>();
        for (Entity entity : world.getEntities()) {
            if (entity.getType() != EntityType.PLAYER_BULLET && entity.getType() != EntityType.ENEMY_BULLET) continue;

            double radians = Math.toRadians(entity.getRotation());
            double speed = 400 * gameData.getDelta();
            entity.setX(entity.getX() + Math.cos(radians) * speed);
            entity.setY(entity.getY() + Math.sin(radians) * speed);

            if (entity.getX() < 0 || entity.getX() > gameData.getDisplayWidth()
                    || entity.getY() < 0 || entity.getY() > gameData.getDisplayHeight()) {
                toRemove.add(entity);
            }
        }
        toRemove.forEach(world::removeEntity);
    }
}