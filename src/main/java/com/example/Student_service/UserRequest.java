package com.example.Student_service;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequest {

	@NotBlank(message = "name must not be blank")
	@Size(min=2, max=89, message = "name must be in between 2 and 89 characters")
	private String name;
	@Email(message = "email must be valid")
	private String email;
	@NotBlank(message = "password must not be blank")
	@Size(min=7, message = "password must be atleast 7 characters")
	private String password;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public UserRequest(
			@NotBlank(message = "name must not be blank") @Size(min = 2, max = 89, message = "name must be in between 2 and 89 characters") String name,
			@Email(message = "email must be valid") String email,
			@NotBlank(message = "password must not be blank") @Size(min = 7, message = "password must be atleast 7 characters") String password) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
	}
	public UserRequest() {
		super();
	}
	
	
}
