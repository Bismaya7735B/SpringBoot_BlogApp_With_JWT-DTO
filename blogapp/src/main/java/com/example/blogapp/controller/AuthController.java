package com.example.blogapp.controller;

import com.example.blogapp.dto.AuthRequest;
import com.example.blogapp.dto.AuthResponse;
import com.example.blogapp.entity.Role;
import com.example.blogapp.entity.User;
import com.example.blogapp.repository.RoleRepository;
import com.example.blogapp.repository.UserRepository;
import com.example.blogapp.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserRepository userRepo;
    @Autowired private RoleRepository roleRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    @PostMapping("/register/{role}")
    public ResponseEntity<String> register(@RequestBody User user, @PathVariable String role) {
        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        Role r = roleRepo.findByName(role.toUpperCase())
                .orElseGet(() -> roleRepo.save(new Role(null, role.toUpperCase())));
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Set.of(r));
        userRepo.save(user);
        return ResponseEntity.ok("User registered as " + role.toUpperCase());
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );
        String token = jwtUtil.generateToken(req.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
