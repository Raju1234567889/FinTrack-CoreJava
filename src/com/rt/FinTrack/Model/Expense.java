package com.rt.FinTrack.Model;

public class Expense {
	private String category;
	private double amount;
	private String date;
	private String description;

	public Expense(String category, double amount, String date, String description) {
	setCategory(category);
	setAmount(amount);
	setDate(date);
	setDescription(description);
	}

	public void setCategory(String category) {
		if (category == null || category.isBlank()) {
			throw new IllegalArgumentException("category cannot be empty");
		}else {
			this.category = category;
		}
	}

	public void setAmount(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be greater than Zero");
		}else {
			this.amount=amount;
		}
	}

	public void setDate(String date) {
		this.date = date;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public double getAmount() {
		return amount;
	}

	public String getDate() {
		return date;
	}

	public String getDescription() {
		return description;
	}

	@Override
	public String toString() {
		return "Category : " + category + "\nAmount: " + amount + "\nDate  : " + date + "\nDescription: " + description;
	}

}
