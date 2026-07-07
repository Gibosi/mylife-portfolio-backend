package com.mylifeportfolio.mylife_portfolio.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class AssetRequest {

    private String name;
    private String category;
    private BigDecimal estimatedValue;
    private LocalDate acquisitionDate;
    private String location;
    private String sourceOfAcquisition;
    private String notes;
}
