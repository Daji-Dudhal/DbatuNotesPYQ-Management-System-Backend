package com.university.notesbackend.repository;

import com.university.notesbackend.entity.Year;
import org.springframework.data.jpa.repository.JpaRepository;

public interface YearRepository extends JpaRepository<Year, Integer> {
}