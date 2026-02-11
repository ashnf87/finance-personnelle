package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import store.UserStore;

public class ProfileController {

    @FXML
    private Label usernameLabel;

    @FXML
    public void initialize() {
        if (UserStore.currentUser != null) {
            usernameLabel.setText("Utilisateur : " + UserStore.currentUser.getUsername());
        }
    }

    @FXML
    private void logout() {
        UserStore.currentUser = null;
        Navigation.go("/view/LoginView.fxml");
    }
}
