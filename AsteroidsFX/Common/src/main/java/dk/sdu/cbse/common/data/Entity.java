package dk.sdu.cbse.common.data;

import java.util.UUID;

public class Entity {
    private final UUID id = UUID.randomUUID();
    private double x;
    private double y;
    private double rotation;
    private double radius;
    private double[] polygonCoordinates;
    private EntityType type;
    private int health = 1;

    public UUID getID() { return id; }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    public double getRotation() { return rotation; }
    public void setRotation(double rotation) { this.rotation = rotation; }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    public double[] getPolygonCoordinates() { return polygonCoordinates; }
    public void setPolygonCoordinates(double... coordinates) { this.polygonCoordinates = coordinates; }

    public EntityType getType() { return type; }
    public void setType(EntityType type) { this.type = type; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }
}