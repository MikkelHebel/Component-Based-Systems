package dk.sdu.cbse.player;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;

public class Player extends Entity {
    public Player() {
        setType(EntityType.PLAYER);
    }
}