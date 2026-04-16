package dk.sdu.cbse.player;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.GameKeys;
import dk.sdu.cbse.common.data.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerControlSystemTest {

    private PlayerControlSystem controlSystem;
    private GameData gameData;
    private World world;
    private Player player;

    @BeforeEach
    void setUp() {
        controlSystem = new PlayerControlSystem();
        gameData = new GameData();
        gameData.setDelta(1.0f);
        world = new World();
        player = new Player();
        player.setX(400);
        player.setY(400);
        player.setRotation(0);
        world.addEntity(player);
    }

    @Test
    void playerRotatesLeft_whenLeftKeyHeld() {
        // given left key held
        gameData.getKeys().setKey(GameKeys.LEFT, true);

        controlSystem.process(gameData, world);

        // then rotation decreases by 5 degrees per tick
        assertEquals(-5.0, player.getRotation(), 0.001);
    }

    @Test
    void playerMovesForward_whenUpKeyHeld() {
        // given up key held with rotation 0 so cos(0)=1 and sin(0)=0
        gameData.getKeys().setKey(GameKeys.UP, true);

        controlSystem.process(gameData, world);

        // then x increases by 200 (speed times delta) and y is unchanged
        assertEquals(600.0, player.getX(), 0.001);
        assertEquals(400.0, player.getY(), 0.001);
    }

    @Test
    void playerDoesNotMove_withNoKeysHeld() {
        // given no keys pressed
        controlSystem.process(gameData, world);

        // then position and rotation are unchanged
        assertEquals(400.0, player.getX(), 0.001);
        assertEquals(400.0, player.getY(), 0.001);
        assertEquals(0.0, player.getRotation(), 0.001);
    }
}
