package com.gevernova.taskmanager.controller;


import com.gevernova.taskmanager.dto.CategoryRequest;
import com.gevernova.taskmanager.dto.CategoryResponse;
import com.gevernova.taskmanager.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing task categories.
 */
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    /**
     * Service layer dependency for category operations.
     */
    private final CategoryService categoryService;

    /**
     * Creates a new category.
     *
     * @param request category details
     * @return created category
     */
    @PostMapping
    public CategoryResponse create(@Valid @RequestBody CategoryRequest request) {
        return categoryService.create(request);
    }

    /**
     * Retrieves all categories.
     *
     * @return list of categories
     */
    @GetMapping
    public List<CategoryResponse> getAll() {
        return categoryService.getAll();
    }

    /**
     * Retrieves a category by its ID.
     *
     * @param id category identifier
     * @return category details
     */
    @GetMapping("/{id}")
    public CategoryResponse getById(@PathVariable Long id) {
        return categoryService.getById(id);
    }

    /**
     * Updates an existing category.
     *
     * @param id category identifier
     * @param request updated category details
     * @return updated category
     */
    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable Long id,
                                   @Valid @RequestBody CategoryRequest request) {
        return categoryService.update(id, request);
    }

    /**
     * Deletes a category by its ID.
     *
     * @param id category identifier
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryService.delete(id);
    }
}

