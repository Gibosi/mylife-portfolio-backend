package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.ProfileRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Profile;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository repository;
    private final FileUploadService uploadService;
    private final UserService userService;

    // CREATE or UPDATE (upsert — one profile per user)
    public String createOrUpdate(ProfileRequest request) {
        User user = userService.getCurrentUser();

        Profile profile = repository.findByUserUserId(user.getUserId())
                .orElse(new Profile());

        profile.setUser(user);
        profile.setFullName(request.getFullName());
        profile.setJobTitle(request.getJobTitle());
        profile.setGender(request.getGender());
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setPhoneNumber(request.getPhoneNumber());
        profile.setEmail(request.getEmail());
        profile.setAddress(request.getAddress());
        profile.setNationality(request.getNationality());
        profile.setMaritalStatus(request.getMaritalStatus());
        profile.setNidaNumber(request.getNidaNumber());
        profile.setPlaceOfBirth(request.getPlaceOfBirth());
        profile.setBiography(request.getBiography());
        profile.setCareerObjective(request.getCareerObjective());
        profile.setAbilities(request.getAbilities());
        profile.setHobbies(request.getHobbies());
        profile.setLanguageProficiency(request.getLanguageProficiency());
        profile.setReferees(request.getReferees());

        repository.save(profile);
        return "Profile saved successfully.";
    }

    // GET MY PROFILE
    public Profile getMyProfile() {
        User user = userService.getCurrentUser();
        return repository.findByUserUserId(user.getUserId())
                .orElseThrow(() -> new RuntimeException("Profile not found. Please create one first."));
    }

    // DELETE
    public String delete() {
        User user = userService.getCurrentUser();
        Profile profile = repository.findByUserUserId(user.getUserId())
                .orElseThrow(() -> new RuntimeException("Profile not found."));
        repository.delete(profile);
        return "Profile deleted successfully.";
    }

    // UPLOAD PHOTO
    public String uploadPhoto(MultipartFile photo) {
        User user = userService.getCurrentUser();
        Profile profile = repository.findByUserUserId(user.getUserId())
                .orElseThrow(() -> new RuntimeException("Profile not found. Create a profile first."));

        try {
            String fileName = uploadService.uploadPhoto(photo);
            profile.setProfilePhoto(fileName);
            repository.save(profile);
            return "Profile photo uploaded successfully.";
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to upload photo: " + e.getMessage());
        }
    }
}
