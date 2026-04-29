package dk.sdu.cbse.common.data;

public class GameData {
    private int displayWidth = 800;
    private int displayHeight = 800;
    private final GameKeys keys = new GameKeys();
    private float delta;

    public int getDisplayWidth() { return displayWidth; }
    public void setDisplayWidth(int width) { this.displayWidth = width; }

    public int getDisplayHeight() { return displayHeight; }
    public void setDisplayHeight(int height) { this.displayHeight = height; }

    public GameKeys getKeys() { return keys; }

    public float getDelta() { return delta; }
    public void setDelta(float delta) { this.delta = delta; }

    private int score;

    public int getScore() { return score; }
    public void addScore(int points) { this.score += points; }
}