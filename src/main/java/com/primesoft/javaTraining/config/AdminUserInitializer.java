package com.primesoft.javaTraining.config;

import com.primesoft.javaTraining.entity.Role;
import com.primesoft.javaTraining.entity.User;
import com.primesoft.javaTraining.repository.UserRepository;
import com.primesoft.javaTraining.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitializer implements ApplicationRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Value("${app.admin.name:Administrator}")
    private String adminName;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Override
    public void run(ApplicationArguments args) {
        if (adminEmail == null || adminEmail.isBlank() || adminPassword == null || adminPassword.isBlank()) {
            return;
        }

        userRepository.findByEmail(adminEmail).ifPresentOrElse(
                existing -> {
                    // admin already exists, nothing to do
                },
                () -> {
                    User admin = new User();
                    admin.setName(adminName);
                    admin.setEmail(adminEmail);
                    admin.setPassword(adminPassword);
                    admin.setRole(Role.ADMIN);
                    userService.save(admin);
                }
        );
    }
}
