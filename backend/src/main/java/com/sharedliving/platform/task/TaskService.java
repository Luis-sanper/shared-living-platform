package com.sharedliving.platform.task;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final HouseholdTaskRepository taskRepository;

    public TaskService(HouseholdTaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Sprint 2
    public HouseholdTask createTask(
            TenantProfile tenant,
            Flat flat,
            String title,
            String description,
            LocalDateTime dueDate) {

        if (tenant.getFlat() != flat) {
            throw new IllegalStateException("Tenant does not belong to this flat.");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title is required.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Task description is required.");
        }

        HouseholdTask task = new HouseholdTask(
                null,
                title,
                description,
                false,
                dueDate,
                tenant.getUser(),
                flat
        );

        HouseholdTask savedTask = taskRepository.save(task);

        flat.addTask(savedTask);

        return savedTask;
    }

    public List<HouseholdTask> getAllTasks() {
        return taskRepository.findAll();
    }

    // Old method for Sprint 1 frontend
    public HouseholdTask createTask(String title, String description) {

        HouseholdTask task = new HouseholdTask(
                null,
                title,
                description,
                false,
                null,
                null,
                null
        );

        return taskRepository.save(task);
    }
}