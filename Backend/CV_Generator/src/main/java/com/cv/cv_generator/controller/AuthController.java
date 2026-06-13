package com.cv.cv_generator.controller;

import com.cv.cv_generator.model.User;
import com.cv.cv_generator.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000") // Next.js ෆ්‍රන්ට්-එන්ඩ් එකට ඉඩ දෙනවා
public class AuthController {

    @Autowired
    private UserService userService;

    // 1️⃣ මේකෙන් කරන්නේ OTP එක Email එකට යවන එක (මුකුත් වෙනස් කලේ නෑ)
    @PostMapping("/register-initiate")
    public ResponseEntity<?> initiateRegister(@RequestBody User user) {
        try {
            String message = userService.initiateRegistration(user);
            return ResponseEntity.ok(Map.of("message", message));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 2️⃣ මේකෙන් කරන්නේ ගැහුව OTP එක Verify කරලා Account එක නිල වශයෙන් හදන එක
    @PostMapping("/register-verify")
    public ResponseEntity<?> verifyAndRegister(@RequestBody Map<String, String> request) {
        try {
            String email = request.get("email");
            String otp = request.get("otp");

            User registeredUser = userService.verifyAndRegister(email, otp);
            registeredUser.setPassword(null); // 🔐 Security එක සඳහා password එක හංගලා යවනවා
            return ResponseEntity.ok(registeredUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 3️⃣ Login Endpoint (දැන් මේකෙන් JWT ටෝකන් එකක් යන්නේ නැහැ, සරල JSON එකක් යන්නේ)
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {
        try {
            String email = loginData.get("email");
            String password = loginData.get("password");

            // 💡 userService එකෙන් දැන් දෙන්නේ token නැති, email සහ firstName විතරක් තියෙන Map එකක්
            Map<String, String> authResponse = userService.loginUser(email, password);

            return ResponseEntity.ok(authResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}