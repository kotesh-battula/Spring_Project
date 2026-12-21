package com.example.spring.DTO;

public class LoginResponse {
	
	private String message;
	private Integer id;
	private String email;
	private String username;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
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
	
	public LoginResponse() {}
	public LoginResponse(String message, Integer id, String email, String username) {
		super();
		this.message = message;
		this.id = id;
		this.email = email;
		this.username = username;
	}
	
}
