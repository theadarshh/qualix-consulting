package com.qualix.repository;
import com.qualix.entity.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    Page<BlogPost> findByPublishedTrueOrderByCreatedAtDesc(Pageable pageable);
    Page<BlogPost> findByCategoryAndPublishedTrueOrderByCreatedAtDesc(String category, Pageable pageable);
    Optional<BlogPost> findBySlugAndPublishedTrue(String slug);
    Optional<BlogPost> findBySlug(String slug);
    long countByPublishedTrue();
}
