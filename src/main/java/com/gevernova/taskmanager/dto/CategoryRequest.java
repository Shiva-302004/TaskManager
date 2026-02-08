package com.gevernova.taskmanager.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * Category request DTO
 */
@Getter
@Setter
public class CategoryRequest {

    @NotBlank(message = "Category name is required")
    private String name;
}

