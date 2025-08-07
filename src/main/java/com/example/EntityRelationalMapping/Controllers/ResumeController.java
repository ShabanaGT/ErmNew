package com.example.EntityRelationalMapping.Controllers;

import com.example.EntityRelationalMapping.Models.Resume;
import com.example.EntityRelationalMapping.Models.User;
import com.example.EntityRelationalMapping.Service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")

public class ResumeController {
    @Autowired
    private ResumeService resumeService;

    @PostMapping("/add/{id}")
    public ResponseEntity<Resume> createResume(@PathVariable int id,@RequestBody Resume resume) {
        Resume savedResume = resumeService.addResume(id,resume);
        return ResponseEntity.ok(savedResume);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Resume> getResume(@PathVariable int id) {
        Resume resume = resumeService.getResume(id);
        if (resume != null) {
            return ResponseEntity.ok(resume);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Resume Controller Active";
    }
}
