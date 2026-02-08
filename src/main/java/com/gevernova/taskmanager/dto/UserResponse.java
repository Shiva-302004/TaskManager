package com.gevernova.taskmanager.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * User response DTO
 */
@Getter
@Setter
public class UserResponse {
    private Long id;
    private String name;
    private String email;
}
