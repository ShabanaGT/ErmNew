package com.example.EntityRelationalMapping.Repository;

import com.example.EntityRelationalMapping.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
}
