package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.Resume;
import com.example.EntityRelationalMapping.Models.User;
import com.example.EntityRelationalMapping.Repository.PagingAndSorting;

import com.example.EntityRelationalMapping.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
@Service
public class ServiceImpl implements UserService {

    @Autowired
    UserRepository userRepo;
    @Autowired
    PagingAndSorting pageRepo;
//    @Autowired
//    UserJpaRepository userjpaRepo;



        @Autowired
        private UserRepository userRepository;

        public User addUser(User user) {
            if (user.getResume() != null) {
                user.getResume().setUser(user); // 🔁 important for bidirectional mapping
            }
            return userRepository.save(user);
        }

        public User getUserById(int id) {
            return userRepository.findById(id).orElse(null);
        }



//    @Override
//    public Iterable<User> getPage(int page, int size) {
//        return pageRepo.findAll(PageRequest.of(page,size));
//    }
//
//    @Override
//    public List<User> getByStatus(String status) {
//        return userjpaRepo.findByStatus(status);
//    }
//
//    @Override
//    public List<User> orderNamesbyStatus(String status) {
//        return userjpaRepo.findByStatusOrderByNameDesc(status);
//    }



}
