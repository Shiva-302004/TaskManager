package com.gevernova.taskmanager.dto;

import com.gevernova.taskmanager.entity.TaskStatus;
import lombok.Getter;
import lombok.Setter;

/**
 * Task response DTO
 */
@Getter
@Setter
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;

    private UserResponse user;
    private CategoryResponse category;
    private PriorityResponse priority;
}
