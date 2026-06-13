package com.cv.cv_generator.service;

import com.cv.cv_generator.model.UserProfile;
import com.cv.cv_generator.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ProfileService {

    @Autowired
    private UserProfileRepository profileRepository;

    // 🔄 ඊමේල් එකෙන් ප්‍රොෆයිල් එක අරන් දෙන මෙතඩ් එක
    public Optional<UserProfile> getProfileByEmail(String email) {
        return profileRepository.findByEmail(email);
    }

    // 💾 ප්‍රොෆයිල් එක සේව් හෝ අප්ඩේට් කරන මෙතඩ් එක
    public UserProfile saveOrUpdateProfile(String email, UserProfile incomingData) {
        Optional<UserProfile> existingProfile = profileRepository.findByEmail(email);

        if (existingProfile.isPresent()) {
            // 💡 දැනටමත් එකක් තියෙනවා නම්, පරණ ID එකම අරන් ඩේටා ටික Update කරනවා
            UserProfile profileToUpdate = existingProfile.get();
            profileToUpdate.setBasicInfo(incomingData.getBasicInfo());
            profileToUpdate.setSocialLinks(incomingData.getSocialLinks());
            profileToUpdate.setEducation(incomingData.getEducation());
            profileToUpdate.setAdvancedLevel(incomingData.getAdvancedLevel());
            profileToUpdate.setWorkExperience(incomingData.getWorkExperience());
            profileToUpdate.setTechnicalSkills(incomingData.getTechnicalSkills());
            profileToUpdate.setSoftSkills(incomingData.getSoftSkills());
            profileToUpdate.setReferees(incomingData.getReferees());

            return profileRepository.save(profileToUpdate);
        } else {
            // ✨ පළවෙනි වතාව නම් අලුත් Document එකක් විදිහට සේව් කරනවා
            incomingData.setEmail(email);
            return profileRepository.save(incomingData);
        }
    }
}
