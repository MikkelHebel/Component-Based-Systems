package dk.sdu.cbse.bullet;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.commonbullet.BulletSPI;

public class BulletSPIImpl implements BulletSPI {
    
    @Override
    public Entity createBullet(Entity shooter, GameData gameData) {
        Bullet bullet = new Bullet();
        bullet.setPolygonCoordinates(-2, -2, 2, -2, 2, 2, -2, 2);
        bullet.setRadius(3);
        bullet.setRotation(shooter.getRotation());
        bullet.setType(shooter.getType() == EntityType.ENEMY ? EntityType.ENEMY_BULLET : EntityType.PLAYER_BULLET);

        double radians = Math.toRadians(shooter.getRotation());
        bullet.setX(shooter.getX() + Math.cos(radians) * (shooter.getRadius() + 5));
        bullet.setY(shooter.getY() + Math.sin(radians) * (shooter.getRadius() + 5));
        return bullet;
    }
}