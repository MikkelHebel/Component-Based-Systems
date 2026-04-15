module Bullet {
    requires Common;
    requires CommonBullet;
    provides dk.sdu.cbse.common.services.IEntityProcessingService with dk.sdu.cbse.bullet.BulletControlSystem;
    provides dk.sdu.cbse.commonbullet.BulletSPI with dk.sdu.cbse.bullet.BulletSPIImpl;
}