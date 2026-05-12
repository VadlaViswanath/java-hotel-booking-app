package com.primesoft.javaTraining.service;

import com.primesoft.javaTraining.entity.Role;
import com.primesoft.javaTraining.entity.User;
import com.primesoft.javaTraining.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User save(User user) {
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }
        if (user.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }
}
