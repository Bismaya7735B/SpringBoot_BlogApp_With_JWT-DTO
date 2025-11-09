package com.example.blogapp.service;

import com.example.blogapp.dto.UserDto;
import com.example.blogapp.entity.User;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    UserDto createUser(User user, String roleName); // register
    ResponseEntity<String> deleteUser(Long id);
}
