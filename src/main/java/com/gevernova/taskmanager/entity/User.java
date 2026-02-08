package com.gevernova.taskmanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity class representing a User in the task management system.
 */
@Entity
@Getter
@Setter
@Builder
public class User {

    /**
     * Primary key for the User entity.
     * Auto-generated using database identity strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the user.
     * Cannot be null or blank.
     */
    @NotBlank(message = "Name is required")
    private String name;

    /**
     * Email address of the user.
     * Must be unique and follow valid email format.
     */
    @Email
    @Column(unique = true)
    private String email;
}
