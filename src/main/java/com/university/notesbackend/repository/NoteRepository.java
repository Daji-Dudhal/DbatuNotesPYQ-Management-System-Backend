package com.university.notesbackend.repository;

import com.university.notesbackend.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Integer> {

    List<Note> findByBranchIdAndYearIdAndSemesterIdAndSubjectIdAndContentType(
            int branchId,
            int yearId,
            int semesterId,
            int subjectId,
            String contentType
    );
}