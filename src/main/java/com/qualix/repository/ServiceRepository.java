package com.qualix.repository;
import com.qualix.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findByActiveTrueOrderByDisplayOrderAsc();
    List<Service> findByCategoryAndActiveTrueOrderByDisplayOrderAsc(String category);
    List<Service> findByFeaturedTrueAndActiveTrueOrderByDisplayOrderAsc();
    Optional<Service> findBySlug(String slug);
    long countByActiveTrue();
}
