package com.myselfcompany.learning_demo.controller;

import com.myselfcompany.learning_demo.mapper.UserMapping;
import com.myselfcompany.learning_demo.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController {
    private final UserMapping userMapping;

    public UserController(UserMapping userMapping) {
        this.userMapping = userMapping;
    }

    @PostMapping("/users")
    public String registerUser(@RequestBody User user) {
        userMapping.insertUser(user);
        return "User.java registered successfully";
    }

    @GetMapping("/users")
    public List<User> list() {
        return userMapping.findAll();
    }
}
