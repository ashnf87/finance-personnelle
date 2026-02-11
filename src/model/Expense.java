package model;

import java.time.LocalDate;

public class Expense {

	private String userId;
    private String userEmail;
    private String title;
    private double amount;
    private String category;
    private LocalDate date;

    public Expense(String userEmail, String title, double amount, String category, LocalDate date) {
        this.userEmail = userEmail;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

}
