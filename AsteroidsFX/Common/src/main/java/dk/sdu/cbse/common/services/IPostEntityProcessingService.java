package dk.sdu.cbse.common.services;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;

/**
 * Post-processing hook called every tick after all {@link IEntityProcessingService}
 * implementations have run. Intended for cross-entity logic such as collision detection.
 */
public interface IPostEntityProcessingService {

    /**
     * Called every tick, after all {@link IEntityProcessingService} calls for this tick.
     *
     * <p><b>Pre-conditions:</b> {@code gameData} != null, {@code world} != null,
     * all {@code IEntityProcessingService} implementations have already run this tick.
     *
     * <p><b>Post-conditions:</b> Post-processing effect applied (e.g. entities removed on
     * collision). {@code gameData} is not modified (except events).
     *
     * @param gameData shared game state
     * @param world entity container; entities may be removed or added
     */
    void process(GameData gameData, World world);
}