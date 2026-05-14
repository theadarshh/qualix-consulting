package com.qualix.repository;
import com.qualix.entity.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TestimonialRepository extends JpaRepository<Testimonial, Long> {
    List<Testimonial> findByActiveTrueOrderByDisplayOrderAsc();
    long countByActiveTrue();
}
