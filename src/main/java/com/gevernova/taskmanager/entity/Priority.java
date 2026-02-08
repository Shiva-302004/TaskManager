package com.gevernova.taskmanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * Priority entity (e.g., High, Medium, Low)
 */
@Entity
@Getter
@Setter
@Table(name = "priorities")
public class Priority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Priority name is required")
    @Column(nullable = false, unique = true)
    private String name;
}