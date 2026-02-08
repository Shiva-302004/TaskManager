package com.gevernova.taskmanager.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * Priority request DTO
 */
@Getter
@Setter
public class PriorityRequest {

    @NotBlank(message = "Priority name is required")
    private String name;
}

