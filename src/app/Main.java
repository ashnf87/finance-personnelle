package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/resources/view/RootLayout.fxml")
        );

        Scene scene = new Scene(loader.load(), 900, 600);

        stage.setTitle("Finance Personnelle");
        stage.setScene(scene);
        stage.show();

        navigation.Navigation.go("/resources/view/WelcomeView.fxml");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
