package com.portfolio.my_portfolio.repository;



import com.portfolio.my_portfolio.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findAllByOrderByStartDateDesc();
    List<Experience> findByIsCurrentTrue();
}
