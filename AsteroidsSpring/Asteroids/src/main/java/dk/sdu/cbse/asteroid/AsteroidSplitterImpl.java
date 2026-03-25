package dk.sdu.cbse.asteroid;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.commonasteroids.Asteroid;
import dk.sdu.cbse.commonasteroids.IAsteroidSplitter;

public class AsteroidSplitterImpl implements IAsteroidSplitter {

    @Override
    public void createSplitAsteroid(Entity e, World world) {
        double newRadius = e.getRadius() / 2;
        if (newRadius < 8) return;

        for (int i = 0; i < 2; i++) {
            Asteroid split = new Asteroid();
            split.setRadius(newRadius);
            split.setPolygonCoordinates(newRadius, -newRadius, -newRadius, -newRadius, -newRadius, newRadius, newRadius, newRadius);
            split.setX(e.getX());
            split.setY(e.getY());
            split.setRotation(e.getRotation() + (i == 0 ? 45 : -45));
            world.addEntity(split);
        }
    }
}