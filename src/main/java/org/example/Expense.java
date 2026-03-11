package org.example;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {
    private int id;
    private String description;
    private BigDecimal amount;
    private LocalDate date;

    // Constracors
    public Expense() {}
    public Expense(int id, String description, BigDecimal amount, LocalDate date) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    // Getters
    public int getId() {
        return id;
    }
    public String getDescription() {
        return description;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public LocalDate getDate() {
        return date;
    }


    //Setters
    public void setDescription(String description) {

        this.description = description;
    }
    public void setAmount(BigDecimal amount) {

        this.amount = amount;
    }

}
