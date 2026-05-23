package dk.sdu.cbse;

import dk.sdu.cbse.common.data.Entity;
import dk.sdu.cbse.common.data.EntityType;
import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.GameKeys;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;
import dk.sdu.cbse.common.services.IGamePluginService;
import dk.sdu.cbse.common.services.IPostEntityProcessingService;
import dk.sdu.cbse.common.services.MapService;
import dk.sdu.cbse.common.util.ServiceLocator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Game {
    private final GameData gameData = new GameData();
    private final World world = new World();
    private final Map<Entity, Polygon> polygons = new ConcurrentHashMap<>();
    private final Pane gameWindow = new Pane();
    private final List<IGamePluginService> plugins;
    private final List<IEntityProcessingService> processors;
    private final List<IPostEntityProcessingService> postProcessors;

    private final Text scoreText = new Text("Score: 0");
    private final Text livesText = new Text("Lives: 3");
    private final Text gameOverText = new Text("Game Over");

    public Game(List<IGamePluginService> plugins,
                List<IEntityProcessingService> processors,
                List<IPostEntityProcessingService> postProcessors) {
        this.plugins = plugins;
        this.processors = processors;
        this.postProcessors = postProcessors;
    }

    public void start(Stage window) {
        gameWindow.setPrefSize(gameData.getDisplayWidth(), gameData.getDisplayHeight());

        ServiceLocator.INSTANCE.locateAll(MapService.class).stream().findFirst().ifPresent(ms -> {
            String url = ms.getMap();
            if (url != null) {
                ImageView bg = new ImageView(new Image(url));
                bg.setFitWidth(gameData.getDisplayWidth());
                bg.setFitHeight(gameData.getDisplayHeight());
                gameWindow.getChildren().add(bg);
            }
        });

        if (gameWindow.getChildren().isEmpty()) {
            gameWindow.setStyle("-fx-background-color: black;");
        }

        scoreText.setFont(Font.font("Arial", 18));
        scoreText.setFill(javafx.scene.paint.Color.WHITE);
        scoreText.setX(10);
        scoreText.setY(22);
        gameWindow.getChildren().add(scoreText);

        livesText.setFont(Font.font("Arial", 18));
        livesText.setFill(javafx.scene.paint.Color.WHITE);
        livesText.setX(10);
        livesText.setY(44);
        gameWindow.getChildren().add(livesText);

        gameOverText.setFont(Font.font("Arial", javafx.scene.text.FontWeight.BOLD, 72));
        gameOverText.setFill(javafx.scene.paint.Color.RED);
        gameOverText.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        gameOverText.setWrappingWidth(gameData.getDisplayWidth());
        gameOverText.setY(gameData.getDisplayHeight() / 2.0);
        gameOverText.setVisible(false);
        gameWindow.getChildren().add(gameOverText);

        Scene scene = new Scene(gameWindow);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.LEFT)   gameData.getKeys().setKey(GameKeys.LEFT, true);
            if (e.getCode() == KeyCode.RIGHT)  gameData.getKeys().setKey(GameKeys.RIGHT, true);
            if (e.getCode() == KeyCode.UP)     gameData.getKeys().setKey(GameKeys.UP, true);
            if (e.getCode() == KeyCode.DOWN)   gameData.getKeys().setKey(GameKeys.DOWN, true);
            if (e.getCode() == KeyCode.SPACE)  gameData.getKeys().setKey(GameKeys.SPACE, true);
            if (e.getCode() == KeyCode.ESCAPE) gameData.getKeys().setKey(GameKeys.CHEAT_MENU, true);
        });
        scene.setOnKeyReleased(e -> {
            if (e.getCode() == KeyCode.LEFT)   gameData.getKeys().setKey(GameKeys.LEFT, false);
            if (e.getCode() == KeyCode.RIGHT)  gameData.getKeys().setKey(GameKeys.RIGHT, false);
            if (e.getCode() == KeyCode.UP)     gameData.getKeys().setKey(GameKeys.UP, false);
            if (e.getCode() == KeyCode.DOWN)   gameData.getKeys().setKey(GameKeys.DOWN, false);
            if (e.getCode() == KeyCode.SPACE)  gameData.getKeys().setKey(GameKeys.SPACE, false);
            if (e.getCode() == KeyCode.ESCAPE) gameData.getKeys().setKey(GameKeys.CHEAT_MENU, false);
        });

        for (IGamePluginService plugin : plugins) {
            plugin.start(gameData, world);
        }
        for (Entity entity : world.getEntities()) {
            Polygon polygon = new Polygon(entity.getPolygonCoordinates());
            polygon.setStroke(entity.getType() == EntityType.ENEMY ? javafx.scene.paint.Color.RED : javafx.scene.paint.Color.WHITE);
            polygon.setFill(javafx.scene.paint.Color.TRANSPARENT);
            polygons.put(entity, polygon);
            gameWindow.getChildren().add(polygon);
        }

        window.setScene(scene);
        window.setTitle("Asteroids");
        window.show();
    }

    public void render() {
        new AnimationTimer() {
            private long lastTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime == 0) { lastTime = now; return; }
                gameData.setDelta((now - lastTime) / 1_000_000_000f);
                lastTime = now;
                update();
                draw();
                gameData.getKeys().update();
            }
        }.start();
    }

    private void update() {
        if (gameData.isPaused() || gameData.isGameOver()) return;
        for (IEntityProcessingService s : processors) {
            s.process(gameData, world);
        }
        for (IPostEntityProcessingService s : postProcessors) {
            s.process(gameData, world);
        }
    }

    private void draw() {
        for (Entity entity : polygons.keySet()) {
            if (!world.getEntities().contains(entity)) {
                Polygon p = polygons.remove(entity);
                if (p != null) gameWindow.getChildren().remove(p);
            }
        }
        for (Entity entity : world.getEntities()) {
            Polygon polygon = polygons.get(entity);
            if (polygon == null) {
                polygon = new Polygon(entity.getPolygonCoordinates());
                polygon.setStroke(entity.getType() == EntityType.ENEMY ? javafx.scene.paint.Color.RED : javafx.scene.paint.Color.WHITE);
                polygon.setFill(javafx.scene.paint.Color.TRANSPARENT);
                polygons.put(entity, polygon);
                gameWindow.getChildren().add(polygon);
            }
            polygon.setTranslateX(entity.getX());
            polygon.setTranslateY(entity.getY());
            polygon.setRotate(entity.getRotation());
        }
        scoreText.setText("Score: " + gameData.getScore());
        scoreText.toFront();

        int playerLives = 0;
        for (Entity entity : world.getEntities()) {
            if (entity.getType() == EntityType.PLAYER) {
                playerLives = entity.getHealth();
                break;
            }
        }


        livesText.setText("Lives: " + playerLives);
        livesText.toFront();

        if (gameData.isGameOver()) {
            gameOverText.setVisible(true);
            gameOverText.toFront();
        }
    }
}
