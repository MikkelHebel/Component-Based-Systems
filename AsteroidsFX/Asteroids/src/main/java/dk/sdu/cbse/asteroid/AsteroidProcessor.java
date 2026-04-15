package dk.sdu.cbse.asteroid;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;

public class AsteroidProcessor implements IEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        for (Entity entity : world.getEntities()) {
            if (entity.getType() != EntityType.ASTEROID) continue;

            double radians = Math.toRadians(entity.getRotation());
            double speed = 80 * gameData.getDelta();
            entity.setX(entity.getX() + Math.cos(radians) * speed);
            entity.setY(entity.getY() + Math.sin(radians) * speed);

            entity.setX((entity.getX() + gameData.getDisplayWidth()) % gameData.getDisplayWidth());
            entity.setY((entity.getY() + gameData.getDisplayHeight()) % gameData.getDisplayHeight());
        }
    }
}