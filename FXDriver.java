package assignment33;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FXDriver extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        FXMainPane root = new FXMainPane();

        Scene scene = new Scene(root, 600, 350);

        stage.setScene(scene);
        stage.setTitle("Cybersecurity Encryption and Decryption");
        stage.show();
    }
}