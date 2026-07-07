package com.mylifeportfolio.mylife_portfolio.controller;

import com.mylifeportfolio.mylife_portfolio.dto.CertificateRequest;
import com.mylifeportfolio.mylife_portfolio.entity.Certificate;
import com.mylifeportfolio.mylife_portfolio.service.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService service;

    @PostMapping
    public Certificate addCertificate(@RequestBody CertificateRequest request) {
        return service.addCertificate(request);
    }

    @GetMapping
    public List<Certificate> getMyCertificates() {
        return service.getMyCertificates();
    }

    @GetMapping("/{id}")
    public Certificate getCertificateById(@PathVariable Long id) {
        return service.getCertificateById(id);
    }

    @PutMapping("/{id}")
    public String updateCertificate(@PathVariable Long id, @RequestBody CertificateRequest request) {
        return service.updateCertificate(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteCertificate(@PathVariable Long id) {
        return service.deleteCertificate(id);
    }

    @PostMapping("/{id}/upload-document")
    public String uploadDocument(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return service.uploadDocument(id, file);
    }
}
