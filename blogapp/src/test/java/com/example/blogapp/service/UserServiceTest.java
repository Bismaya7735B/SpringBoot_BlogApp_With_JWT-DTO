package com.example.blogapp.service;

import com.example.blogapp.entity.User;
import com.example.blogapp.repository.UserRepository;
import com.example.blogapp.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Mock private UserRepository userRepository;
    @InjectMocks private UserServiceImpl userService;

    public UserServiceTest() { MockitoAnnotations.openMocks(this); }

    @Test
    void testDeleteUser() {
        User u = new User(1L, "john", "john@mail.com", "pass", null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(u));

        ResponseEntity<String> res = userService.deleteUser(1L);

        assertEquals("User deleted successfully with ID: 1", res.getBody());
        verify(userRepository, times(1)).delete(u);
    }
}
