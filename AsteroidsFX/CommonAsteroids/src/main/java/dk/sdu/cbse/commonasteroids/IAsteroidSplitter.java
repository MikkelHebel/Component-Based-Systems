package dk.sdu.cbse.commonasteroids;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.World;

public interface IAsteroidSplitter {
    /**
     * Splits the given asteroid entity and adds the resulting fragments to the world.
     * If the asteroid is too small to split further, no fragments are added.
     *
     * <p><b>Pre-conditions:</b> {@code e} != null, {@code world} != null,
     * {@code e} has a positive radius.
     *
     * <p><b>Post-conditions:</b> If {@code e.getRadius()} is above the minimum threshold,
     * two new smaller asteroids have been added to {@code world}. Otherwise world is unchanged.
     *
     * @param e the asteroid entity to split
     * @param world entity container; split fragments are added here
     */
    void createSplitAsteroid(Entity e, World world);
}