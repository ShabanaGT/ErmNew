package com.example.EntityRelationalMapping.Repository;

import com.example.EntityRelationalMapping.Models.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resume,Integer> {

}
