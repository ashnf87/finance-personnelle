package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.User;
import store.UserStore;
import store.Session;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    public void login() {

        String email = emailField.getText();
        String pass = passwordField.getText();

        if (email.isEmpty() || pass.isEmpty()) {
            errorLabel.setText("Tous les champs sont obligatoires");
            return;
        }

        User user = UserStore.findByEmail(email);

        if (user == null) {
            errorLabel.setText("Compte inexistant");
            return;
        }

        if (!user.getPassword().equals(pass)) {
            errorLabel.setText("Mot de passe incorrect");
            return;
        }

        Session.login(user);

        Navigation.go("/resources/view/DashboardView.fxml");
    }
}
