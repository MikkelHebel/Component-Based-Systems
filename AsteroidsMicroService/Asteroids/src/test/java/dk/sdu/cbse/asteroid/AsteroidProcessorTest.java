package dk.sdu.cbse.asteroid;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.commonasteroids.Asteroid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AsteroidProcessorTest {

    private AsteroidProcessor processor;
    private GameData gameData;
    private World world;

    @BeforeEach
    void setUp() {
        processor = new AsteroidProcessor();
        gameData = new GameData();
        gameData.setDelta(1.0f);
        world = new World();
    }

    @Test
    void asteroidMoves_inDirectionOfRotation() {
        // given rotation 0 (east), cos(0)=1 and sin(0)=0 so only x changes
        Asteroid asteroid = new Asteroid();
        asteroid.setX(0);
        asteroid.setY(0);
        asteroid.setRotation(0);
        world.addEntity(asteroid);

        processor.process(gameData, world);

        // then x increases by speed (80) and y is unchanged
        assertEquals(80.0, asteroid.getX(), 0.001);
        assertEquals(0.0, asteroid.getY(), 0.001);
    }

    @Test
    void asteroid_wrapsAroundRightEdge() {
        // given x=790, after one tick x=870 which wraps to 70 on an 800 wide screen
        Asteroid asteroid = new Asteroid();
        asteroid.setX(790);
        asteroid.setY(400);
        asteroid.setRotation(0);
        world.addEntity(asteroid);

        processor.process(gameData, world);

        assertEquals(70.0, asteroid.getX(), 0.001);
    }

    @Test
    void nonAsteroidEntities_areNotMoved() {
        // given an enemy entity at a known position
        Entity enemy = new Entity();
        enemy.setType(EntityType.ENEMY);
        enemy.setX(100);
        enemy.setY(100);
        world.addEntity(enemy);

        processor.process(gameData, world);

        // then AsteroidProcessor skips it, position unchanged
        assertEquals(100.0, enemy.getX());
        assertEquals(100.0, enemy.getY());
    }
}
