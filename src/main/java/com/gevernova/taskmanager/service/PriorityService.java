package com.gevernova.taskmanager.service;


import com.gevernova.taskmanager.dto.PriorityRequest;
import com.gevernova.taskmanager.dto.PriorityResponse;

import java.util.List;

/**
 * Priority service contract
 */
public interface PriorityService {

    PriorityResponse create(PriorityRequest request);

    List<PriorityResponse> getAll();

    PriorityResponse getById(Long id);

    PriorityResponse update(Long id, PriorityRequest request);

    void delete(Long id);
}

