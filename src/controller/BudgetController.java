package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.User;
import store.BudgetStore;
import store.Session;

public class BudgetController {

    @FXML
    private TextField budgetField;

    @FXML
    private Label statusLabel;

    @FXML
    public void saveBudget() {
        try {
            double amount = Double.parseDouble(budgetField.getText());

            User user = Session.getUser();

            BudgetStore.setBudget(user, amount);

            statusLabel.setText("✅ Budget enregistré : " + amount + " €");
            statusLabel.setStyle("-fx-text-fill:green;");

        } catch (Exception e) {
            statusLabel.setText("❌ Montant invalide");
            statusLabel.setStyle("-fx-text-fill:red;");
        }
    }
}
