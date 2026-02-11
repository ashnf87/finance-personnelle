package store;

import model.Budget;
import model.User;

import java.util.HashMap;
import java.util.Map;

public class BudgetStore {

    private static final Map<String, Budget> budgets = new HashMap<>();

    public static void setBudget(User user, double amount) {
        budgets.put(user.getEmail(), new Budget(user.getEmail(), amount));
    }

    public static Budget getBudget(User user) {
        return budgets.get(user.getEmail());
    }
}
