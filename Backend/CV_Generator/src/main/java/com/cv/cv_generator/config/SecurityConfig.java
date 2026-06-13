package com.cv.cv_generator.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // REST API සඳහා CSRF disable කරනවා
                .cors(cors -> cors.configurationSource(corsConfigurationSource())) // Next.js වලට ඉඩ දෙනවා
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()   // Auth APIs (Login/Register) වලට හැමෝටම ඉඩ දෙනවා
                        .requestMatchers("/api/profile/**").permitAll() // Profile APIs වලටත් JWT නැතුව හැමෝටම ඉඩ දෙනවා
                        .anyRequest().permitAll() // 💡 ඉතිරි ඕනෑම API එකකටත් නිදහසේ ඉඩ දෙනවා
                );

        return http.build();
    }

    // 🌐 CORS (Cross-Origin Resource Sharing) සැකසුම - Next.js (Port 3000) එකට ඉඩ දීම
    // 🌐 CORS (Cross-Origin Resource Sharing) සැකසුම - Next.js (Port 3000) එකට ඉඩ දීම
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:3000")); // Next.js URL එක
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // 💡 මෙන්න මෙතනට "X-User-Email" එක අනිවාර්යයෙන්ම එකතු කරන්න මචං 👇
        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type", "X-Requested-With", "X-User-Email"));

        configuration.setAllowCredentials(true); // Cookies/Sessions වලට ඉඩ දෙනවා

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;

    }
}