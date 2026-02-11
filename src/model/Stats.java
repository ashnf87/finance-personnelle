package model;

public class Stats {

    private double total;
    private int count;
    private double average;
    private double budget;
    private double remaining;

    public Stats(double total, int count, double average, double budget, double remaining) {
        this.total = total;
        this.count = count;
        this.average = average;
        this.budget = budget;
        this.remaining = remaining;
    }

    public double getTotal() { return total; }
    public int getCount() { return count; }
    public double getAverage() { return average; }
    public double getBudget() { return budget; }
    public double getRemaining() { return remaining; }
}
