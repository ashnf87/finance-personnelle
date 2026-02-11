package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Expense;
import model.User;
import store.ExpenseStore;
import store.Session;

import java.time.LocalDate;
import java.util.List;

public class HistoriqueController {

    @FXML private TableView<Expense> table;
    @FXML private TableColumn<Expense, String> titleCol;
    @FXML private TableColumn<Expense, Double> amountCol;
    @FXML private TableColumn<Expense, String> categoryCol;
    @FXML private TableColumn<Expense, LocalDate> dateCol;

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
        amountCol.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getAmount()));
        categoryCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCategory()));
        dateCol.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getDate()));

        loadData();
    }

    private void loadData() {
        User user = Session.getUser();
        List<Expense> list = ExpenseStore.getByUser(user);
        ObservableList<Expense> data = FXCollections.observableArrayList(list);
        table.setItems(data);
    }

    @FXML
    public void back() {
        Navigation.go("/resources/view/DashboardView.fxml");
    }
    
    @FXML
    public void goToHistorique() {
        Navigation.go("/resources/view/HistoriqueView.fxml");
    }

}
