package com.rt.FinTrack.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.rt.FinTrack.Model.Expense;
import com.rt.FinTrack.Model.Income;
import com.rt.FinTrack.Model.User;

public class FileService {

    // =========================
    // INCOME FILE OPERATIONS
    // =========================

    // Save a new income record to income.txt (Create)
    public static void saveIncome(Income income) {

        try (FileWriter fw = new FileWriter("income.txt", true)) {

            fw.write("Source=" + income.getSource() + "\n");
            fw.write("Amount=" + income.getAmount() + "\n");
            fw.write("Date=" + income.getDate() + "\n");
            fw.write("Description=" + income.getDescription() + "\n");
            fw.write("--------------------\n");

        } catch (IOException e) {
            System.out.println("Error saving income.");
        }
    }

    // Load all income records from income.txt into ArrayList (Read)
    public static void loadIncomes(ArrayList<Income> incomes) {

        try (BufferedReader br = new BufferedReader(new FileReader("income.txt"))) {

            String sourceLine;

            while ((sourceLine = br.readLine()) != null) {

                String amountLine = br.readLine();
                String dateLine = br.readLine();
                String descriptionLine = br.readLine();

                String source = sourceLine.split("=")[1];
                double amount = Double.parseDouble(amountLine.split("=")[1]);
                String date = dateLine.split("=")[1];
                String description = descriptionLine.split("=")[1];

                Income income =
                        new Income(source, amount, date, description);

                incomes.add(income);

                // Skip separator line
                br.readLine();
            }

        } catch (IOException e) {
            System.out.println("Error loading incomes.");
        }
    }

    // Rewrite entire income.txt file
    // Used after update or delete operations
    public static void rewriteIncomeFile(ArrayList<Income> incomes) {

        try (FileWriter fw = new FileWriter("income.txt")) {

            for (Income income : incomes) {

                fw.write("Source=" + income.getSource() + "\n");
                fw.write("Amount=" + income.getAmount() + "\n");
                fw.write("Date=" + income.getDate() + "\n");
                fw.write("Description=" + income.getDescription() + "\n");
                fw.write("--------------------\n");
            }

        } catch (IOException e) {
            System.out.println("Error updating income file.");
        }
    }

    // =========================
    // EXPENSE FILE OPERATIONS
    // =========================

    // Save a new expense record to expense.txt (Create)
    public static void saveExpense(Expense expense) {

        try (FileWriter fw = new FileWriter("expense.txt", true)) {

            fw.write("Category=" + expense.getCategory() + "\n");
            fw.write("Amount=" + expense.getAmount() + "\n");
            fw.write("Date=" + expense.getDate() + "\n");
            fw.write("Description=" + expense.getDescription() + "\n");
            fw.write("--------------------\n");

        } catch (IOException e) {
            System.out.println("Error saving expense.");
        }
    }

    // Load all expense records from expense.txt into ArrayList (Read)
    public static void loadExpenses(ArrayList<Expense> expenses) {

        try (BufferedReader br = new BufferedReader(new FileReader("expense.txt"))) {

            String categoryLine;

            while ((categoryLine = br.readLine()) != null) {

                String amountLine = br.readLine();
                String dateLine = br.readLine();
                String descriptionLine = br.readLine();

                String category = categoryLine.split("=")[1];
                double amount = Double.parseDouble(amountLine.split("=")[1]);
                String date = dateLine.split("=")[1];
                String description = descriptionLine.split("=")[1];

                Expense expense =
                        new Expense(category, amount, date, description);

                expenses.add(expense);

                // Skip separator line
                br.readLine();
            }

        } catch (IOException e) {
            System.out.println("Error loading expenses.");
        }
    }

    // Rewrite entire expense.txt file
    // Used after update or delete operations
    public static void rewriteExpenseFile(ArrayList<Expense> expenses) {

        try (FileWriter fw = new FileWriter("expense.txt")) {

            for (Expense expense : expenses) {

                fw.write("Category=" + expense.getCategory() + "\n");
                fw.write("Amount=" + expense.getAmount() + "\n");
                fw.write("Date=" + expense.getDate() + "\n");
                fw.write("Description=" + expense.getDescription() + "\n");
                fw.write("--------------------\n");
            }

        } catch (IOException e) {
            System.out.println("Error updating expense file.");
        }
    }
     }
	   
    