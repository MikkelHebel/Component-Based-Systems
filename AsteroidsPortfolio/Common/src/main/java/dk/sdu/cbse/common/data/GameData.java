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

    private boolean paused = false;
    private float playerSpeedMultiplier = 1.0f;
    private float enemySpeedMultiplier = 1.0f;
    private float playerShootCooldown = 2.0f;
    private float enemyShootCooldown = 3.0f;
    private int playerMaxHealth = 3;

    private boolean gameOver = false;

    public boolean isGameOver() { return gameOver; }
    public void setGameOver(boolean v) { this.gameOver = v; }

    public boolean isPaused() { return paused; }
    public void setPaused(boolean p) { this.paused = p; }

    public float getPlayerSpeedMultiplier() { return playerSpeedMultiplier; }
    public void setPlayerSpeedMultiplier(float v) { this.playerSpeedMultiplier = v; }

    public float getEnemySpeedMultiplier() { return enemySpeedMultiplier; }
    public void setEnemySpeedMultiplier(float v) { this.enemySpeedMultiplier = v; }

    public float getPlayerShootCooldown() { return playerShootCooldown; }
    public void setPlayerShootCooldown(float v) { this.playerShootCooldown = v; }

    public float getEnemyShootCooldown() { return enemyShootCooldown; }
    public void setEnemyShootCooldown(float v) { this.enemyShootCooldown = v; }

    public int getPlayerMaxHealth() { return playerMaxHealth; }
    public void setPlayerMaxHealth(int v) { this.playerMaxHealth = v; }
}