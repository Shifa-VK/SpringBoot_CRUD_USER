package com.example.samplecrud.controller;

import com.example.samplecrud.model.ApiResponse;
import com.example.samplecrud.model.User;
import com.example.samplecrud.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ApiResponse<User> saveUser(@RequestBody User user){
        User savedUser = userService.saveUser(user);
        return new ApiResponse<>("Success", "User Created Successfully", savedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.ok(new ApiResponse<>("success", "User Deleted Successfully", null));
    }
}
