package com.fonettask.backend.service.impl;

import com.fonettask.backend.dto.auth.CustomerRegisterDTO;
import com.fonettask.backend.dto.auth.LoginDTO;
import com.fonettask.backend.dto.auth.SellerRegisterDTO;
import com.fonettask.backend.entity.Role;
import com.fonettask.backend.entity.User;
import com.fonettask.backend.repository.UserRepository;
import com.fonettask.backend.service.UserService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User registerCustomer(CustomerRegisterDTO dto) {

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setPassword(dto.getPassword());
        user.setRole(Role.CUSTOMER);

        return userRepository.save(user);
    }

    @Override
    public User registerSeller(SellerRegisterDTO dto) {

        if (dto.getTaxNumber() == null || dto.getTaxNumber().isEmpty()) {
            throw new RuntimeException("Seller için vergi numarası zorunludur");
        }

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setPassword(dto.getPassword());
        user.setTaxNumber(dto.getTaxNumber());
        user.setRole(Role.SELLER);

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @Override
    public User login(LoginDTO dto) {

        User user = userRepository.findByEmail(dto.getEmail());

        if (user == null || !user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Email veya şifre hatalı!");
        }

        return user;
    }


}
