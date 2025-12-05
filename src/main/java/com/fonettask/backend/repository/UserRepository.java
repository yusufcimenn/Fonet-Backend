package com.fonettask.backend.repository;

import com.fonettask.backend.entity.User;
import com.fonettask.backend.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
	
	
	User findByEmail(String email);

    List<User> findByRole(Role role);
    
   

}
