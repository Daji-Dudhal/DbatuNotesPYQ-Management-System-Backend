package com.university.notesbackend.service;

import com.university.notesbackend.entity.Subject;
import com.university.notesbackend.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Subject> getSubjects(int branchId, int yearId, int semesterId) {
        return subjectRepository.findByBranchIdAndYearIdAndSemesterId(
                branchId,
                yearId,
                semesterId
        );
    }
}