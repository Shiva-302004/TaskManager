package com.gevernova.taskmanager.service;


import com.gevernova.taskmanager.dto.CategoryRequest;
import com.gevernova.taskmanager.dto.CategoryResponse;
import com.gevernova.taskmanager.entity.Category;
import com.gevernova.taskmanager.globalexception.CategoryNotFoundException;
import com.gevernova.taskmanager.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of CategoryService.
 * Handles business logic for Category operations.
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    /**
     * Repository for Category persistence operations.
     */
    private final CategoryRepository categoryRepository;

    /**
     * Maps Category entity to CategoryResponse DTO.
     *
     * @param category Category entity
     * @return mapped response DTO
     */
    private CategoryResponse mapToResponse(Category category) {
        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());
        return response;
    }

    /**
     * Creates a new category.
     */
    @Override
    public CategoryResponse create(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName());
        return mapToResponse(categoryRepository.save(category));
    }

    /**
     * Retrieves all categories.
     */
    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Retrieves a category by its ID.
     *
     * @throws CategoryNotFoundException if category does not exist
     */
    @Override
    public CategoryResponse getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found with id " + id));
        return mapToResponse(category);
    }

    /**
     * Updates an existing category.
     *
     * @throws CategoryNotFoundException if category does not exist
     */
    @Override
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found with id " + id));

        category.setName(request.getName());
        return mapToResponse(categoryRepository.save(category));
    }

    /**
     * Deletes a category by ID.
     *
     * @throws CategoryNotFoundException if category does not exist
     */
    @Override
    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found with id " + id));
        categoryRepository.delete(category);
    }
}

