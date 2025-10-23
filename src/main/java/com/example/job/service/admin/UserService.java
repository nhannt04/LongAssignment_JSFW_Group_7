package com.example.job.service.admin;

import com.example.job.entity.User;
import com.example.job.enums.Role;
import com.example.job.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    public void updateUserStatus (Integer id,boolean active) {
        User user = findById(id);
        user.setIsActive(active);
        userRepository.save(user);
    }

    public void updateUserRole (Integer id, Role newRole) {
        User user = findById(id);
        user.setRole(newRole);
        userRepository.save(user);
    }


}
