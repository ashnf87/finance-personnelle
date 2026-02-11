package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import model.Expense;
import store.ExpenseStore;
import session.Session;
import service.StatsService;

import java.util.List;

public class StatsController {

    @FXML private Label totalLabel;
    @FXML private Label avgLabel;
    @FXML private Label countLabel;
    @FXML private Label maxLabel;
    @FXML private Label categoryLabel;

    @FXML
    public void initialize() {
        var user = Session.getUser();
        List<Expense> list = ExpenseStore.getByUser(user.getEmail());

        double total = StatsService.getTotal(list);
        double avg = StatsService.getAverage(list);
        Expense max = StatsService.getMax(list);
        String cat = StatsService.getTopCategory(list);

        totalLabel.setText("💰 Total dépenses : " + total + " €");
        avgLabel.setText("📊 Moyenne : " + avg + " €");
        countLabel.setText("🧾 Nombre : " + list.size());
        maxLabel.setText("🔥 Dépense max : " + (max!=null?max.getAmount()+" €":"-"));
        categoryLabel.setText("🥇 Catégorie dominante : " + cat);
    }
}
