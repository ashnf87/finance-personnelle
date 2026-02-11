package controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class TopBarController {

    @FXML
    private TextField searchField;

    @FXML
    public void initialize() {
        searchField.textProperty().addListener((obs, oldV, newV) -> {
            SearchController.filter(newV);
        });
    }

    @FXML
    private void openProfile() {
        Navigation.go("/view/ProfileView.fxml");
    }
}
