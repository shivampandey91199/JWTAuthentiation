package com.Shivam.Model;



public class JWTResponse {

	private String username;
	
	private String token;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	@Override
	public String toString() {
		return "JWTResponse [username=" + username + ", token=" + token + "]";
	}

	public JWTResponse(String username, String token) {
		super();
		this.username = username;
		this.token = token;
	}

	public JWTResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
	
	
}
