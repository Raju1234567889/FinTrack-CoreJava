package com.rt.FinTrack.Model;

public class Income {
	private String source;
	private double amount;
	private String date;
	private String description;

	public Income(String source, double amount, String date, String description) {
		setSource(source);
		setAmount(amount);
		setDate(date);
		setDescription( description);
	}

	public void setSource(String source) {
		if (source == null || source.isBlank()) {
			throw new IllegalArgumentException("Source cannot be empty");
		}
		this.source = source;
	}

	public void setAmount(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount should be greater than Zero");
		}
		this.amount = amount;
	}

	public void setDate(String date) {
		if(date==null ||date.isBlank()) {
			throw new IllegalArgumentException("date should not be null");
		}
		this.date = date;
	}

	public void setDescription(String description) {
		if(description==null || description.isBlank() ) {
			throw new IllegalArgumentException("Description cannot be null");
		}
		this.description = description;
	}

	public String getSource() {
		return source;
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
		return "Source: " + source + "\nAmount: " + amount + "\nDate: " + date + "\nDescription: " + description;
	}

}
