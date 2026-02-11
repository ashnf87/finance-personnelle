package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.User;
import store.UserStore;

public class RegisterController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmField;
    @FXML private Label errorLabel;

    @FXML
    public void register() {

        String name = nameField.getText();
        String email = emailField.getText();
        String pass = passwordField.getText();
        String confirm = confirmField.getText();

        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            errorLabel.setText("Tous les champs sont obligatoires");
            return;
        }

        if (!pass.equals(confirm)) {
            errorLabel.setText("Les mots de passe ne correspondent pas");
            return;
        }

        if (UserStore.findByEmail(email) != null) {
            errorLabel.setText("Email déjà utilisé");
            return;
        }

        User user = new User(name, email, pass);
        UserStore.add(user);

        Navigation.go("/resources/view/LoginView.fxml");
    }
}
