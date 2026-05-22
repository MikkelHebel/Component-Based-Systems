package dk.sdu.cbse.enemy;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;
import dk.sdu.cbse.common.util.ServiceLocator;
import dk.sdu.cbse.commonbullet.BulletSPI;
import java.util.ServiceLoader;

public class EnemyControlSystem implements IEntityProcessingService {
    private double shootTimer = 0;
    private double turnTimer = 0;

    @Override
    public void process(GameData gameData, World world) {
        shootTimer += gameData.getDelta();
        turnTimer += gameData.getDelta();

        for (Entity entity : world.getEntities()) {
            if (entity.getType() != EntityType.ENEMY) continue;

            if (turnTimer >= 2.0) {
                entity.setRotation(Math.random() * 360);
            }

            double radians = Math.toRadians(entity.getRotation());
            double speed = 100 * gameData.getEnemySpeedMultiplier() * gameData.getDelta();
            entity.setX(entity.getX() + Math.cos(radians) * speed);
            entity.setY(entity.getY() + Math.sin(radians) * speed);

            // Wrap around screen edges
            entity.setX((entity.getX() + gameData.getDisplayWidth()) % gameData.getDisplayWidth());
            entity.setY((entity.getY() + gameData.getDisplayHeight()) % gameData.getDisplayHeight());

            if (shootTimer >= gameData.getEnemyShootCooldown()) {
                for (BulletSPI bulletSPI : ServiceLoader.load(ServiceLocator.INSTANCE.getPluginLayer(), BulletSPI.class)) {
                    world.addEntity(bulletSPI.createBullet(entity, gameData));
                }
            }
        }

        if (turnTimer >= 2.0) turnTimer = 0;
        if (shootTimer >= gameData.getEnemyShootCooldown()) shootTimer = 0;
    }
}