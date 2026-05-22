package com.example.budgetbuddy;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class DashboardController {

    @FXML
    private Label balanceLabel;

    @FXML
    private Label incomeDisplayLabel;

    @FXML
    private Label expenseDisplayLabel;

    @FXML
    private Label goalDisplayLabel;

    @FXML
    private TextField incomeField;

    @FXML
    private TextField expenseField;

    @FXML
    private TextField expenseTypeField;

    @FXML
    private TextField goalField;

    @FXML
    private TextArea summaryArea;

    private double balance = 0;

    private double totalIncome = 0;

    private double totalExpenses = 0;

    private double goal = 0;

    private StringBuilder summary = new StringBuilder();

    // ADD INCOME
    @FXML
    public void addIncome() {

        try {

            double income = Double.parseDouble(
                    incomeField.getText()
            );

            // ADD TO TOTAL
            totalIncome += income;

            // ADD TO BALANCE
            balance += income;

            // UPDATE LABEL
            incomeDisplayLabel.setText(
                    "Total Income: ₱" + totalIncome
            );

            updateBalance();

            // SUMMARY
            summary.append("Income Added: ₱")
                    .append(income)
                    .append("\n");

            summary.append("Total Income: ₱")
                    .append(totalIncome)
                    .append("\n\n");

            summaryArea.setText(
                    summary.toString()
            );

            incomeField.clear();

        } catch (Exception e) {

            showError();
        }
    }

    // ADD EXPENSE
    @FXML
    public void addExpense() {

        try {

            String expenseType =
                    expenseTypeField.getText();

            double expense =
                    Double.parseDouble(
                            expenseField.getText()
                    );

            // SAVINGS
            if (expenseType.equalsIgnoreCase("Savings")) {

                // DEDUCT FROM BALANCE
                balance -= expense;

                // DEDUCT FROM GOAL
                goal -= expense;

                // PREVENT NEGATIVE GOAL
                if (goal < 0) {
                    goal = 0;
                }

                // UPDATE GOAL LABEL
                goalDisplayLabel.setText(
                        "Goal: ₱" + goal
                );

                // SUMMARY
                summary.append("Savings Added: ₱")
                        .append(expense)
                        .append("\n");

                summary.append("Remaining Goal: ₱")
                        .append(goal)
                        .append("\n");

                summary.append("Balance After Saving: ₱")
                        .append(balance)
                        .append("\n\n");

            } else {

                // NORMAL EXPENSE
                totalExpenses += expense;

                // DEDUCT FROM BALANCE
                balance -= expense;

                // UPDATE LABEL
                expenseDisplayLabel.setText(
                        "Total Expenses: ₱" + totalExpenses
                );

                // SUMMARY
                summary.append("Expense Type: ")
                        .append(expenseType)
                        .append("\n");

                summary.append("Expense Amount: ₱")
                        .append(expense)
                        .append("\n");

                summary.append("Total Expenses: ₱")
                        .append(totalExpenses)
                        .append("\n\n");
            }

            updateBalance();

            summaryArea.setText(
                    summary.toString()
            );

            expenseField.clear();
            expenseTypeField.clear();

        } catch (Exception e) {

            showError();
        }
    }

    // SET GOAL
    @FXML
    public void setGoal() {

        try {

            double newGoal =
                    Double.parseDouble(
                            goalField.getText()
                    );

            // ADD TO EXISTING GOAL
            goal += newGoal;

            // UPDATE LABEL
            goalDisplayLabel.setText(
                    "Goal: ₱" + goal
            );

            // SUMMARY
            summary.append("Savings Goal Added: ₱")
                    .append(newGoal)
                    .append("\n");

            summary.append("Total Goal: ₱")
                    .append(goal)
                    .append("\n\n");

            summaryArea.setText(
                    summary.toString()
            );

            goalField.clear();

        } catch (Exception e) {

            showError();
        }
    }

    // UPDATE BALANCE
    private void updateBalance() {

        balanceLabel.setText(
                "₱" + balance
        );
    }

    // ERROR ALERT
    private void showError() {

        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setHeaderText(null);

        alert.setContentText(
                "Please enter valid numbers."
        );

        alert.show();
    }
}