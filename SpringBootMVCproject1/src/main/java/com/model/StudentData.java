package com.model;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Component
public class StudentData {

	@Email
	private String email;
	@NotNull
	private String username;
	@Min(4)
	private String password;

	public StudentData() {

	}

	public StudentData(String email, String username, String password) {

		this.email = email;
		this.username = username;
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "StudentData [email=" + email + ", username=" + username + ", password=" + password + "]";
	}

}
