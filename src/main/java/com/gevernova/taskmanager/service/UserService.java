package com.gevernova.taskmanager.service;

import com.gevernova.taskmanager.dto.UserRequest;
import com.gevernova.taskmanager.dto.UserResponse;

import java.util.List;

/**
 * User service contract
 */
public interface UserService {

    UserResponse create(UserRequest request);

    List<UserResponse> getAll();

    UserResponse getById(Long id);

    UserResponse update(Long id, UserRequest request);

    void delete(Long id);
}