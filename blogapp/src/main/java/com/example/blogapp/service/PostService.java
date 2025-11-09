package com.example.blogapp.service;

import com.example.blogapp.dto.PostDto;
import com.example.blogapp.entity.Post;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PostService {
    PostDto createPost(Long userId, Post post);
    List<PostDto> getAllPosts();
    PostDto getPostById(Long id);
    ResponseEntity<String> deletePost(Long id);
}
