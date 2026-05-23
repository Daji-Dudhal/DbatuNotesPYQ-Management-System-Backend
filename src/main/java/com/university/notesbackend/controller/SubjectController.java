package com.university.notesbackend.controller;

import com.university.notesbackend.entity.Subject;
import com.university.notesbackend.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping
    public List<Subject> getSubjects(
            @RequestParam int branchId,
            @RequestParam int yearId,
            @RequestParam int semesterId
    ) {
        return subjectService.getSubjects(branchId, yearId, semesterId);
    }
}
