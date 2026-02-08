package com.gevernova.taskmanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entity representing a Task in the task management system.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    /**
     * Primary key for the Task entity.
     * Auto-generated using identity strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Title of the task.
     * Cannot be null or blank.
     */
    @NotBlank
    private String title;

    /**
     * Detailed description of the task.
     */
    private String description;

    /**
     * Current status of the task.
     * Stored as a string in the database.
     * Default value is PENDING.
     */
    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.PENDING;

    /**
     * User to whom the task is assigned.
     */
    @ManyToOne
    private User user;

    /**
     * Category under which the task falls.
     */
    @ManyToOne
    private Category category;

    /**
     * Priority level of the task.
     */
    @ManyToOne
    private Priority priority;
}

