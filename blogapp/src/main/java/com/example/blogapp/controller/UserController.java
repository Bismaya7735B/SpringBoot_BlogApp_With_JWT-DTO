package com.example.blogapp.controller;

import com.example.blogapp.dto.UserDto;
import com.example.blogapp.entity.User;
import com.example.blogapp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired private UserService userService;

    // ADMIN only (configured in SecurityConfig)
    @GetMapping
    public ResponseEntity<List<UserDto>> getAll() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping("/{role}")
    public ResponseEntity<UserDto> create(@Valid @RequestBody User user, @PathVariable String role) {
        return ResponseEntity.ok(userService.createUser(user, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}
