package dk.sdu.cbse.asteroid;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.commonasteroids.Asteroid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class AsteroidSplitterImplTest {

    @Spy
    World world = new World();

    private final AsteroidSplitterImpl splitter = new AsteroidSplitterImpl();

    @Test
    void asteroidSplits_intoTwoEntities() {
        // given radius 16 is large enough, half (8) meets the minimum threshold
        Asteroid asteroid = asteroidWithRadius(16);

        // when
        splitter.createSplitAsteroid(asteroid, world);

        // then exactly two child asteroids added
        then(world).should(times(2)).addEntity(any(Asteroid.class));
    }

    @Test
    void asteroidDoesNotSplit_belowMinRadius() {
        // given radius 14, half is 7 which falls below the 8 unit minimum
        Asteroid asteroid = asteroidWithRadius(14);

        // when
        splitter.createSplitAsteroid(asteroid, world);

        // then nothing added, asteroid disappears without spawning children
        then(world).should(never()).addEntity(any());
    }

    @Test
    void splitAsteroids_haveHalfRadius() {
        // given
        Asteroid asteroid = asteroidWithRadius(16);

        // when
        splitter.createSplitAsteroid(asteroid, world);

        // then each child carries exactly half the parent's radius
        for (Entity child : world.getEntities()) {
            assertEquals(8.0, child.getRadius());
        }
    }

    private Asteroid asteroidWithRadius(double radius) {
        Asteroid a = new Asteroid();
        a.setRadius(radius);
        return a;
    }
}
