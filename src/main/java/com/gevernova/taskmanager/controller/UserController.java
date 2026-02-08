package com.gevernova.taskmanager.controller;

import com.gevernova.taskmanager.dto.UserRequest;
import com.gevernova.taskmanager.dto.UserResponse;
import com.gevernova.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing User-related operations.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    /**
     * Service layer dependency for user operations.
     */
    private final UserService userService;

    /**
     * Creates a new user.
     *
     * @param request user details
     * @return created user response
     */
    @PostMapping
    public UserResponse create(@Valid @RequestBody UserRequest request) {
        return userService.create(request);
    }

    /**
     * Retrieves all users.
     *
     * @return list of users
     */
    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }

    /**
     * Retrieves a user by ID.
     *
     * @param id user identifier
     * @return user details
     */
    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    /**
     * Updates an existing user by ID.
     *
     * @param id user identifier
     * @param request updated user details
     * @return updated user response
     */
    @PutMapping("/{id}")
    public UserResponse update(@PathVariable Long id,
                               @Valid @RequestBody UserRequest request) {
        return userService.update(id, request);
    }

    /**
     * Deletes a user by ID.
     *
     * @param id user identifier
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
