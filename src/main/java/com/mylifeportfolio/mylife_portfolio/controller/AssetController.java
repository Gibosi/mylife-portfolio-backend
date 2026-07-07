package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.AssetRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Asset;
import com.mylifeportfolio.mylife_portfolio.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@RequiredArgsConstructor
public class AssetController {

    private final AssetService service;

    @PostMapping
    public Asset addAsset(@RequestBody AssetRequest request) {
        return service.addAsset(request);
    }

    @GetMapping
    public List<Asset> getMyAssets() {
        return service.getMyAssets();
    }

    @PutMapping("/{id}")
    public String updateAsset(@PathVariable Long id, @RequestBody AssetRequest request) {
        return service.updateAsset(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {
        return service.deleteAsset(id);
    }

    @PostMapping("/{id}/upload-document")
    public String uploadDocument(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return service.uploadDocument(id, file);
    }
}
