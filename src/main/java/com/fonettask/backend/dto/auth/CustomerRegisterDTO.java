package com.fonettask.backend.dto.auth;


public class CustomerRegisterDTO {

	private String fullName;
	private String email;
	private String password;
	private String phone;
	
	//GETTER 
	public String getFullName() {return fullName;}
	public String getEmail() {return email;}
	public String getPassword() {return password;}
	public String getPhone() {return phone;}
	
	//SETTER 
	public void setFullName(String fullName) { this.fullName = fullName; }
	public void setEmail(String email) { this.email = email; }
	public void setPassword(String password) { this.password = password; }
	public void setPhone(String phone) { this.phone = phone; }
}
