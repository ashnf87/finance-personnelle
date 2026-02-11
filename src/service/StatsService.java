package store;

import model.Expense;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatsService {

    public static double getTotal(List<Expense> list) {
        return list.stream().mapToDouble(Expense::getAmount).sum();
    }

    public static double getAverage(List<Expense> list) {
        if (list.isEmpty()) return 0;
        return getTotal(list) / list.size();
    }

    public static Expense getMax(List<Expense> list) {
        return list.stream().max((a,b)->Double.compare(a.getAmount(), b.getAmount())).orElse(null);
    }

    public static String getTopCategory(List<Expense> list) {
        Map<String, Integer> map = new HashMap<>();

        for (Expense e : list) {
            map.put(e.getCategory(), map.getOrDefault(e.getCategory(), 0) + 1);
        }

        return map.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Aucune");
    }
}
