package com.university.notesbackend.service;

import com.university.notesbackend.entity.Note;
import com.university.notesbackend.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    public List<Note> getNotes(
            int branchId,
            int yearId,
            int semesterId,
            int subjectId,
            String contentType
    ) {
        return noteRepository.findByBranchIdAndYearIdAndSemesterIdAndSubjectIdAndContentType(
                branchId,
                yearId,
                semesterId,
                subjectId,
                contentType
        );
    }

    public Note updateNote(int id, Note updatedNote) {
        Note note = noteRepository.findById(id).orElse(null);

        if (note != null) {
            note.setTitle(updatedNote.getTitle());
            note.setFileUrl(updatedNote.getFileUrl());
            note.setContentType(updatedNote.getContentType());

            return noteRepository.save(note);
        }

        return null;
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public void deleteNote(int id) {
        noteRepository.deleteById(id);
    }
}

