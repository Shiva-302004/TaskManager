package com.gevernova.taskmanager.service;

import com.gevernova.taskmanager.dto.PriorityRequest;
import com.gevernova.taskmanager.dto.PriorityResponse;
import com.gevernova.taskmanager.entity.Priority;
import com.gevernova.taskmanager.globalexception.PriorityNotFoundException;
import com.gevernova.taskmanager.repository.PriorityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of PriorityService.
 * Handles business logic related to task priorities.
 */
@Service
@RequiredArgsConstructor
public class PriorityServiceImpl implements PriorityService {

    /**
     * Repository for Priority persistence operations.
     */
    private final PriorityRepository priorityRepository;

    /**
     * Maps Priority entity to PriorityResponse DTO.
     *
     * @param priority Priority entity
     * @return mapped response DTO
     */
    private PriorityResponse mapToResponse(Priority priority) {
        PriorityResponse response = new PriorityResponse();
        response.setId(priority.getId());
        response.setName(priority.getName());
        return response;
    }

    /**
     * Creates a new priority.
     *
     * @param request priority details
     * @return created priority
     */
    @Override
    public PriorityResponse create(PriorityRequest request) {
        Priority priority = new Priority();
        priority.setName(request.getName());
        return mapToResponse(priorityRepository.save(priority));
    }

    /**
     * Retrieves all priorities.
     *
     * @return list of priorities
     */
    @Override
    public List<PriorityResponse> getAll() {
        return priorityRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Retrieves a priority by its ID.
     *
     * @param id priority identifier
     * @return priority details
     * @throws PriorityNotFoundException if priority does not exist
     */
    @Override
    public PriorityResponse getById(Long id) {
        Priority priority = priorityRepository.findById(id)
                .orElseThrow(() ->
                        new PriorityNotFoundException("Priority not found with id " + id));
        return mapToResponse(priority);
    }

    /**
     * Updates an existing priority.
     *
     * @param id priority identifier
     * @param request updated priority details
     * @return updated priority
     * @throws PriorityNotFoundException if priority does not exist
     */
    @Override
    public PriorityResponse update(Long id, PriorityRequest request) {
        Priority priority = priorityRepository.findById(id)
                .orElseThrow(() ->
                        new PriorityNotFoundException("Priority not found with id " + id));

        priority.setName(request.getName());
        return mapToResponse(priorityRepository.save(priority));
    }

    /**
     * Deletes a priority by its ID.
     *
     * @param id priority identifier
     * @throws PriorityNotFoundException if priority does not exist
     */
    @Override
    public void delete(Long id) {
        Priority priority = priorityRepository.findById(id)
                .orElseThrow(() ->
                        new PriorityNotFoundException("Priority not found with id " + id));
        priorityRepository.delete(priority);
    }
}
