package com.sharedliving.platform.task;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private final List<HouseholdTask> tasks = new ArrayList<>();
    private long nextId = 1;

    public HouseholdTask createTask(TenantProfile tenant, Flat flat, String title, String description, LocalDateTime dueDate) {

        if (tenant.getFlat() != flat) {
           throw new IllegalStateException("Tenant does not belong to this flat.");
        }

        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Task title is required.");
        }

        if(description == null || description.isBlank()){
            throw new IllegalArgumentException("Task description is required.");
        }

        HouseholdTask task = new HouseholdTask(nextId, title, description, false, dueDate, tenant.getUser(), flat);
        nextId++;
        tasks.add(task);
        flat.addTask(task);

        return task;
    }

    public List<HouseholdTask> getAllTasks() {
        return tasks;
    }

    public HouseholdTask createTask(String title, String description) {
        HouseholdTask task = new HouseholdTask(
                nextId,
                title,
                description,
                false,
                null,
                null,
                null
        );

        nextId++;
        tasks.add(task);

        return task;
    }

}
