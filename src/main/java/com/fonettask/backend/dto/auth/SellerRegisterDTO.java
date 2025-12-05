package com.fonettask.backend.dto.auth;

public class SellerRegisterDTO {

    private String fullName;
    private String email;
    private String phone;
    private String password;
    private String taxNumber;

    // GETTERS  SETTERS
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }
    public String getTaxNumber() { return taxNumber; }
   
    
    // SETTERS
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setPassword(String password) { this.password = password; }
    public void setTaxNumber(String taxNumber) { this.taxNumber = taxNumber; }
    
}
