package com.company.authsystem.dto;

import jakarta.validation.constraints.*;

public class RegisterRequest {

	 @NotBlank(message = "Username is required")
	 @Size(min = 3, max = 20)
	 @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Username can only contain letters, numbers, underscore")
    private String username;

	 @NotBlank(message = "Email is required")
	 @Email(message = "Invalid email format")
    private String email;

	  @NotBlank(message = "Password is required")
	  @Size(min = 6, message = "Password must be at least 6 characters")
	  @Pattern(
	        regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$",
	        message = "Password must contain letters and numbers"
	    )
    private String password;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}