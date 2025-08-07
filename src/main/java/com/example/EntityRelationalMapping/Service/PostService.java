package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.Posts;

import java.util.List;

public interface PostService {
    public Posts addPostToUser(int userId, Posts post);
    public List<Posts> getAllPosts();
    public List<Posts> getPostsByUser(int userId);
}
