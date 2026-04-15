package dk.sdu.cbse.asteroid;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IGamePluginService;
import dk.sdu.cbse.commonasteroids.Asteroid;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AsteroidPlugin implements IGamePluginService {
    private final List<Entity> asteroids = new ArrayList<>();

    @Override
    public void start(GameData gameData, World world) {
        for (int i = 0; i < 3; i++) {
            Entity a = createAsteroid(gameData);
            asteroids.add(a);
            world.addEntity(a);
        }
    }

    @Override
    public void stop(GameData gameData, World world) {
        asteroids.forEach(world::removeEntity);
        asteroids.clear();
    }

    private Entity createAsteroid(GameData gameData) {
        Random rnd = new Random();
        Asteroid asteroid = new Asteroid();
        int size = rnd.nextInt(20) + 20;
        asteroid.setPolygonCoordinates(size, -size, -size, -size, -size, size, size, size);
        asteroid.setRadius(size);
        asteroid.setRotation(rnd.nextDouble() * 360);

        double cx = gameData.getDisplayWidth() / 2.0;
        double cy = gameData.getDisplayHeight() / 2.0;
        double x, y;
        do {
            x = rnd.nextInt(gameData.getDisplayWidth());
            y = rnd.nextInt(gameData.getDisplayHeight());
        } while (Math.hypot(x - cx, y - cy) < 150);

        asteroid.setX(x);
        asteroid.setY(y);
        return asteroid;
    }
}