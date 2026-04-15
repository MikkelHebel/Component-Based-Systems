package dk.sdu.cbse.commonasteroids;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;

public class Asteroid extends Entity {
    public Asteroid() {
        setType(EntityType.ASTEROID);
    }
}