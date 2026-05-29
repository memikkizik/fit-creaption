package com.fitcreaption;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data
public class User {
    
    @Id
    private String id; 
    private String username;
    private String password;
    private String email; 
    private String role; // "USER" veya "ADMIN"

    // --- 1. KİLO VE ÖLÇÜ TAKİBİ ALANLARI ---
    private double weight;
    private double height;
    private int targetWeight;
    private double chestMeasurement;  // Göğüs ölçüsü (cm)
    private double armMeasurement;    // Kol ölçüsü (cm)
    private double waistMeasurement;  // Bel ölçüsü (cm)

    // --- 2. GÜNLÜK KALORİ VE BESİN TAKİBİ ALANLARI ---
    private int dailyCalorieIntake;   // Alınan Kalori
    private int dailyProteinIntake;   // Alınan Protein (gr)
    private int dailyCarbIntake;      // Alınan Karbonhidrat (gr)
    private int dailyFatIntake;       // Alınan Yağ (gr)

    // --- 3. GÜNLÜK EGZERSİZ SEÇİMİ ALANLARI ---
    // Kullanıcının o gün listesine eklediği egzersizlerin ID listesi
    private List<String> selectedExerciseIds = new ArrayList<>();
    
    // Kullanıcının o gün tamamladığı egzersizlerin ID listesi
    private List<String> completedExerciseIds = new ArrayList<>();
}