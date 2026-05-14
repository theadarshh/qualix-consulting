package com.qualix.repository;
import com.qualix.entity.Faq;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FaqRepository extends JpaRepository<Faq, Long> {
    List<Faq> findByActiveTrueOrderByDisplayOrderAsc();
    List<Faq> findByCategoryAndActiveTrueOrderByDisplayOrderAsc(String category);
}
