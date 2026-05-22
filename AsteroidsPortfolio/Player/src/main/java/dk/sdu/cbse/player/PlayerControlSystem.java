package dk.sdu.cbse.player;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.GameKeys;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;
import dk.sdu.cbse.common.util.ServiceLocator;
import dk.sdu.cbse.commonbullet.BulletSPI;
import java.util.ServiceLoader;

public class PlayerControlSystem implements IEntityProcessingService {

    private double shootTimer = 0;

    @Override
    public void process(GameData gameData, World world) {
        shootTimer += gameData.getDelta();

        for (Entity entity : world.getEntities()) {
            if (entity.getType() != EntityType.PLAYER) continue;

            if (gameData.getKeys().isDown(GameKeys.LEFT)) {
                entity.setRotation(entity.getRotation() - 5);
            }
            if (gameData.getKeys().isDown(GameKeys.RIGHT)) {
                entity.setRotation(entity.getRotation() + 5);
            }

            double radians = Math.toRadians(entity.getRotation());
            double speed = 200 * gameData.getPlayerSpeedMultiplier() * gameData.getDelta();

            if (gameData.getKeys().isDown(GameKeys.UP)) {
                entity.setX(entity.getX() + Math.cos(radians) * speed);
                entity.setY(entity.getY() + Math.sin(radians) * speed);
            }
            if (gameData.getKeys().isDown(GameKeys.DOWN)) {
                entity.setX(entity.getX() - Math.cos(radians) * speed);
                entity.setY(entity.getY() - Math.sin(radians) * speed);
            }

            if (gameData.getKeys().isPressed(GameKeys.SPACE) && shootTimer >= gameData.getPlayerShootCooldown()) {
                shootTimer = 0;
                for (BulletSPI bulletSPI : ServiceLoader.load(ServiceLocator.INSTANCE.getPluginLayer(), BulletSPI.class)) {
                    world.addEntity(bulletSPI.createBullet(entity, gameData));
                }
            }

            // Wrap around screen edges
            entity.setX((entity.getX() + gameData.getDisplayWidth()) % gameData.getDisplayWidth());
            entity.setY((entity.getY() + gameData.getDisplayHeight()) % gameData.getDisplayHeight());
        }
    }
}