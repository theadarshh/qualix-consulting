package com.qualix.repository;

import com.qualix.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Sort;
import java.util.List;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    List<Certificate> findByActiveTrueOrderByDisplayOrderAsc();
    List<Certificate> findAll(Sort sort);
}
