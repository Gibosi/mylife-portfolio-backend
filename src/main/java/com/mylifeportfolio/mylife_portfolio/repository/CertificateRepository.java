package com.mylifeportfolio.mylife_portfolio.repository;

import com.mylifeportfolio.mylife_portfolio.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    List<Certificate> findByUserUserId(Long userId);

    long countByUserUserId(Long userId);
}
