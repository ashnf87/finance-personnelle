package store;

import model.Expense;
import model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ExpenseStore {

    private static final List<Expense> expenses = new ArrayList<>();

    public static void add(Expense expense) {
        expenses.add(expense);
    }

    public static List<Expense> getByUser(User user) {
        return expenses.stream()
                .filter(e -> e.getUserId().equals(user.getId()))
                .toList();
    }

    public static List<Expense> getAll() {
        return expenses;
    }
    public static double getTotal(String userEmail) {
        double total = 0;
        for (Expense e : expenses) {
            if (e.getUserEmail().equals(userEmail)) {
                total += e.getAmount();
            }
        }
        return total;
    }
}
