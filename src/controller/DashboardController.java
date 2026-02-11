package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import store.BudgetStore;
import store.ExpenseStore;
import session.Session;
import model.User;
import navigation.Navigation;

public class DashboardController {

    @FXML private Label welcomeLabel;
    @FXML private Label totalDepenseLabel;
    @FXML private Label budgetLabel;
    @FXML private Label alertLabel;


    @FXML
    public void initialize() {
        refreshBudget();
    }

    public void refreshBudget() {

        User user = Session.getUser();
        var budget = BudgetStore.getBudget(user);

        double total = ExpenseStore.getTotal(user.getEmail());

        totalDepenseLabel.setText("Dépenses : " + total + " €");

        if (budget != null) {
            double limit = budget.getMonthlyBudget();

            budgetLabel.setText("Budget : " + limit + " €");

            if (total > limit) {
                alertLabel.setText("⚠ Budget dépassé !");
                alertLabel.setStyle("-fx-text-fill:red; -fx-font-weight:bold;");
            } else {
                alertLabel.setText("✅ Budget OK");
                alertLabel.setStyle("-fx-text-fill:green;");
            }
        } else {
            budgetLabel.setText("Budget : non défini");
            alertLabel.setText("");
        }
    }

    @FXML
    public void showAjout() {
        Navigation.go("/resources/view/AjoutDepenseView.fxml");
    }
    
    @FXML
    public void showStats() {
    	Navigation.go("/resources/view/StatsView.fxml");
    }

    @FXML
    public void logout() {
        Session.logout();
        Navigation.go("/resources/view/WelcomeView.fxml");
    }
    @FXML
    public void goToHistorique() {
        Navigation.go("/resources/view/HistoriqueView.fxml");
    }
    @FXML
    public void goToBudget() {
        Navigation.go("/resources/view/BudgetView.fxml");
    }
}
