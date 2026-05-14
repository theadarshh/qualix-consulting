package com.qualix.repository;
import com.qualix.entity.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    Page<Inquiry> findByStatusOrderByCreatedAtDesc(Inquiry.InquiryStatus status, Pageable pageable);
    Page<Inquiry> findAllByOrderByCreatedAtDesc(Pageable pageable);
    @Query("SELECT i FROM Inquiry i WHERE LOWER(i.fullName) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(i.email) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(i.companyName) LIKE LOWER(CONCAT('%',:q,'%')) ORDER BY i.createdAt DESC")
    Page<Inquiry> search(String q, Pageable pageable);
    long countByStatus(Inquiry.InquiryStatus status);
}
