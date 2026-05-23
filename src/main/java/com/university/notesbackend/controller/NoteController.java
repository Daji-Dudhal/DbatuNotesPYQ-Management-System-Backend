package com.university.notesbackend.controller;

import com.university.notesbackend.entity.Note;
import com.university.notesbackend.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @PostMapping("/add")
    public Note addNote(@RequestBody Note note) {
        return noteService.saveNote(note);
    }

    @GetMapping("/filter")
    public List<Note> getNotes(
            @RequestParam int branchId,
            @RequestParam int yearId,
            @RequestParam int semesterId,
            @RequestParam int subjectId,
            @RequestParam String contentType
    ) {
        return noteService.getNotes(
                branchId,
                yearId,
                semesterId,
                subjectId,
                contentType
        );
    }

    @GetMapping("/all")
    public List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }

    @PutMapping("/update/{id}")
    public Note updateNote(@PathVariable int id, @RequestBody Note note) {
        return noteService.updateNote(id, note);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteNote(@PathVariable int id) {
        noteService.deleteNote(id);
        return "File deleted successfully";
    }
}