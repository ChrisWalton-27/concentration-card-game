/*
Christopher Walton
Doctor Kelvin Bryant
COMP 167.001

This class launches the JavaFX application, using
Application, Stage, and GamePane to create the window for the card game.
*/
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        GamePane gamePane = new GamePane();

        Scene scene = new Scene(gamePane);
        primaryStage.setTitle("Memory Match Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
