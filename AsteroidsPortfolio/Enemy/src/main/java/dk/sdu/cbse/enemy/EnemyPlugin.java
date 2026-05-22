package dk.sdu.cbse.enemy;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IGamePluginService;
import java.util.ArrayList;
import java.util.List;

public class EnemyPlugin implements IGamePluginService {

    private final List<Entity> enemies = new ArrayList<>();

    @Override
    public void start(GameData gameData, World world) {
        for (int i = 0; i < 3; i++) {
            Enemy enemy = new Enemy();
            enemy.setPolygonCoordinates(-5, -5, 10, 0, -5, 5);
            enemy.setRadius(8);
            enemy.setX(Math.random() * gameData.getDisplayWidth());
            enemy.setY(Math.random() * gameData.getDisplayHeight());
            enemy.setRotation(Math.random() * 360);
            enemy.setHealth(2);
            enemies.add(enemy);
            world.addEntity(enemy);
        }
    }

    @Override
    public void stop(GameData gameData, World world) {
        enemies.forEach(world::removeEntity);
        enemies.clear();
    }
}