package com.gevernova.taskmanager.repository;



import com.gevernova.taskmanager.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Category JPA repository
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
}

