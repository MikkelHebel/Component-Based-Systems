package dk.sdu.cbse.common.services;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;

public interface IEntityProcessingService {

    /**
     * Called every game tick. Updates the state of all entities this processor owns.
     * Call order across implementations is NOT guaranteed.
     *
     * <p><b>Pre-conditions:</b> {@code gameData} != null, {@code world} != null,
     * {@code gameData.getDelta()} is non-negative.
     *
     * <p><b>Post-conditions:</b> All owned entities have been updated for the current tick.
     * {@code gameData} is not modified (except events). Errors are handled internally.
     *
     * @param gameData shared game state including delta time and input
     * @param world entity container; entities may be added or removed
     */
    void process(GameData gameData, World world);
}