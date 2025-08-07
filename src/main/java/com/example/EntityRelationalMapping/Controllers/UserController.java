package com.example.EntityRelationalMapping.Controllers;

import com.example.EntityRelationalMapping.Models.Posts;
import com.example.EntityRelationalMapping.Models.Resume;
import com.example.EntityRelationalMapping.Models.User;
import com.example.EntityRelationalMapping.Repository.UserRepository;

import com.example.EntityRelationalMapping.Service.PostService;
import com.example.EntityRelationalMapping.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/user")
public class UserController {



        @Autowired
        private UserService userService;

        @Autowired
        private PostService postService;

        @PostMapping("/add")
        public ResponseEntity<User> addUser(@RequestBody User user) {
            User savedUser = userService.addUser(user);
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<User> getUser(@PathVariable int id) {
            User user = userService.getUserById(id);
            return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
        }

    @PostMapping("/{id}/post")
    public ResponseEntity<Posts> addPost(@PathVariable int id, @RequestBody Posts post) {
        return ResponseEntity.ok(postService.addPostToUser(id, post));
    }

}






