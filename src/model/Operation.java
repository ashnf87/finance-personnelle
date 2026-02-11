package model;

import java.time.LocalDate;

public class Operation {

    private String type;        
    private String categorie; 
    private String description;
    private double montant;
    private LocalDate date;

    public Operation(String type, String categorie, String description, double montant, LocalDate date) {
        this.type = type;
        this.categorie = categorie;
        this.description = description;
        this.montant = montant;
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getDescription() {
        return description;
    }

    public double getMontant() {
        return montant;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
