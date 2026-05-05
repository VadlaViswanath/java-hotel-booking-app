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

import com.primesoft.javaTraining.entity.User;
import com.primesoft.javaTraining.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public User create(@RequestBody User user) {
        return service.save(user);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }
}