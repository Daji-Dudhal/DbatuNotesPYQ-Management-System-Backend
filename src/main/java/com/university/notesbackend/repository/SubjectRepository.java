package com.university.notesbackend.repository;

import com.university.notesbackend.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Integer> {

    List<Subject> findByBranchIdAndYearIdAndSemesterId(
            int branchId,
            int yearId,
            int semesterId
    );
}