package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Expense;
import model.User;
import store.ExpenseStore;
import store.Session;

import java.time.LocalDate;

public class AjoutDepenseController {

    @FXML private TextField titleField;
    @FXML private TextField amountField;
    @FXML private ComboBox<String> categoryBox;
    @FXML private DatePicker datePicker;

    @FXML
    public void initialize() {
        categoryBox.getItems().addAll(
                "Alimentation",
                "Transport",
                "Logement",
                "Santé",
                "Loisirs",
                "Autres"
        );
        datePicker.setValue(LocalDate.now());
    }

    @FXML
    public void saveExpense() {
        try {
            String title = titleField.getText();
            double amount = Double.parseDouble(amountField.getText());
            String category = categoryBox.getValue();
            LocalDate date = datePicker.getValue();

            if (title.isEmpty() || category == null || date == null) {
                showAlert("Tous les champs sont obligatoires");
                return;
            }

            User user = Session.getUser();

            Expense expense = new Expense(
                    user.getEmail(),
                    title,
                    amount,
                    category,
                    date
            );

            ExpenseStore.add(expense);

            System.out.println("💸 Dépense ajoutée pour " + user.getEmail());

            Navigation.go("/resources/view/DashboardView.fxml");

        } catch (NumberFormatException e) {
            showAlert("Montant invalide");
        }
    }

    @FXML
    public void back() {
        Navigation.go("/resources/view/DashboardView.fxml");
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
