package com.fitcreaption;

import java.util.List;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // --- 1. KAYIT VE GİRİŞ SİSTEMİ ---

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        if (user.getRole() == null) user.setRole("USER");
        // Yeni listelerin null gelmesini önlemek için koruma
        if (user.getSelectedExerciseIds() == null) user.setSelectedExerciseIds(new ArrayList<>());
        if (user.getCompletedExerciseIds() == null) user.setCompletedExerciseIds(new ArrayList<>());
        return userRepository.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password))
                .map(u -> "Giriş Başarılı! Rolünüz: " + u.getRole()) // Rolü açıkça ekle (OWNER, PT, USER)
                .orElse("Hatalı kullanıcı adı veya şifre!");
    }

    // --- DASHBOARD İÇİN GÜNCEL KULLANICI VERİLERİNİ GETİRME ---
    @GetMapping("/data/{username}")
    public User getUserData(@PathVariable String username) {
        return userRepository.findByUsername(username)
                .map(user -> {
                    // Güvenlik amaçlı şifreyi null set edip gönderiyoruz
                    user.setPassword(null);
                    return user;
                })
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı: " + username));
    }

    // --- 2. ŞİFRE KURTARMA (GMAIL ÜZERİNDEN) ---

    @PostMapping("/recover-by-email")
    public String recoverByEmail(@RequestParam String email) {
        return userRepository.findAll().stream()
                .filter(u -> email.equalsIgnoreCase(u.getEmail()))
                .findFirst()
                .map(u -> "Şifreniz: " + u.getPassword())
                .orElse("Bu e-posta adresiyle kayıtlı bir kullanıcı bulunamadı!");
    }

    // --- 3. PROFİL GÜNCELLEME (KULLANICI KENDİSİ YAPAR) ---

    @PutMapping("/update-profile")
    public User updateProfile(@RequestBody User updatedData) {
        return userRepository.findByUsername(updatedData.getUsername()).map(user -> {
            user.setWeight(updatedData.getWeight());
            user.setHeight(updatedData.getHeight());
            user.setTargetWeight(updatedData.getTargetWeight());
            
            if (updatedData.getPassword() != null && !updatedData.getPassword().isEmpty()) {
                user.setPassword(updatedData.getPassword());
            }
            
            System.out.println(user.getUsername() + " bilgileri güncellendi.");
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı: " + updatedData.getUsername()));
    }

    // ===================================================================
    // 🚀 YENİ EKSTRE: GÜNLÜK KULLANIM SENARYOLARI (PROFESYONEL CODES)
    // ===================================================================

    // --- SENARYO 1: GÜNLÜK EGZERSİZ SEÇME VE TAMAMLAMA (NoSQL ID tabanlı) ---
    
    @PostMapping("/add-exercise")
    public User addExerciseToUser(@RequestParam String username, @RequestParam String exerciseId) {
        return userRepository.findByUsername(username).map(user -> {
            if (user.getSelectedExerciseIds() == null) user.setSelectedExerciseIds(new ArrayList<>());
            
            // Eğer liste zaten ekli değilse ekle
            if (!user.getSelectedExerciseIds().contains(exerciseId)) {
                user.getSelectedExerciseIds().add(exerciseId);
            }
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }

    @PostMapping("/complete-exercise")
    public User completeUserExercise(@RequestParam String username, @RequestParam String exerciseId) {
        return userRepository.findByUsername(username).map(user -> {
            if (user.getSelectedExerciseIds() != null) {
                user.getSelectedExerciseIds().remove(exerciseId);
            }
            if (user.getCompletedExerciseIds() == null) {
                user.setCompletedExerciseIds(new ArrayList<>());
            }
            if (!user.getCompletedExerciseIds().contains(exerciseId)) {
                user.getCompletedExerciseIds().add(exerciseId);
            }
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }

    // --- SENARYO 2: GÜNLÜK KALORİ VE MAKRO BESİN TAKİBİ ---
    
    @PostMapping("/add-macro")
    public User addMacroToUser(@RequestParam String username, 
                               @RequestParam int calorie, 
                               @RequestParam int protein, 
                               @RequestParam int carb, 
                               @RequestParam int fat) {
        return userRepository.findByUsername(username).map(user -> {
            user.setDailyCalorieIntake(user.getDailyCalorieIntake() + calorie);
            user.setDailyProteinIntake(user.getDailyProteinIntake() + protein);
            user.setDailyCarbIntake(user.getDailyCarbIntake() + carb);
            user.setDailyFatIntake(user.getDailyFatIntake() + fat);
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }

    @PostMapping("/reset-macro")
    public User resetUserMacros(@RequestParam String username) {
        return userRepository.findByUsername(username).map(user -> {
            user.setDailyCalorieIntake(0);
            user.setDailyProteinIntake(0);
            user.setDailyCarbIntake(0);
            user.setDailyFatIntake(0);
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }

    // --- SENARYO 3: KİLO VE ANTROPOMETRİK ÖLÇÜ TAKİBİ ---
    
    @PutMapping("/update-measurements")
    public User updateMeasurements(@RequestParam String username, @RequestBody User measurements) {
        return userRepository.findByUsername(username).map(user -> {
            user.setWeight(measurements.getWeight());
            user.setChestMeasurement(measurements.getChestMeasurement());
            user.setArmMeasurement(measurements.getArmMeasurement());
            user.setWaistMeasurement(measurements.getWaistMeasurement());
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }

    // --- 4. ADMIN PANELİ İŞLEMLERİ (TAM YETKİLİ & MONGODB UYUMLU) ---

    @GetMapping("/admin/all")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PutMapping("/admin/update-weight/{id}")
    public User updateWeight(@PathVariable String id, @RequestParam double newWeight) {
        return userRepository.findById(id).map(user -> {
            user.setWeight(newWeight);
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));
    }

    @PutMapping("/admin/update/{id}")
    public User updateUser(@PathVariable String id, @RequestBody User updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setUsername(updatedUser.getUsername());
            user.setEmail(updatedUser.getEmail());
            user.setWeight(updatedUser.getWeight());
            user.setHeight(updatedUser.getHeight());
            user.setTargetWeight(updatedUser.getTargetWeight());
            
            if (updatedUser.getRole() != null) {
                user.setRole(updatedUser.getRole());
            }
            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                user.setPassword(updatedUser.getPassword());
            }
            
            System.out.println("ADMIN [" + id + "] ID'li kullanıcının tüm detaylarını güncelledi.");
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));
    }

    @DeleteMapping("/admin/delete/{id}")
    public String deleteUser(@PathVariable String id) {
        return userRepository.findById(id).map(user -> {
            userRepository.deleteById(id);
            System.out.println("ADMIN [" + user.getUsername() + "] isimli kullanıcıyı sildi.");
            return "Kullanıcı sistemden başarıyla temizlendi!";
        }).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı, silme işlemi başarısız."));
    }
}