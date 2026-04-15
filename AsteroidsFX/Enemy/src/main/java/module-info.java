module Enemy {
    requires Common;
    requires CommonBullet;
    uses dk.sdu.cbse.commonbullet.BulletSPI;
    provides dk.sdu.cbse.common.services.IGamePluginService with dk.sdu.cbse.enemy.EnemyPlugin;
    provides dk.sdu.cbse.common.services.IEntityProcessingService with dk.sdu.cbse.enemy.EnemyControlSystem;
}