package com.fonettask.backend.dto.auth;

public class LoginDTO {

    private String email;
    private String password;

    
    
    //GETTER 

    public String getEmail() {
        return email;
    }
    
    public String getPassword() {
        return password;
    }
    
    //SETTER
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
