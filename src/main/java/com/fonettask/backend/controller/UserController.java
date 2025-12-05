package com.fonettask.backend.controller;

import com.fonettask.backend.dto.auth.CustomerRegisterDTO;
import com.fonettask.backend.dto.auth.LoginDTO;
import com.fonettask.backend.dto.auth.SellerRegisterDTO;
import com.fonettask.backend.entity.User;
import com.fonettask.backend.repository.UserRepository;
import com.fonettask.backend.service.UserService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register/customer")
    public User registerCustomer(@RequestBody CustomerRegisterDTO dto) {
        return userService.registerCustomer(dto);
    }

    @PostMapping("/register/seller")
    public User registerSeller(@RequestBody SellerRegisterDTO dto) {
        return userService.registerSeller(dto);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    @PostMapping("/login")
    public User login(@RequestBody LoginDTO dto) {
        return userService.login(dto);
    }

}
