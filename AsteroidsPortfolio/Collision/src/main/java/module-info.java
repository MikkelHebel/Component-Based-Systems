module Collision {
    requires Common;
    requires CommonAsteroids;
    uses dk.sdu.cbse.commonasteroids.IAsteroidSplitter;
    provides dk.sdu.cbse.common.services.IPostEntityProcessingService with dk.sdu.cbse.collision.CollisionDetector;
}