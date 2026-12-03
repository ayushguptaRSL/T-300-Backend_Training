package com.ayush.backendtraining.controller;

import com.ayush.backendtraining.dto.UserDTO;
import com.ayush.backendtraining.model.User;
import com.ayush.backendtraining.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("register")
    public ResponseEntity<User> register(@RequestBody UserDTO user) {
        User newUser = userService.createNewUser(user);
        return ResponseEntity.ok(newUser);
    }
}
