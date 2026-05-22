package dk.sdu.cbse.common.data;

public class GameKeys {
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int UP = 2;
    public static final int DOWN = 3;
    public static final int SPACE = 4;
    public static final int CHEAT_MENU = 5;

    private static final int NUM_KEYS = 6;
    private boolean[] keys = new boolean[NUM_KEYS];
    private boolean[] prevKeys = new boolean[NUM_KEYS];

    public boolean isDown(int key) { return keys[key]; }
    public boolean isPressed(int key) { return keys[key] && !prevKeys[key]; }

    public void setKey(int key, boolean pressed) { keys[key] = pressed; }

    public void update() { prevKeys = keys.clone(); }
}