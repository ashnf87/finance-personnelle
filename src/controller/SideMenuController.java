package controller;

import javafx.fxml.FXML;

public class SideMenuController {

    @FXML
    private void goDashboard() {
        Navigation.go("/view/DashboardView.fxml");
    }

    @FXML
    private void goAjout() {
        Navigation.go("/view/AjoutDepenseView.fxml");
    }

    @FXML
    private void goHistorique() {
        Navigation.go("/view/HistoriqueView.fxml");
    }
    @FXML
    private void goBudget() {
        Navigation.go("/view/BudgetView.fxml");
    }
    @FXML
    public void goToHistorique() {
        Navigation.go("/resources/view/HistoriqueView.fxml");
    }
    @FXML
    public void goToStats() {
        Navigation.go("/resources/view/StatsView.fxml");
    }
}
