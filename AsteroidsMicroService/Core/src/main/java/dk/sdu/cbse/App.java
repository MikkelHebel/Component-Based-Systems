package dk.sdu.cbse;

import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(GameConfig.class);
        ctx.registerShutdownHook();
        Game game = ctx.getBean(Game.class);
        game.start(primaryStage);
        game.render();
    }

    public static void main(String[] args) {
        launch(args);
    }
}