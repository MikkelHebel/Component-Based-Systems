package dk.sdu.cbse.enemy;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;

public class Enemy extends Entity {
    public Enemy() {
        setType(EntityType.ENEMY);
    }
}