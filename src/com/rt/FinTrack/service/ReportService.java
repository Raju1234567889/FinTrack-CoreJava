package com.rt.FinTrack.service;

import java.util.ArrayList;

import com.rt.FinTrack.Model.Expense;
import com.rt.FinTrack.Model.Income;

public class ReportService {
	// =========================
    // REPORT METHODS
    // =========================

    // Calculate total income from all income records
    public static double getTotalIncome(ArrayList<Income> incomes) {

        double totalIncome = 0.0;

        for (Income income : incomes) {
            totalIncome += income.getAmount();
        }

        return totalIncome;
    }

    // Calculate total expense from all expense records
    public static double getTotalExpense(ArrayList<Expense> expenses) {

        double totalExpense = 0.0;

        for (Expense expense : expenses) {
            totalExpense += expense.getAmount();
        }

        return totalExpense;
    }

}
