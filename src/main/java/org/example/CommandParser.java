package org.example;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public class CommandParser {

    private final ExpenseService expenseService = new ExpenseService();

    public void parse(String[] args) throws IOException {
        String command = args[0];
        switch(command) {
            case "add":
                // find --description and --amount from args
                // call service.addExpense()
                String description = "";
                BigDecimal amount = BigDecimal.ZERO;
                for(int i = 1; i < args.length; i++) {
                    if(args[i].equals("--description")) {
                        description = args[i + 1];
                    }
                    if(args[i].equals("--amount")) {
                        amount = new BigDecimal(args[++i]);
                    }
                }

                expenseService.addExpense(description, amount);
                break;
            case "delete":
                    int id = 0;
                    for(int i = 1; i < args.length; i++) {
                        if(args[i].equals("--id")) {
                            id = Integer.parseInt(args[i + 1]);
                        }
                    }
                    expenseService.deleteExpense(id);

                break;
            case "list":
                expenseService.listExpenses();
                break;
            case "summary":

                if(args.length == 3){
                    int month = Integer.parseInt(args[2]);
                    expenseService.getSummaryByMonth(month);
                }else {
                    expenseService.getSummary();
                }
                break;
            case "update":
                int updateId = 0;
                String descriptionUpdated = "";
                BigDecimal amountUpdated = BigDecimal.ZERO;

                for(int i = 1; i < args.length; i++) {
                    if(args[i].equals("--description")) {
                        descriptionUpdated = args[i + 1];
                    }
                    if(args[i].equals("--amount")) {
                        amountUpdated = new BigDecimal(args[++i]);
                    }if(args[i].equals("--id")) {
                        updateId = Integer.parseInt(args[i + 1]);
                    }
                }
                expenseService.updateExpense(updateId, descriptionUpdated, amountUpdated);
                break;

            default:
                throw new IllegalStateException("Unexpected value: " + command);
        }
    }
}
