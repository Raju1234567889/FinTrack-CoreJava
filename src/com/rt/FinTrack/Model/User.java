package com.rt.FinTrack.Model;

public class User {
	private String name;
	private String userName;
	private String password;
	private String email;

	public User(String name, String userName, String password, String email) {
		setName(name);
		setUsername(userName);
		setPassword(password);
		setEmail(email);
	}

	public void setName(String name) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("name cannot be empty");
		}
		this.name = name;
	}

	public void setUsername(String userName) {
		if (userName == null || userName.isBlank()) {
			throw new IllegalArgumentException("username cannot be empty");
		}
		this.userName = userName;
	}

	public void setPassword(String password) {
		if (password == null || password.length()<8||password.isBlank()) {
			throw new IllegalArgumentException("Password must contain at least 8 characters");
		}
		this.password = password;
	}

	public void setEmail(String email) {
		if (email == null || email.isBlank()||!email.contains("@") ||!email.contains(".")) {
			
			throw new IllegalArgumentException("Enter valid email address");
		}
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public String getUsername() {
		return userName;
	}

	public String getPassword() {
		return password;
	}

	public String getEmail() {
		return email;
	}
	@Override
	public String toString() {
		return "Name: "+name+
				"\nUserName: "+userName+
				"\nEmail: "+email;
	}

}
