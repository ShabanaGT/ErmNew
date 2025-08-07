package com.example.EntityRelationalMapping.Controllers;

import com.example.EntityRelationalMapping.Models.Posts;
import com.example.EntityRelationalMapping.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")

public class PostController {

        @Autowired
        private PostService postService;

        // ✅ Add a post to a user
        @PostMapping("/user/{userId}")
        public ResponseEntity<Posts> addPostToUser(@PathVariable int userId, @RequestBody Posts post) {
            return ResponseEntity.ok(postService.addPostToUser(userId, post));
        }

        // ✅ Get all posts
        @GetMapping("/getall")
        public ResponseEntity<List<Posts>> getAllPosts() {
            return ResponseEntity.ok(postService.getAllPosts());
        }

        // ✅ Get posts by user
        @GetMapping("/user/{userId}")
        public ResponseEntity<List<Posts>> getPostsByUser(@PathVariable int userId) {
            return ResponseEntity.ok(postService.getPostsByUser(userId));
        }
    }


