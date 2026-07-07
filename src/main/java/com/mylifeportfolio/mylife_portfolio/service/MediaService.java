package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.entity.MediaItem;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.MediaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MediaService {

    // Mirrors the 250MB limit enforced client-side in gallery.js
    private static final long MAX_SIZE_BYTES = 250L * 1024 * 1024;

    private final MediaRepository repository;
    private final UserService userService;
    private final FileUploadService fileUploadService;

    public MediaItem upload(MultipartFile file, String category, String caption) {
        if (file.isEmpty()) {
            throw new RuntimeException("No file provided.");
        }
        if (file.getSize() > MAX_SIZE_BYTES) {
            throw new RuntimeException("File is too large. Maximum size is 250MB.");
        }

        User user = userService.getCurrentUser();

        try {
            String path = fileUploadService.uploadFile(file, "gallery");

            MediaItem item = new MediaItem();
            item.setUser(user);
            item.setFileName(file.getOriginalFilename());
            item.setFilePath(path);
            item.setCategory(category);
            item.setCaption(caption);
            item.setFileSizeBytes(file.getSize());
            item.setUploadedAt(LocalDateTime.now());

            return repository.save(item);
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to upload file: " + e.getMessage());
        }
    }

    public List<MediaItem> getMyMedia() {
        User user = userService.getCurrentUser();
        return repository.findByUserUserIdOrderByUploadedAtDesc(user.getUserId());
    }

    public String delete(Long id) {
        User user = userService.getCurrentUser();
        MediaItem item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Media item not found."));
        if (!item.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        repository.delete(item);
        return "Media deleted successfully.";
    }
}
