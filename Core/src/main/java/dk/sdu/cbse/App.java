package dk.sdu.cbse;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    
    @Override
    public void start(Stage primaryStage) throws Exception {
        Game game = new Game();
        game.start(primaryStage);
        game.render();
    }

    public static void main(String[] args) {
        launch(args);
    }
}