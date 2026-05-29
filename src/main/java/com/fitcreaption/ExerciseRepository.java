package com.fitcreaption;

import org.springframework.data.mongodb.repository.MongoRepository;

// Buradaki çift "interface" kelimesini teke düşürdük
public interface ExerciseRepository extends MongoRepository<Exercise, String> {
}