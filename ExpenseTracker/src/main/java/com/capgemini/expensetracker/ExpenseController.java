package com.capgemini.expensetracker;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;

        // preload data for testing
        expenseService.addExpense("Food", 11.60, LocalDate.of(2025, 12, 12));
        expenseService.addExpense("Transport", 1.79, LocalDate.of(2025, 12, 12));
        expenseService.addExpense("Transport", 3.79, LocalDate.of(2025, 12, 14));
        expenseService.addExpense("Entertainment", 25.00, LocalDate.of(2025, 12, 13));
    }

    // option 1: add expense
    @PostMapping
    public ResponseEntity<String> addExpense(@RequestBody Expense expense) {
        if (expense.getCategory() == null || expense.getCategory().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Category cannot be empty!");
        }

        if(expense.getAmount() <= 0) {
            return ResponseEntity.badRequest().body("Amount must be positive!");
        }

        if (expense.getDate() == null) {
            return ResponseEntity.badRequest().body("Date cannot be null!");
        }

        // add the expense
        expenseService.addExpense(expense.getCategory(), expense.getAmount(), expense.getDate());
        return ResponseEntity.ok("Successfully added expense.");
    }

    // option 2: view total expenses
    @GetMapping("/total")
    public ResponseEntity<Double> showTotal() {
        return ResponseEntity.ok(expenseService.getTotal());
    }

    // option 3: View total expense by category
    @GetMapping("/category-total")
    public ResponseEntity< Map<String, Double> > showTotalByCategory() {
        return ResponseEntity.ok(expenseService.getTotalByCategory());
    }

    // option 4: View expense trend
    @GetMapping("/trend")
    public ResponseEntity< List<Expense> > showTrends() {
        return ResponseEntity.ok(
            expenseService.getExpenses()
                .stream()
                .sorted(Comparator.comparing(Expense::getDate))
                .toList()
        );
    }
    // option 5: View highest and lowest spend category
    @GetMapping("/extremes")
    public ResponseEntity<CategoryExtreme> showHighestLowestCategory() {
        return expenseService.getCategoryExtremes()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }
    // option 6: Exit




    // scanner for user inputs, ExpenseTracker to add Expense
    // Uses simple validity checks

//    // displays total amount
//    public static void showTotal(ExpenseService expenseService) {
//        double total = expenseService.getTotal();
//        System.out.println("Total expenses: " + String.format("%.2f", total));
//    }
//
//    // displays totals grouped by category
//    public static void showTotalByCategory(ExpenseService expenseService) {
//        Map<String, Double> totals = expenseService.getTotalByCategory();
//
//        if (totals.isEmpty()) {
//            System.out.println("No expenses recorded yet.");
//            return;
//        }
//        System.out.println("=== Total Expenses by Category ===");
//        for (Map.Entry<String, Double> entry : totals.entrySet()) {
//            String category = entry.getKey();
//            double amount = entry.getValue();
//            System.out.printf("%-15s : %.2f%n", category, amount);
//        }
//    }
//
//    // displays all expenses sorted by date, oldest to newest
//    public static void showTrends(ExpenseService expenseService) {
//        // sort by date
//        List<Expense> expenses = expenseService.getExpenses()
//                .stream()
//                .sorted(Comparator.comparing(Expense::getDate))
//                .collect(Collectors.toList());
//
//        // output
//        if (expenses.isEmpty()) {
//            System.out.println("No expenses recorded yet.");
//            return;
//        }
//
//        System.out.printf("%-12s | %-15s | %10s%n", "Date", "Category", "Amount");
//        System.out.println("-------------------------------------------");
//        for (Expense expense : expenses) {
//            System.out.printf("%-12s | %-15s | %10.2f%n",
//                    expense.getDate(),
//                    expense.getCategory(),
//                    expense.getAmount());
//        }
//    }
//
//    // displays category with highest and lowest total expense amounts
//    public static void showHighestLowestCategory(ExpenseService expenseService) {
//        Optional<CategoryExtreme> categoryExtremeOpt = expenseService.getCategoryExtremes();
//        if (!categoryExtremeOpt.isPresent()) {
//            System.out.println("No expenses recorded yet.");
//            return;
//        }
//        CategoryExtreme categoryExtreme = categoryExtremeOpt.get();
//        System.out.println("Category with highest expense:");
//        System.out.printf("%-15s : %.2f%n", categoryExtreme.getHighestCategory(), categoryExtreme.getHighestAmount());
//        System.out.println("Category with lowest expense:");
//        System.out.printf("%-15s : %.2f%n", categoryExtreme.getLowestCategory(), categoryExtreme.getLowestAmount());
//    }
}
