package com.gevernova.taskmanager.repository;


import com.gevernova.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * User JPA repository
 */
public interface UserRepository extends JpaRepository<User, Long> {
}

