package org.example;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExpenseService {
    // Remember its single job: handle all business logic (add, delete, update, list, summary).
    private final ExpenseRepository repository = new ExpenseRepository();

    //addExpense method
    public void addExpense(String description, BigDecimal amount) throws IOException {
        List<Expense> expenses = repository.readAll();
        int newId = expenses.stream().mapToInt(Expense::getId).max().orElse(0) + 1;
        Expense expense = new Expense(newId,description,amount,LocalDate.now());
        expenses.add(expense);
        repository.writeAll(expenses);
    }

    // deleteExpense
    public void deleteExpense(int id) throws IOException {
        List<Expense> expenses = repository.readAll();
        if(expenses.stream().anyMatch(expense -> expense.getId() == id)) {
            expenses.removeIf(expense -> expense.getId() == id);
            repository.writeAll(expenses);
            System.out.println("Expense deleted successfully");

        }else  {
            throw new IllegalArgumentException("Expense with id " + id + " not found");
        }
    }

    //updateExpense
    public void updateExpense(int id, String description, BigDecimal amount) throws IOException {
        List<Expense> expenses = repository.readAll();
        Optional<Expense> fond = expenses.stream().filter(expense -> expense.getId() == id).findFirst();
        if(fond.isPresent()) {
            Expense expense = fond.get();
            expense.setDescription(description);
            expense.setAmount(amount);
            repository.writeAll(expenses);
            System.out.println("Expense updated successfully");
        }
        else {
            throw new IllegalArgumentException("Expense with id " + id + " not found");
        }
    }

    //Print the list
    public void listExpenses() throws IOException {
        List<Expense> expenses = repository.readAll();
        System.out.println("ID\tDate\t\tDescription\tAmount");
        for(Expense expense : expenses) {
            System.out.println(expense.getId() + "\t" + expense.getDate() + "\t" + expense.getDescription() + "\t" + expense.getAmount());
        }
    }


    // Get sumary
    public void getSummary() throws IOException {
        List<Expense> expenses = repository.readAll();
        // calculate total
        // print "Total expenses: $X"
        BigDecimal total = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total expenses: " + total);
    }


    //Filter by Month
    public void getSummaryByMonth(int month) throws IOException {
        List<Expense> expenses = repository.readAll();
        BigDecimal total = expenses.stream().filter(
                expense -> expense.getDate().getMonthValue() == month)
                .map(Expense::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total expenses: " + total);
    }

}
