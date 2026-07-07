package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.ProfileRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Profile;
import com.mylifeportfolio.mylife_portfolio.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService service;

    // CREATE or UPDATE (upsert)
    @PostMapping
    public String createOrUpdate(@RequestBody ProfileRequest request) {
        return service.createOrUpdate(request);
    }

    // GET MY PROFILE
    @GetMapping
    public Profile getMyProfile() {
        return service.getMyProfile();
    }

    // DELETE
    @DeleteMapping
    public String delete() {
        return service.delete();
    }

    // UPLOAD PHOTO
    @PostMapping("/upload-photo")
    public String uploadPhoto(@RequestParam("photo") MultipartFile photo) throws Exception {
        return service.uploadPhoto(photo);
    }
}
