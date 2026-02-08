package com.gevernova.taskmanager.repository;


import com.gevernova.taskmanager.entity.Priority;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Priority JPA repository
 */
public interface PriorityRepository extends JpaRepository<Priority, Long> {
}
