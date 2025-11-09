package com.example.blogapp.service.impl;

import com.example.blogapp.dto.UserDto;
import com.example.blogapp.entity.Role;
import com.example.blogapp.entity.User;
import com.example.blogapp.exception.ResourceNotFoundException;
import com.example.blogapp.repository.RoleRepository;
import com.example.blogapp.repository.UserRepository;
import com.example.blogapp.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired private UserRepository userRepository;
    @Autowired private RoleRepository roleRepository;
    @Autowired private ModelMapper modelMapper;

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(u -> mapToDto(u))
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        return mapToDto(u);
    }

    @Override
    public UserDto createUser(User user, String roleName) {
        Role role = roleRepository.findByName(roleName.toUpperCase())
                .orElseGet(() -> roleRepository.save(new Role(null, roleName.toUpperCase())));
        user.getRoles().add(role);
        User saved = userRepository.save(user);
        return mapToDto(saved);
    }

    @Override
    public ResponseEntity<String> deleteUser(Long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        userRepository.delete(u);
        return ResponseEntity.ok("User deleted successfully with ID: " + id);
    }

    private UserDto mapToDto(User u) {
        UserDto dto = modelMapper.map(u, UserDto.class);
        dto.setRoles(u.getRoles().stream().map(Role::getName).collect(Collectors.toSet()));
        return dto;
    }
}
