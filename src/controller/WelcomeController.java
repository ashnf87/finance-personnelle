package controller;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class WelcomeController {

    @FXML
    private ImageView logoImage;

    @FXML
    public void initialize() {
        Image img = new Image(
                getClass().getResourceAsStream("/resources/assets/logo.png")
        );
        logoImage.setImage(img);
    }
    public void goToLogin() {
        Navigation.go("/resources/view/LoginView.fxml");
    }

    public void goToRegister() {
        Navigation.go("/resources/view/RegisterView.fxml");
    }
}
