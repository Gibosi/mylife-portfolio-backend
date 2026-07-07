package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.AssetRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Asset;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.AssetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final AssetRepository repository;
    private final UserService userService;
    private final FileUploadService fileUploadService;

    // CREATE
    public Asset addAsset(AssetRequest request) {
        User user = userService.getCurrentUser();

        Asset asset = new Asset();
        asset.setUser(user);
        asset.setName(request.getName());
        asset.setCategory(request.getCategory());
        asset.setEstimatedValue(request.getEstimatedValue());
        asset.setAcquisitionDate(request.getAcquisitionDate());
        asset.setLocation(request.getLocation());
        asset.setSourceOfAcquisition(request.getSourceOfAcquisition());
        asset.setNotes(request.getNotes());

        return repository.save(asset);
    }

    // READ ALL
    public List<Asset> getMyAssets() {
        User user = userService.getCurrentUser();
        return repository.findByUserUserIdOrderByAcquisitionDateDesc(user.getUserId());
    }

    // UPDATE
    public String updateAsset(Long id, AssetRequest request) {
        Asset asset = getOwnedAsset(id);

        asset.setName(request.getName());
        asset.setCategory(request.getCategory());
        asset.setEstimatedValue(request.getEstimatedValue());
        asset.setAcquisitionDate(request.getAcquisitionDate());
        asset.setLocation(request.getLocation());
        asset.setSourceOfAcquisition(request.getSourceOfAcquisition());
        asset.setNotes(request.getNotes());

        repository.save(asset);
        return "Asset updated successfully.";
    }

    // DELETE
    public String deleteAsset(Long id) {
        Asset asset = getOwnedAsset(id);
        repository.delete(asset);
        return "Asset deleted successfully.";
    }

    // UPLOAD SUPPORTING DOCUMENT (e.g. title deed, logbook)
    public String uploadDocument(Long id, MultipartFile file) {
        Asset asset = getOwnedAsset(id);
        try {
            String path = fileUploadService.uploadFile(file, "assets");
            asset.setDocumentPath(path);
            repository.save(asset);
            return "Document uploaded successfully.";
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to upload document: " + e.getMessage());
        }
    }

    private Asset getOwnedAsset(Long id) {
        User user = userService.getCurrentUser();
        Asset asset = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found."));
        if (!asset.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        return asset;
    }
}
