package com.cv.cv_generator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;
import java.util.Map;

@Document(collection = "user_profiles")
public class UserProfile {

    @Id
    private String id;
    private String email; // Userව අඳුනගන්න ප්‍රධාන Key එක (JWT එකෙන් එන)

    private Map<String, Object> basicInfo;
    private Map<String, String> socialLinks;
    private List<Map<String, String>> education;
    private Map<String, Object> advancedLevel;
    private List<Map<String, String>> workExperience;
    private List<Map<String, String>> referees;
    private List<String> technicalSkills;
    private List<String> softSkills;

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Map<String, Object> getBasicInfo() { return basicInfo; }
    public void setBasicInfo(Map<String, Object> basicInfo) { this.basicInfo = basicInfo; }

    public Map<String, String> getSocialLinks() { return socialLinks; }
    public void setSocialLinks(Map<String, String> socialLinks) { this.socialLinks = socialLinks; }

    public List<Map<String, String>> getEducation() { return education; }
    public void setEducation(List<Map<String, String>> education) { this.education = education; }

    public Map<String, Object> getAdvancedLevel() { return advancedLevel; }
    public void setAdvancedLevel(Map<String, Object> advancedLevel) { this.advancedLevel = advancedLevel; }

    public List<Map<String, String>> getWorkExperience() { return workExperience; }
    public void setWorkExperience(List<Map<String, String>> workExperience) { this.workExperience = workExperience; }

    public List<Map<String, String>> getReferees() { return referees; }
    public void setReferees(List<Map<String, String>> referees) { this.referees = referees; }

    public List<String> getTechnicalSkills() { return technicalSkills; }
    public void setTechnicalSkills(List<String> technicalSkills) { this.technicalSkills = technicalSkills; }

    public List<String> getSoftSkills() { return softSkills; }
    public void setSoftSkills(List<String> softSkills) { this.softSkills = softSkills; }
}