package com.university.notesbackend.controller;

import com.university.notesbackend.entity.Year;
import com.university.notesbackend.service.YearService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/years")
public class YearController {

    @Autowired
    private YearService yearService;

    @GetMapping
    public List<Year> getYears() {
        return yearService.getAllYears();
    }
}