package com.example.blogapp.service;

import com.example.blogapp.entity.Post;
import com.example.blogapp.repository.PostRepository;
import com.example.blogapp.repository.UserRepository;
import com.example.blogapp.service.impl.PostServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PostServiceTest {

    @Mock private PostRepository postRepository;
    @Mock private UserRepository userRepository;
    @InjectMocks private PostServiceImpl postService;

    public PostServiceTest() { MockitoAnnotations.openMocks(this); }

    @Test
    void testDeletePost() {
        Post p = new Post(1L, "title", "content", null);
        when(postRepository.findById(1L)).thenReturn(Optional.of(p));

        ResponseEntity<String> res = postService.deletePost(1L);

        assertEquals("Post deleted successfully with ID: 1", res.getBody());
        verify(postRepository, times(1)).delete(p);
    }
}
