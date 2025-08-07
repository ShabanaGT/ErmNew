package com.example.EntityRelationalMapping.Service;

import com.example.EntityRelationalMapping.Models.Resume;
import org.springframework.stereotype.Service;

@Service
public interface ResumeService {
  public Resume addResume(int userId,Resume resume);
  public Resume getResume(int id);
}
