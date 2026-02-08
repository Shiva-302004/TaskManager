package com.gevernova.taskmanager.controller;


import com.gevernova.taskmanager.dto.PriorityRequest;
import com.gevernova.taskmanager.dto.PriorityResponse;
import com.gevernova.taskmanager.service.PriorityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing task priorities.
 */
@RestController
@RequestMapping("/api/priorities")
@RequiredArgsConstructor
public class PriorityController {

    /**
     * Service layer dependency for priority operations.
     */
    private final PriorityService priorityService;

    /**
     * Creates a new priority.
     *
     * @param request priority details
     * @return created priority
     */
    @PostMapping
    public PriorityResponse create(@Valid @RequestBody PriorityRequest request) {
        return priorityService.create(request);
    }

    /**
     * Retrieves all priorities.
     *
     * @return list of priorities
     */
    @GetMapping
    public List<PriorityResponse> getAll() {
        return priorityService.getAll();
    }

    /**
     * Retrieves a priority by its ID.
     *
     * @param id priority identifier
     * @return priority details
     */
    @GetMapping("/{id}")
    public PriorityResponse getById(@PathVariable Long id) {
        return priorityService.getById(id);
    }

    /**
     * Updates an existing priority.
     *
     * @param id priority identifier
     * @param request updated priority details
     * @return updated priority
     */
    @PutMapping("/{id}")
    public PriorityResponse update(@PathVariable Long id,
                                   @Valid @RequestBody PriorityRequest request) {
        return priorityService.update(id, request);
    }

    /**
     * Deletes a priority by its ID.
     *
     * @param id priority identifier
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        priorityService.delete(id);
    }
}
