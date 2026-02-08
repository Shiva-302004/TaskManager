package com.gevernova.taskmanager.service;


import com.gevernova.taskmanager.dto.*;
import com.gevernova.taskmanager.entity.Task;
import com.gevernova.taskmanager.entity.TaskStatus;
import com.gevernova.taskmanager.globalexception.CategoryNotFoundException;
import com.gevernova.taskmanager.globalexception.PriorityNotFoundException;
import com.gevernova.taskmanager.globalexception.TaskNotFoundException;
import com.gevernova.taskmanager.globalexception.UserNotFoundException;
import com.gevernova.taskmanager.repository.CategoryRepository;
import com.gevernova.taskmanager.repository.PriorityRepository;
import com.gevernova.taskmanager.repository.TaskRepository;
import com.gevernova.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Task service implementation
 */
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final PriorityRepository priorityRepository;

    // -------- Entity → Response DTO mapper --------
    private TaskResponse mapToResponse(Task task) {

        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());

        UserResponse user = new UserResponse();
        user.setId(task.getUser().getId());
        user.setName(task.getUser().getName());
        user.setEmail(task.getUser().getEmail());

        CategoryResponse category = new CategoryResponse();
        category.setId(task.getCategory().getId());
        category.setName(task.getCategory().getName());

        PriorityResponse priority = new PriorityResponse();
        priority.setId(task.getPriority().getId());
        priority.setName(task.getPriority().getName());

        response.setUser(user);
        response.setCategory(category);
        response.setPriority(priority);

        return response;
    }

    @Override
    public TaskResponse create(TaskRequest request) {

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(TaskStatus.PENDING);

        task.setUser(
                userRepository.findById(request.getUserId())
                        .orElseThrow(() ->
                                new UserNotFoundException("User not found with id " + request.getUserId()))
        );

        task.setCategory(
                categoryRepository.findById(request.getCategoryId())
                        .orElseThrow(() ->
                                new CategoryNotFoundException("Category not found with id " + request.getCategoryId()))
        );

        task.setPriority(
                priorityRepository.findById(request.getPriorityId())
                        .orElseThrow(() ->
                                new PriorityNotFoundException("Priority not found with id " + request.getPriorityId()))
        );

        return mapToResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponse getById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id " + id));
        return mapToResponse(task);
    }

    @Override
    public List<TaskResponse> getAll() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public TaskResponse update(Long id, TaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id " + id));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        return mapToResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponse updateStatus(Long id, TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id " + id));

        task.setStatus(status);
        return mapToResponse(taskRepository.save(task));
    }

    @Override
    public void delete(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id " + id));
        taskRepository.delete(task);
    }
}

