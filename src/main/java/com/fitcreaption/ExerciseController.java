package com.fitcreaption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    @Autowired
    private ExerciseRepository exerciseRepository;

    // Tüm 50 egzersizi getirir
    @GetMapping
    public List<Exercise> getAllExercises() {
        return exerciseRepository.findAll();
    }

    // Kategorisine göre (CHEST, BACK vb.) egzersizleri filtreler
    @GetMapping("/category/{muscleGroup}")
    public List<Exercise> getExercisesByCategory(@PathVariable String muscleGroup) {
        return exerciseRepository.findAll().stream()
                .filter(ex -> muscleGroup.equalsIgnoreCase(ex.getMuscleGroup()))
                .toList();
    }
}