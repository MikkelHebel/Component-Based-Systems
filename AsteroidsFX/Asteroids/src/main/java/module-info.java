module Asteroids {
    requires Common;
    requires CommonAsteroids;
    provides dk.sdu.cbse.common.services.IGamePluginService with dk.sdu.cbse.asteroid.AsteroidPlugin;
    provides dk.sdu.cbse.common.services.IEntityProcessingService with dk.sdu.cbse.asteroid.AsteroidProcessor;
    provides dk.sdu.cbse.commonasteroids.IAsteroidSplitter with dk.sdu.cbse.asteroid.AsteroidSplitterImpl;
}