package com.example.blogapp.controller;

import com.example.blogapp.dto.PostDto;
import com.example.blogapp.entity.Post;
import com.example.blogapp.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired private PostService postService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<PostDto> create(@PathVariable Long userId, @Valid @RequestBody Post post) {
        return ResponseEntity.ok(postService.createPost(userId, post));
    }

    @GetMapping
    public ResponseEntity<List<PostDto>> list() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDto> get(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return postService.deletePost(id);
    }
}
