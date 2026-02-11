package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Operation;
import store.DataStore;
import store.SearchStore;

public class SearchController {

    public static void filter(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            SearchStore.filtered.setAll(DataStore.operations);
            return;
        }

        String key = keyword.toLowerCase();

        ObservableList<Operation> result = FXCollections.observableArrayList();

        for (Operation op : DataStore.operations) {
            if (
                op.getDescription().toLowerCase().contains(key) ||
                op.getCategorie().toLowerCase().contains(key) ||
                op.getType().toLowerCase().contains(key) ||
                String.valueOf(op.getMontant()).contains(key) ||
                op.getDate().toString().contains(key)
            ) {
                result.add(op);
            }
        }

        SearchStore.filtered.setAll(result);
    }
}
