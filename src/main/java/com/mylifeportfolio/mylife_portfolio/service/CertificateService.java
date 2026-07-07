package com.mylifeportfolio.mylife_portfolio.service;

import com.mylifeportfolio.mylife_portfolio.dto.CertificateRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Certificate;
import com.mylifeportfolio.mylife_portfolio.entity.User;
import com.mylifeportfolio.mylife_portfolio.repository.CertificateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CertificateService {

    private final CertificateRepository repository;
    private final UserService userService;
    private final FileUploadService fileUploadService;

    // CREATE
    public Certificate addCertificate(CertificateRequest request) {
        User user = userService.getCurrentUser();

        Certificate cert = new Certificate();
        cert.setUser(user);
        cert.setTitle(request.getTitle());
        cert.setIssuingOrganization(request.getIssuingOrganization());
        cert.setIssueDate(request.getIssueDate());
        cert.setExpiryDate(request.getExpiryDate());
        cert.setCredentialId(request.getCredentialId());
        cert.setCredentialUrl(request.getCredentialUrl());

        return repository.save(cert);
    }

    // READ ALL
    public List<Certificate> getMyCertificates() {
        User user = userService.getCurrentUser();
        return repository.findByUserUserId(user.getUserId());
    }

    // READ ONE
    public Certificate getCertificateById(Long id) {
        User user = userService.getCurrentUser();
        Certificate cert = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found."));
        if (!cert.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        return cert;
    }

    // UPDATE
    public String updateCertificate(Long id, CertificateRequest request) {
        User user = userService.getCurrentUser();
        Certificate cert = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found."));
        if (!cert.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }

        cert.setTitle(request.getTitle());
        cert.setIssuingOrganization(request.getIssuingOrganization());
        cert.setIssueDate(request.getIssueDate());
        cert.setExpiryDate(request.getExpiryDate());
        cert.setCredentialId(request.getCredentialId());
        cert.setCredentialUrl(request.getCredentialUrl());

        repository.save(cert);
        return "Certificate updated successfully.";
    }

    // DELETE
    public String deleteCertificate(Long id) {
        User user = userService.getCurrentUser();
        Certificate cert = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found."));
        if (!cert.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        repository.delete(cert);
        return "Certificate deleted successfully.";
    }

    // UPLOAD SUPPORTING PDF
    public String uploadDocument(Long id, MultipartFile file) {
        User user = userService.getCurrentUser();
        Certificate cert = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found."));
        if (!cert.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Access denied.");
        }
        try {
            String path = fileUploadService.uploadFile(file, "certificates");
            cert.setDocumentPath(path);
            repository.save(cert);
            return "Certificate document uploaded successfully.";
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to upload document: " + e.getMessage());
        }
    }
}
