package com.cv.cv_generator.repository;

import com.cv.cv_generator.model.OtpVerification;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface OtpVerificationRepository extends MongoRepository<OtpVerification, String> {
    Optional<OtpVerification> findByEmail(String email);
    void deleteByEmail(String email); // Verify වුණාට පස්සේ අයින් කරලා දාන්න
}
