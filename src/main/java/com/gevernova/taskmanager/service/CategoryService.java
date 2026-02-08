package com.gevernova.taskmanager.service;



import com.gevernova.taskmanager.dto.CategoryRequest;
import com.gevernova.taskmanager.dto.CategoryResponse;

import java.util.List;

/**
 * Category service contract
 */
public interface CategoryService {

    CategoryResponse create(CategoryRequest request);

    List<CategoryResponse> getAll();

    CategoryResponse getById(Long id);

    CategoryResponse update(Long id, CategoryRequest request);

    void delete(Long id);
}

