package com.example.EntityRelationalMapping.Repository;

import com.example.EntityRelationalMapping.Models.Posts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Posts,Integer> {
}
