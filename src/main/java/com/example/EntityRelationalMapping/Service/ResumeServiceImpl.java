package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.Resume;
import com.example.EntityRelationalMapping.Models.User;
import com.example.EntityRelationalMapping.Repository.ResumeRepository;

import com.example.EntityRelationalMapping.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class ResumeServiceImpl implements ResumeService{
    @Autowired
    ResumeRepository resumeRepo;

    @Autowired
    UserRepository userRepo;
    @Override
    public Resume addResume(int userId,Resume resume) {
        Optional<User> optionalUser=userRepo.findById(userId);
        if(optionalUser.isPresent()){
            User user=optionalUser.get();
            resume.setUser(user);
            return resumeRepo.save(resume);
        }

        throw new RuntimeException("User Id not found"+userId);

    }

    @Override
    public Resume getResume(int id) {
    return resumeRepo.findById(id).orElse(null);
    }

}
