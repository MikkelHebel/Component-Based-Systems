package dk.sdu.cbse.cheatmenu;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.GameKeys;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IEntityProcessingService;
import dk.sdu.cbse.common.services.IGamePluginService;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.Spinner;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CheatMenuPlugin implements IGamePluginService, IEntityProcessingService {

    private boolean menuOpen = false;

    @Override
    public void start(GameData gameData, World world) {}

    @Override
    public void stop(GameData gameData, World world) {}

    @Override
    public void process(GameData gameData, World world) {
        if (!menuOpen && gameData.getKeys().isPressed(GameKeys.CHEAT_MENU)) {
            menuOpen = true;
            gameData.setPaused(true);
            Platform.runLater(() -> {
                showMenu(gameData);
                gameData.setPaused(false);
                menuOpen = false;
            });
        }
    }

    private void showMenu(GameData gd) {
        Stage stage = new Stage();
        stage.setTitle("Cheat Menu");

        Slider playerSpeed = slider(0.5, 3.0, gd.getPlayerSpeedMultiplier(), 0.5);
        Slider enemySpeed = slider(0.5, 3.0, gd.getEnemySpeedMultiplier(), 0.5);
        Slider shootCooldown = slider(0.5, 10.0, gd.getPlayerShootCooldown(), 0.5);
        Spinner<Integer> lives = new Spinner<>(1, 10, gd.getPlayerMaxHealth());
        lives.setEditable(true);

        Button apply = new Button("Apply & Resume");
        apply.setOnAction(e -> {
            gd.setPlayerSpeedMultiplier((float) playerSpeed.getValue());
            gd.setEnemySpeedMultiplier((float) enemySpeed.getValue());
            gd.setPlayerShootCooldown((float) shootCooldown.getValue());
            gd.setPlayerMaxHealth(lives.getValue());
            stage.close();
        });

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(15));
        grid.addRow(0, new Label("Player Speed:"), playerSpeed);
        grid.addRow(1, new Label("Enemy Speed:"), enemySpeed);
        grid.addRow(2, new Label("Player Shoot Cooldown (s):"), shootCooldown);
        grid.addRow(3, new Label("Player Lives:"), lives);

        VBox root = new VBox(12, grid, apply);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.showAndWait();
    }

    private Slider slider(double min, double max, double value, double tickUnit) {
        Slider s = new Slider(min, max, value);
        s.setShowTickLabels(true);
        s.setShowTickMarks(true);
        s.setMajorTickUnit(tickUnit);
        s.setPrefWidth(200);
        return s;
    }
}
