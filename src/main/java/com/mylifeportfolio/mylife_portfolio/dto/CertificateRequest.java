package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CertificateRequest {

    private String title;
    private String issuingOrganization;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String credentialId;
    private String credentialUrl;
}
