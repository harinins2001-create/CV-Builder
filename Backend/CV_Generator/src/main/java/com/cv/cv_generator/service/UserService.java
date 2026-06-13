package com.cv.cv_generator.service;

import com.cv.cv_generator.model.User;
import com.cv.cv_generator.model.OtpVerification;
import com.cv.cv_generator.repository.UserRepository;
import com.cv.cv_generator.repository.OtpVerificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpVerificationRepository otpRepository;

    @Autowired
    private JavaMailSender mailSender;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // 1. පියවර: මුලින්ම Register වෙන්න හදද්දී OTP එකක් හදලා Email කරනවා
    public String initiateRegistration(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email is already registered!");
        }

        String otp = String.format("%06d", new Random().nextInt(999999));

        otpRepository.deleteByEmail(user.getEmail());

        OtpVerification verification = new OtpVerification();
        verification.setEmail(user.getEmail());
        verification.setFirstName(user.getFirstName());
        verification.setSurname(user.getSurname());
        verification.setPassword(passwordEncoder.encode(user.getPassword()));
        verification.setOtp(otp);
        verification.setExpiryDate(new Date(System.currentTimeMillis() + 300000)); // 5 mins

        otpRepository.save(verification);

        sendOtpEmail(user.getEmail(), otp);

        return "OTP sent successfully to your email.";
    }

    // 2. පියවර: Front-end එකෙන් OTP එක ගැහුවම Verify කරලා ඇත්තටම DB එකට දาනවා
    public User verifyAndRegister(String email, String userOtp) {
        OtpVerification otpData = otpRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No registration request found for this email!"));

        if (otpData.getExpiryDate().before(new Date())) {
            otpRepository.deleteByEmail(email);
            throw new RuntimeException("OTP has expired! Please register again.");
        }

        if (!otpData.getOtp().equals(userOtp)) {
            throw new RuntimeException("Invalid OTP! Please check again.");
        }

        User newUser = new User();
        newUser.setEmail(otpData.getEmail());
        newUser.setFirstName(otpData.getFirstName());
        newUser.setSurname(otpData.getSurname());
        newUser.setPassword(otpData.getPassword());

        User savedUser = userRepository.save(newUser);
        otpRepository.deleteByEmail(email);

        return savedUser;
    }

    // 🔑 JWT රහිත Login Logic එක
    public Map<String, String> loginUser(String email, String rawPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with this email!"));

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Invalid email or password!");
        }

        // 💡 JWT Token එක හදන කෑල්ල අයින් කලා.
        // සරලවම ලොගින් එක හරි කියලා Next.js එකට ඩේටා ටික විතරක් යවනවා.
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("firstName", user.getFirstName());
        response.put("email", user.getEmail()); // 👈 අපි Next.js එකේ local storage එකට දාගන්නේ මේ email එක

        return response;
    }

    private void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("DevCV AI - Account Verification OTP");
        message.setText("Hello,\n\nThank you for registering at DevCV AI. Your verification code is:\n\n"
                + otp + "\n\nThis OTP is valid for 5 minutes. Do not share it with anyone.");
        mailSender.send(message);
    }
}