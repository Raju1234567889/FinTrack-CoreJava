package com.rt.FinTrack;

import java.util.ArrayList;
import java.util.Scanner;

import com.rt.FinTrack.Model.Expense;
import com.rt.FinTrack.Model.Income;
import com.rt.FinTrack.Model.User;
import com.rt.FinTrack.service.FileService;
import com.rt.FinTrack.service.ReportService;
import com.rt.FinTrack.service.UserService;

public class Main {
	/*
	 * ==========================================
	 * FinTrack - Personal Finance Tracker
	 * ==========================================
	 *
	 * Features:
	 * 1. User Registration
	 * 2. Login / Logout
	 * 3. Add Income
	 * 4. Add Expense
	 * 5. Update/Delete Records
	 * 6. Search Records
	 * 7. Dashboard Summary
	 * 8. Monthly Report
	 * 9. Change Password
	 * 10. Delete Account
	 *
	 * Data is stored using text files.
	 */
	private static void showMenu() {
		System.out.print(
		        "\n===== FinTrack ====="
		      + "\n1. Register User"
		      + "\n2. Add Income"
		      + "\n3. Add Expense"
		      + "\n4. Exit"
		      + "\n5. View All Incomes"
		      + "\n6. View All Expenses"
		      + "\n7. Total Income"
		      + "\n8. Total Expense"
		      + "\n9. Show Balance"
		      + "\n10. Delete Income"
		      + "\n11. Delete Expense"
		      + "\n12. Update Income"
		      + "\n13. Update Expense"
		      + "\n14. Search Income"
		      + "\n15. Search Expense"
		      + "\n16. Dashboard Summary"
		      + "\n17. Monthly Report"
		      + "\n18. Login"
		      + "\n19. Logout"
		      + "\n20. View Profile"
		      + "\n21. Change Password"
		      + "\n22. Delete Account"
		      + "\nEnter your choice: "
		);
	}
	public static void main(String[] args) {
		// Tracks whether a user is currently logged in
		boolean isLoggedIn = false;

		// Stores details of the currently logged-in user
		User currentUser = null;
		try (Scanner sc = new Scanner(System.in);) {
			// Stores all income records loaded from file
			ArrayList<Income> incomes = new ArrayList<>();
			// Load data from text files when application starts
			FileService.loadIncomes(incomes);
			
			// Stores all expense records loaded from file
			ArrayList<Expense> expenses = new ArrayList<>();
			// Load data from text files when application starts
			FileService.loadExpenses(expenses);
			
			// Stores all registered users
			ArrayList<User> users = new ArrayList<>();	
			// Load data from text files when application starts
			UserService.loadUsers(users);
			// Controls application execution
			boolean running = true;
			
			while (running) {
				//Display application menu
				showMenu();
				//validate menu input
				if(!sc.hasNextInt()) {
					System.out.println("Invalid input. Please enter a number from menu.");
					sc.nextLine();
					continue;
			
				}

				int choice = sc.nextInt();
				// Allow only logged-in users
				if(!isLoggedIn && choice != 1 && choice != 4 && choice != 18) {
				    System.out.println("Please login first.");
				    continue;
				}
				// Process selected menu option
				switch(choice) {
				// ==========================================
				// USER MANAGEMENT
				// ==========================================
				case 1: { // Register User
					System.out.print("Enter Name: ");
					String name = sc.next();

					System.out.print("Enter Username: ");
					String username = sc.next();

					System.out.print("Enter Password: ");
					String password = sc.next();

					System.out.print("Enter Email: ");
					String email = sc.next();

					User user = new User(name, username, password, email);
                    users.add(user);
					UserService.saveUser(user);
					System.out.println("User Registered Successfully");
					break;
				}
				// ==========================================
				// INCOME MANAGEMENT
				// ==========================================
				case 2: { // Add Income

					sc.nextLine();

					System.out.print("Enter Source: ");
					String source = sc.nextLine();

					System.out.print("Enter Amount: ");
					double amount = sc.nextDouble();

					System.out.print("Enter Date: ");
					String date = sc.next();

					sc.nextLine();

					System.out.print("Enter Description: ");
					String description = sc.nextLine();

					Income income = new Income(source, amount, date, description);
					incomes.add(income);
					FileService.saveIncome(income);

					System.out.println("Income Added Successfully");
					System.out.println(income);
					break;

					}
				
				// ==========================================
				// EXPENSE MANAGEMENT
				// ==========================================
			
				case 3: { // Add Expense
										sc.nextLine();

					System.out.print("Enter Category: ");
					String category = sc.nextLine();

					System.out.print("Enter Amount: ");
					double amount = sc.nextDouble();

					System.out.print("Enter Date: ");
					String date = sc.next();

					sc.nextLine();

					System.out.print("Enter Description: ");
					String description = sc.nextLine();

					Expense expense = new Expense(category, amount, date, description);
					expenses.add(expense);
					FileService.saveExpense(expense);

					System.out.println("Expense Added Successfully");
					System.out.println(expense);
					break;
				}
				
				case 4: {
					System.out.println("Exiting...");
					running = false;
					break;
				}
				case 5: {
					
					if (incomes.isEmpty()) {
						System.out.println("No incomes found.");
					} else {
						for (Income income : incomes) {
							System.out.println("---------------");
							System.out.println(income);
							System.out.println("---------------");

						}
					}

					break;
				}
				case 6: {
										if (expenses.isEmpty()) {
						System.out.println("no expenses found.");
					} else {
						for (Expense expense : expenses) {

							System.out.println(expense);
						}
					}
					break;
				}
				case 7: {
					
					System.out.println("Total income: " + ReportService.getTotalIncome(incomes));
					break;
				}
				case 8: {
					
					System.out.println("Total Expense: " + ReportService.getTotalExpense(expenses));
					break;
				}
				case 9: {
					

					double totalBalance = ReportService.getTotalIncome(incomes) - ReportService.getTotalExpense(expenses);
					if (!incomes.isEmpty() || !expenses.isEmpty()) {
						System.out.println("Total Balance: " + totalBalance);
					} else {
						System.out.println("No income or expense records found.");
					}
					break;
				}
				case 10: {
					
					if (incomes.isEmpty()) {
						System.out.println("No incomes found");

					} else {
						int recordNumber = 0;
						for (Income income : incomes) {
							System.out.println(++recordNumber + ". " + income.getSource());
						}

						System.out.print("Enter your choice: ");
						int deleteChoice = sc.nextInt();
						if (deleteChoice >= 1 && deleteChoice <= incomes.size()) {
							Income removedIncome = incomes.remove(deleteChoice - 1);
							FileService.rewriteIncomeFile(incomes);

							System.out.println(removedIncome.getSource() + " removed successfully");
						} else {
							System.out.println("Invalid choice");
						}
					}

					break;
				}
				case 11: {
					
					if (expenses.isEmpty()) {
						System.out.println("No expenses found.");
					} else {
						int recordNumber = 0;
						for (Expense expense : expenses) {
							System.out.println(++recordNumber + ". " + expense.getCategory());
						}
						System.out.print("Enter expense number to delete: ");
						int deleteExpense = sc.nextInt();
						if (deleteExpense >= 1 && deleteExpense <= expenses.size()) {
							Expense removedExpense = expenses.remove(deleteExpense - 1);
							FileService.rewriteExpenseFile(expenses);
							System.out.println(removedExpense.getCategory() + " removed successfully.");

						} else {
							System.out.println("Invalid choice");
						}
					}
					break;
				}
				case 12: {
					
					if (incomes.isEmpty()) {
						System.out.println("No incomes found.");
					} else {

						int recordNumber = 0;
						for (Income income : incomes) {
							System.out.println(++recordNumber + ". " + income.getSource());
						}

						System.out.print("Enter your choice: ");
						int incomeChoice = sc.nextInt();

						if (incomeChoice >= 1 && incomeChoice <= incomes.size()) {

							Income income = incomes.get(incomeChoice - 1);

							System.out.println("Current Amount: " + income.getAmount());

							System.out.print("Enter new amount: ");
							double updatedAmount = sc.nextDouble();

							income.setAmount(updatedAmount);
							FileService.rewriteIncomeFile(incomes);

							System.out.println("Income updated successfully.");

						} else {
							System.out.println("Invalid choice.");
						}
					}
					break;
				}
				case 13: {
					
					if (expenses.isEmpty()) {
						System.out.println("No expenses found.");
					} else {

						int recordNumber = 0;
						for (Expense expense : expenses) {
							System.out.println(++recordNumber + ". " + expense.getCategory());
						}

						System.out.print("Enter your choice: ");
						int expenseChoice = sc.nextInt();

						if (expenseChoice >= 1 && expenseChoice <= expenses.size()) {

							Expense selectedExpense = expenses.get(expenseChoice - 1);

							System.out.println("Current Amount: " + selectedExpense.getAmount());

							System.out.print("Enter new amount: ");
							double updatedExpense = sc.nextDouble();

							selectedExpense.setAmount(updatedExpense);
							FileService.rewriteExpenseFile(expenses);

							System.out.println("Expense updated successfully.");

						} else {
							System.out.println("Invalid choice.");
						}
					}
					break;
				}
				case 14: {
					
					if (incomes.isEmpty()) {
						System.out.println("No incomes found");
					} else {
						sc.nextLine();
						System.out.print("Enter source to search: ");
						String source = sc.nextLine();
						boolean found = false;
						for (Income income : incomes) {
							if (source.equalsIgnoreCase(income.getSource())) {
								found = true;
								System.out.println(income);
							}
						}
						if (!found) {
							System.out.println("Income not found");
						}
					}
					break;
				}
				case 15: {
					
					if (expenses.isEmpty()) {
						System.out.println("No expenses found.");
					} else {
						sc.nextLine();
						System.out.print("Enter expense to search: ");
						String category = sc.nextLine();
						boolean found = false;
						for (Expense expense : expenses) {
							if (category.equalsIgnoreCase(expense.getCategory())) {
								found = true;
								System.out.println(expense);
							}
						}
						if (!found) {
							System.out.println("Expense not found.");
						}
					}
					break;
				}
				// ==========================================
				// REPORTS
				// ==========================================
				case 16: {
					
					if (incomes.isEmpty() && expenses.isEmpty()) {
						System.out.println("No data found");
					} else {
						System.out.println("\n===== DASHBOARD =====");
						double totalIncome = ReportService.getTotalIncome(incomes);
						double totalExpense = ReportService.getTotalExpense(expenses);
						double balance = totalIncome - totalExpense;
						System.out.println("Total income: " + totalIncome);
						System.out.println("Total expense: " + totalExpense);
						System.out.println("Balance: " + balance);

						System.out.println("Income Records: " + incomes.size());

						System.out.println("Expense Records: " + expenses.size());
					}
					break;
				}
				case 17: {
					
					if (incomes.isEmpty() && expenses.isEmpty()) {

						System.out.println("No data found.");
						

					} else {

						double monthlyIncome = 0;
						double monthlyExpense = 0;

						boolean incomeFound = false;
						boolean expenseFound = false;

						sc.nextLine();

						System.out.print("Enter Month-Year (MM-YYYY): ");
						String monthYear = sc.nextLine();

						System.out.println("\n====== MONTHLY REPORT ======");

						System.out.println("\nIncome:");

						for (Income income : incomes) {

							String date = income.getDate();
							String month = date.substring(3, 5);
							String year = date.substring(6);

						String recordMonthYear = month + "-" + year;

							if (monthYear.equals(recordMonthYear)) {

								incomeFound = true;

								System.out.println(income.getSource() + " : " + income.getAmount());

								monthlyIncome += income.getAmount();
							}
						}

						if (!incomeFound) {

							System.out.println("No income records found.");
						}

						System.out.println("\nExpense:");

						for (Expense expense : expenses) {

							String date = expense.getDate();
							String month = date.substring(3, 5);
							String year = date.substring(6);

							String recordMonthYear = month + "-" + year;

							if (monthYear.equals(recordMonthYear)) {

								expenseFound = true;

								System.out.println(expense.getCategory() + " : " + expense.getAmount());

								monthlyExpense += expense.getAmount();
							}
						}

						if (!expenseFound) {

							System.out.println("No expense records found.");
						}

						double monthlyBalance = monthlyIncome - monthlyExpense;

						System.out.println("\nMonthly Income  : " + monthlyIncome);

						System.out.println("Monthly Expense : " + monthlyExpense);

						System.out.println("Monthly Balance : " + monthlyBalance);
					}

					break;
				}
				case 18: { // Login
					sc.nextLine();
					System.out.print("Enter Username: ");
					String username=sc.nextLine();
					if( username.isBlank()) {
						System.out.println("Username cannot be empty.");
						break;
				}

					System.out.print("Enter password: ");
					String password=sc.nextLine();
					if( password.isBlank()) {
						System.out.println("Password cannot be empty.");
					break;
				}

					boolean loginSuccess=false;
					for(User user:users) {
						 if(username.equals(user.getUsername()) && password.equals(user.getPassword())){
							loginSuccess=true;
							isLoggedIn=true;

							System.out.println("Login Successful");
							currentUser=user;

							break;
						}
					}
					if(!loginSuccess) {
						System.out.println("Invalid Username or Password");
					}
					break;
				}
				case 19: { // Logout
					if(!isLoggedIn) {
						System.out.println("You are not logged in.");
					}else  {
						isLoggedIn=false;
						currentUser=null;

						System.out.println("Logout Successful.");
					}
					break;
				}
				case 20: { // View Profile
					System.out.println("\n===== PROFILE =====");
					System.out.println("Name: "+currentUser.getName());
					System.out.println("UserName: "+currentUser.getUsername());
					System.out.println("Email: "+currentUser.getEmail());
					break;
				}
				case 21: { // Change Password
					sc.nextLine();
					System.out.print("Enter current password: ");
					String currentPassword=sc.nextLine();
				    System.out.print("Enter new password: ");
					String newPassword=sc.nextLine();
					if(currentPassword.equals(currentUser.getPassword())) {
						if(newPassword.isEmpty()) {
							System.out.println("password should not be empty.");
						break;
						}else if(newPassword.length()<8) {
							System.out.println("Password must contain at least 8 characters.");
							break;
						}	else if(currentPassword.equals(newPassword)) {
							System.out.println("New password must be different from the current password.");	
							break;
							}
							
						
						
						currentUser.setPassword(newPassword);
						
						UserService.rewriteUserFile(users);
						isLoggedIn=false;
						System.out.println("Password changed successfully. ");
						
					}else {
						System.out.println("Invalid current password.");
					}
						
					break;
				}
				case 22: { // Delete Account
					users.remove(currentUser);
					UserService.rewriteUserFile(users);
					currentUser=null;
					isLoggedIn=false;
					System.out.println("Account deleted successfully.");
					break;
				}
				default:
					System.out.println("Invalid choice. Please select from the menu.");
					
				}
			}
		}

		
	}
}