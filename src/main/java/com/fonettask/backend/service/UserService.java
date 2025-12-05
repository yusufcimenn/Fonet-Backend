package com.fonettask.backend.service;


import com.fonettask.backend.dto.auth.CustomerRegisterDTO;
import com.fonettask.backend.dto.auth.LoginDTO;
import com.fonettask.backend.dto.auth.SellerRegisterDTO;
import com.fonettask.backend.entity.User;

import java.util.List;

public interface UserService {

    User registerCustomer(CustomerRegisterDTO dto);

    User registerSeller(SellerRegisterDTO dto);

    List<User> getAllUsers();
    
    User login(LoginDTO dto);
}
