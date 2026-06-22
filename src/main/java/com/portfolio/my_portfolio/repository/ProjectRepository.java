package com.portfolio.my_portfolio.repository;


import com.portfolio.my_portfolio.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByFeaturedTrueOrderByDisplayOrderAsc();
    List<Project> findAllByOrderByDisplayOrderAsc();
    List<Project> findByCategory(String category);
}