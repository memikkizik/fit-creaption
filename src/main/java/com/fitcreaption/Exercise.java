package com.fitcreaption;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Document(collection = "exercises")
@Data
public class Exercise {
    @Id
    private String id; // Long yerine String yaptık
    private String name;
    private String muscleGroup;
    private int sets;
    private int reps;
}