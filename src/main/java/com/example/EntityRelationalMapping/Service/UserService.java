package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.User;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface UserService {

    User addUser(User user);
    User getUserById(int id);
//    Iterable<User> getPage(int page,int size);
//    List<User> getByStatus(String status);
//    List<User> orderNamesbyStatus(String Status);
}
