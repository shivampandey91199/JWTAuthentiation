package com.Shivam.Model;

public class User {

	private String userId;
	private String name;
	private String Email;
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", name=" + name + ", Email=" + Email + "]";
	}
	public User(String userId, String name, String email) {
		super();
		this.userId = userId;
		this.name = name;
		Email = email;
	}
	public User() {
		super();
		// TODO Auto-generated constructor stub
	} 

	
	
	
	
	
}
