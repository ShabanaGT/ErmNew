package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.Posts;
import com.example.EntityRelationalMapping.Models.User;
import com.example.EntityRelationalMapping.Repository.PostRepository;
import com.example.EntityRelationalMapping.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PostServImpl implements PostService{

    @Autowired
        private PostRepository postRepository;

        @Autowired
        private UserRepository userRepository;

        public Posts addPostToUser(int userId, Posts post) {
            Optional<User> optionalUser = userRepository.findById(userId);
            if (optionalUser.isPresent()) {
                User user = optionalUser.get();
                post.setUser(user);
                return postRepository.save(post);
            }
            throw new RuntimeException("User not found");
        }

    public List<Posts> getAllPosts() {
        return postRepository.findAll();
    }

    public List<Posts> getPostsByUser(int userId) {
        Optional<User> user = userRepository.findById(userId);
        return user.map(User::getPosts).orElse(Collections.emptyList());
    }
    }


