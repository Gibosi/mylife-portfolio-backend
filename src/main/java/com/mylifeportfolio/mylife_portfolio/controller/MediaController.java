package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.entity.MediaItem;
import com.mylifeportfolio.mylife_portfolio.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService service;

    @PostMapping
    public MediaItem upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "category", required = false, defaultValue = "photo") String category,
            @RequestParam(value = "caption", required = false) String caption) {
        return service.upload(file, category, caption);
    }

    @GetMapping
    public List<MediaItem> getMyMedia() {
        return service.getMyMedia();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
