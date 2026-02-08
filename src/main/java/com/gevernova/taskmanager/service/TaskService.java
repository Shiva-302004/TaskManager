package com.gevernova.taskmanager.service;



import com.gevernova.taskmanager.dto.TaskRequest;
import com.gevernova.taskmanager.dto.TaskResponse;
import com.gevernova.taskmanager.entity.TaskStatus;

import java.util.List;

/**
 * Task service contract
 */
public interface TaskService {

    TaskResponse create(TaskRequest request);

    TaskResponse getById(Long id);

    List<TaskResponse> getAll();

    TaskResponse update(Long id, TaskRequest request);

    TaskResponse updateStatus(Long id, TaskStatus status);

    void delete(Long id);
}

