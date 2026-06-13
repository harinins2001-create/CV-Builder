package com.cv.cv_generator.controller;

import com.cv.cv_generator.model.UserProfile;
import com.cv.cv_generator.repository.UserProfileRepository;
import com.cv.cv_generator.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
// 💡 CORS ලෙඩේ නොවදින්න මේක අනිවාර්යයි!
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = {"Content-Type", "X-User-Email"})
public class ProfileController {

    @Autowired
    private ProfileService profileService; // ඔයාගේ සර්විස් එක

    // 🔄 1. FETCH (GET): /api/profile/me
    @GetMapping("/me")
    public ResponseEntity<?> getProfile(@RequestHeader("X-User-Email") String email) {
        // MongoDB එකෙන් ඊමේල් එකට අදාළ ප්‍රොෆයිල් එක අදිනවා
        Optional<UserProfile> profile = profileService.getProfileByEmail(email);

        if (profile.isPresent()) {
            return ResponseEntity.ok(profile.get()); // ඩේටා තියෙනවා නම් Next.js එකට යවනවා
        } else {
            return ResponseEntity.ok(new HashMap<>()); // නැත්නම් හිස් object එකක් (Next.js reset එකට ලේසි වෙන්න)
        }
    }

    // 💾 2. SAVE/UPDATE (POST): /api/profile/save
    @PostMapping("/save")
    public ResponseEntity<?> saveProfile(
            @RequestHeader("X-User-Email") String email,
            @RequestBody UserProfile profileData) { // 👈 Next.js එකෙන් එන මුළු බොඩි එකම මෙතනට ගන්නවා

        // MongoDB එකේ සේව් හෝ අප්ඩේට් කරන लॉජික් එක
        profileService.saveOrUpdateProfile(email, profileData);

        return ResponseEntity.ok("Profile updated successfully in MongoDB! 🎉");
    }

}