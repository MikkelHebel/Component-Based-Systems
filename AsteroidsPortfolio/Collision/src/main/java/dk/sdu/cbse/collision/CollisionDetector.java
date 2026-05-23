package dk.sdu.cbse.collision;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IPostEntityProcessingService;
import dk.sdu.cbse.common.util.ServiceLocator;
import dk.sdu.cbse.commonasteroids.IAsteroidSplitter;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

public class CollisionDetector implements IPostEntityProcessingService {

    @Override
    public void process(GameData gameData, World world) {
        List<Entity> entities = new ArrayList<>(world.getEntities());

        for (int i = 0; i < entities.size(); i++) {
            Entity e1 = entities.get(i);
            for (int j = i + 1; j < entities.size(); j++) {
                Entity e2 = entities.get(j);

                if (!collides(e1, e2)) continue;

                EntityType t1 = e1.getType();
                EntityType t2 = e2.getType();

                boolean e1IsBullet = (t1 == EntityType.PLAYER_BULLET || t1 == EntityType.ENEMY_BULLET);
                boolean e2IsBullet = (t2 == EntityType.PLAYER_BULLET || t2 == EntityType.ENEMY_BULLET);

                // bullets pass through each other; asteroids pass through each other
                if (e1IsBullet && e2IsBullet) continue;
                if (t1 == EntityType.ASTEROID && t2 == EntityType.ASTEROID) continue;

                // no friendly fire
                if (t1 == EntityType.PLAYER_BULLET && t2 == EntityType.PLAYER) continue;
                if (t2 == EntityType.PLAYER_BULLET && t1 == EntityType.PLAYER) continue;
                if (t1 == EntityType.ENEMY_BULLET && t2 == EntityType.ENEMY) continue;
                if (t2 == EntityType.ENEMY_BULLET && t1 == EntityType.ENEMY) continue;

                // bullet hits asteroid: split asteroid, remove bullet
                if (e1IsBullet && t2 == EntityType.ASTEROID) {
                    splitAndRemove(e2, e1, world);
                    if (t1 == EntityType.PLAYER_BULLET) gameData.addScore(10);
                    continue;
                }
                if (e2IsBullet && t1 == EntityType.ASTEROID) {
                    splitAndRemove(e1, e2, world);
                    if (t2 == EntityType.PLAYER_BULLET) gameData.addScore(10);
                    continue;
                }


                // bullet hits ship: damage ship, always remove bullet
                if (e1IsBullet && (t2 == EntityType.PLAYER || t2 == EntityType.ENEMY)) {
                    world.removeEntity(e1);
                    damageOrRemove(e2, world, gameData);
                    continue;
                }
                if (e2IsBullet && (t1 == EntityType.PLAYER || t1 == EntityType.ENEMY)) {
                    world.removeEntity(e2);
                    damageOrRemove(e1, world, gameData);
                    continue;
                }

                // all other collisions (ship + asteroid, ship + ship): instant kill both
                world.removeEntity(e1);
                world.removeEntity(e2);
                if (t1 == EntityType.PLAYER || t2 == EntityType.PLAYER) {
                    gameData.setGameOver(true);
                }
            }
        }
    }

    private void splitAndRemove(Entity asteroid, Entity bullet, World world) {
        ServiceLoader.load(ServiceLocator.INSTANCE.getPluginLayer(), IAsteroidSplitter.class)
                .stream().findFirst()
                .map(ServiceLoader.Provider::get)
                .ifPresent(s -> s.createSplitAsteroid(asteroid, world));
        world.removeEntity(asteroid);
        world.removeEntity(bullet);
    }

    private void damageOrRemove(Entity entity, World world, GameData gameData) {
        entity.setHealth(entity.getHealth() - 1);
        if (entity.getHealth() <= 0) {
            world.removeEntity(entity);
            if (entity.getType() == EntityType.ENEMY) {
                gameData.addScore(25);
            }
            if (entity.getType() == EntityType.PLAYER) {
                gameData.setGameOver(true);
            }
        }
    }

    private boolean collides(Entity a, Entity b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        return Math.hypot(dx, dy) < (a.getRadius() + b.getRadius());
    }
}
