package com.qualix.repository;
import com.qualix.entity.TrainingProgram;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TrainingProgramRepository extends JpaRepository<TrainingProgram, Long> {
    List<TrainingProgram> findByActiveTrueOrderByDisplayOrderAsc();
    long countByActiveTrue();
}
