package dk.sdu.cbse.common.services;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;

public interface IGamePluginService {

    /**
     * Called once when the plugin is started. Creates initial entities and adds them to the world.
     *
     * <p><b>Pre-conditions:</b> {@code gameData} != null, {@code world} != null,
     * display dimensions are set in {@code gameData}.
     *
     * <p><b>Post-conditions:</b> All entities owned by this plugin have been added to
     * {@code world}. {@code gameData} is not modified (except events).
     *
     * @param gameData shared game state
     * @param world entity container; plugin adds its initial entities here
     */
    void start(GameData gameData, World world);

    /**
     * Called when the plugin is stopped. Removes all plugin-owned entities from the world.
     *
     * <p><b>Pre-conditions:</b> {@code gameData} != null, {@code world} != null,
     * {@code world} contains all entities this plugin is responsible for.
     *
     * <p><b>Post-conditions:</b> All plugin-owned entities have been removed from
     * {@code world}. {@code gameData} is not modified (except events).
     *
     * @param gameData shared game state
     * @param world entity container; plugin-owned entities are removed
     */
    void stop(GameData gameData, World world);
}