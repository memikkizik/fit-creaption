package com.fitcreaption;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class FitcreaptionApplication {

    public static void main(String[] args) {
        SpringApplication.run(FitcreaptionApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, ExerciseRepository exerciseRepository) {
        return args -> {
            // --- 1. CORE ROLES PROVISIONING (YÖNETİCİ HESAPLARI) ---
            
            // Salon Sahibi (OWNER) Hesabı Üretimi (Eğer yoksa)
            if (userRepository.findByUsername("owner").isEmpty()) {
                User owner = new User();
                owner.setUsername("owner");
                owner.setPassword("owner123");
                owner.setEmail("owner@fitcreaption.com");
                owner.setRole("OWNER");
                // Kurumsal kural: Yöneticilerin fiziksel ölçü/antreman dataları set edilmez (Varsayılan 0 kalır)
                userRepository.save(owner);
                System.out.println("[CORE] Master OWNER (Salon Sahibi) account provisioned successfully (owner / owner123).");
            }

            // Kişisel Antrenör (PT) Hesabı Üretimi (Eğer yoksa)
            if (userRepository.findByUsername("hoca").isEmpty()) {
                User pt = new User();
                pt.setUsername("hoca");
                pt.setPassword("hoca123");
                pt.setEmail("hoca@fitcreaption.com");
                pt.setRole("PT");
                // Kurumsal kural: Antrenörlerin de fiziksel ölçü dataları olmaz
                userRepository.save(pt);
                System.out.println("[CORE] Personal Trainer (PT) account provisioned successfully (hoca / hoca123).");
            }

            // Eski jenerik "admin" hesabı kaldıysa çakışmayı önlemek için temizleyebilirsiniz
            userRepository.findByUsername("admin").ifPresent(user -> {
                userRepository.delete(user);
                System.out.println("[CORE] Legacy admin account removed for role hierarchy consistency.");
            });

            // --- 2. DYNAMIC 50 MASTER EXERCISE CATALOG SEEDING ---
            if (exerciseRepository.count() != 50) {
                System.out.println("[CATALOG] Exercise count mismatch. Synchronizing master catalog with MongoDB...");
                exerciseRepository.deleteAll(); // Eski hatalı/eksik listeyi temizle

                List<Exercise> masterCatalog = Arrays.asList(
                    // === GÖĞÜS (CHEST) - 8 Egzersiz ===
                    createExercise("Flat Bench Press", "CHEST", 4, 10),
                    createExercise("Incline Dumbbell Press", "CHEST", 4, 12),
                    createExercise("Decline Barbell Press", "CHEST", 3, 10),
                    createExercise("Chest Dumbbell Fly", "CHEST", 3, 15),
                    createExercise("Cable Crossover", "CHEST", 4, 12),
                    createExercise("Chest Press Machine", "CHEST", 3, 12),
                    createExercise("Chest Dips", "CHEST", 3, 10),
                    createExercise("Push-Up (Şınav)", "CHEST", 3, 20),

                    // === SIRT (BACK) - 8 Egzersiz ===
                    createExercise("Lat Pulldown", "BACK", 4, 12),
                    createExercise("Barbell Row", "BACK", 4, 10),
                    createExercise("Seated Cable Row", "BACK", 3, 12),
                    createExercise("Deadlift", "BACK", 3, 6),
                    createExercise("T-Bar Row", "BACK", 3, 10),
                    createExercise("One Arm Dumbbell Row", "BACK", 3, 12),
                    createExercise("Pull-Up (Barfiks)", "BACK", 3, 8),
                    createExercise("Hyperextension", "BACK", 3, 15),

                    // === OMUZ (SHOULDERS) - 7 Egzersiz ===
                    createExercise("Overhead Barbell Press", "SHOULDERS", 4, 8),
                    createExercise("Dumbbell Lateral Raise", "SHOULDERS", 4, 15),
                    createExercise("Dumbbell Front Raise", "SHOULDERS", 3, 12),
                    createExercise("Face Pull", "SHOULDERS", 4, 15),
                    createExercise("Arnold Press", "SHOULDERS", 3, 10),
                    createExercise("Reverse Dumbbell Fly", "SHOULDERS", 3, 15),
                    createExercise("Barbell Shrug", "SHOULDERS", 4, 12),

                    // === BACAK (LEGS) - 8 Egzersiz ===
                    createExercise("Barbell Squat", "LEGS", 4, 8),
                    createExercise("Leg Press", "LEGS", 4, 12),
                    createExercise("Leg Extension", "LEGS", 3, 15),
                    createExercise("Lying Leg Curl", "LEGS", 3, 12),
                    createExercise("Romanian Deadlift", "LEGS", 4, 10),
                    createExercise("Walking Lunges", "LEGS", 3, 20),
                    createExercise("Seated Calf Raise", "LEGS", 4, 15),
                    createExercise("Standing Calf Raise", "LEGS", 4, 20),

                    // === BICEPS (ÖN KOL) - 5 Egzersiz ===
                    createExercise("Barbell Bicep Curl", "BICEPS", 4, 12),
                    createExercise("Dumbbell Incline Curl", "BICEPS", 3, 12),
                    createExercise("Dumbbell Hammer Curl", "BICEPS", 3, 12),
                    createExercise("Preacher Curl", "BICEPS", 3, 10),
                    createExercise("Concentration Curl", "BICEPS", 3, 12),

                    // === TRICEPS (ARKA KOL) - 5 Egzersiz ===
                    createExercise("Triceps Cable Pushdown", "TRICEPS", 4, 12),
                    createExercise("Overhead Dumbbell Extension", "TRICEPS", 3, 12),
                    createExercise("Skull Crusher", "TRICEPS", 3, 10),
                    createExercise("Close Grip Bench Press", "TRICEPS", 4, 8),
                    createExercise("Triceps Kickback", "TRICEPS", 3, 12),

                    // === KARIN (ABS) - 6 Egzersiz ===
                    createExercise("Crunch (Mekik)", "ABS", 3, 20),
                    createExercise("Leg Raise", "ABS", 3, 15),
                    createExercise("Plank", "ABS", 3, 60),
                    createExercise("Russian Twist", "ABS", 3, 20),
                    createExercise("Cable Crunch", "ABS", 3, 15),
                    createExercise("Hanging Knee Raise", "ABS", 3, 12),

                    // === KARDİYO (CARDIO) - 3 Egzersiz ===
                    createExercise("Koşu Bandı (Treadmill)", "CARDIO", 1, 20),
                    createExercise("Bisiklet (Stationary Bike)", "CARDIO", 1, 15),
                    createExercise("Ip Atlama (Jump Rope)", "CARDIO", 3, 100)
                );

                exerciseRepository.saveAll(masterCatalog);
                System.out.println("[CATALOG] 50 Master Exercises categorized and deployed to MongoDB successfully.");
            } else {
                System.out.println("[CATALOG] Master Exercise catalog is already up-to-date (50 counts verified).");
            }
        };
    }

    private Exercise createExercise(String name, String muscleGroup, int sets, int reps) {
        Exercise ex = new Exercise();
        ex.setName(name);
        ex.setMuscleGroup(muscleGroup);
        ex.setSets(sets);
        ex.setReps(reps);
        return ex;
    }
}