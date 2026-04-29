module Player {
    requires Common;
    requires CommonBullet;
    uses dk.sdu.cbse.commonbullet.BulletSPI;
    provides dk.sdu.cbse.common.services.IGamePluginService with dk.sdu.cbse.player.PlayerPlugin;
    provides dk.sdu.cbse.common.services.IEntityProcessingService with dk.sdu.cbse.player.PlayerControlSystem;
}