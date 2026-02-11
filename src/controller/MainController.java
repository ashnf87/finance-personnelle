package controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

public class MainController {

	@FXML
	private StackPane contentPane;

	@FXML
	public void initialize() {
	    Navigation.init(contentPane);
	    Navigation.go("/view/DashboardView.fxml");
	}

	@FXML
	private void showDashboard() {
		Navigation.go("/view/DashboardView.fxml");
	}

	@FXML
	private void showAjoutDepense() {
		Navigation.go("/view/AjoutDepenseView.fxml");
	}

	@FXML
	private void showHistorique() {
		Navigation.go("/view/HistoriqueView.fxml");
	}

	@FXML
	private void showBudget() {
		Navigation.go("/view/BudgetView.fxml");
	}

	@FXML
	private void showLogin() {
		Navigation.go("/view/LoginView.fxml");
	}

	@FXML
	private void showProfil() {
		loadView("/view/ProfilView.fxml");
	}

	@FXML
	private void showRecherche() {
		loadView("/view/RechercheView.fxml");
	}

	@FXML
	private void backToDashboard() {
		showDashboard();
	}

	@FXML
	private void backToAjout() {
		showAjoutDepense();
	}

	private void loadView(String fxmlPath) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));

			if (loader.getLocation() == null) {
				System.err.println("FXML introuvable : " + fxmlPath);
				return;
			}

			Node view = loader.load();
			contentPane.getChildren().setAll(view);

		} catch (IOException e) {
			System.err.println("Erreur chargement vue : " + fxmlPath);
			e.printStackTrace();
		}
	}
}
