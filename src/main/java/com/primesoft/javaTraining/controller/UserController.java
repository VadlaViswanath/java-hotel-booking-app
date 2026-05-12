//package com.primesoft.javaTraining.controller;
//
//import com.primesoft.javaTraining.dto.UserDTO;
//import com.primesoft.javaTraining.entity.User;
//import com.primesoft.javaTraining.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/users")
//@CrossOrigin(origins = "*")
//public class UserController {
//
//    @Autowired
//    private UserService service;
//
//    @GetMapping
//    public List<User> getUsers() {
//        return service.getAllUsers();
//    }
//
 ////    @PostMapping
////    public String createUser(@RequestBody User user) {
////         service.saveUser(user);
////        return "User created successfully";
////    }
//@PostMapping
//public UserDTO createUser(@RequestBody UserDTO dto) {
//    return service.saveUser(dto);
//}
//
//    @DeleteMapping("/{id}")
//    public String deleteUser(@PathVariable Long id) {
//        service.deleteUser(id);
//        return "User deleted successfully";
//    }
//}




package com.primesoft.javaTraining.controller;

import com.primesoft.javaTraining.entity.Role;
import com.primesoft.javaTraining.entity.User;
import com.primesoft.javaTraining.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register") 
    

    
    public ResponseEntity<?> create(@RequestBody User user) {
        // Manual validation
        Map<String, String> errors = new HashMap<>();
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            errors.put("name", "Name is mandatory");
        }
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            errors.put("email", "Email is mandatory");
        }
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            errors.put("password", "Password is mandatory");
        }

        if (!errors.isEmpty()) {
            return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
        }

        user.setRole(Role.USER);
        User savedUser = service.save(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }
}
