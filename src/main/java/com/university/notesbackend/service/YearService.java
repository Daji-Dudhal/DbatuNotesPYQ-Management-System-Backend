package com.university.notesbackend.service;

import com.university.notesbackend.entity.Year;
import com.university.notesbackend.repository.YearRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class YearService {

    @Autowired
    private YearRepository yearRepository;

    public List<Year> getAllYears() {
        return yearRepository.findAll();
    }
}