package com.sharedliving.platform.task;

import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        boolean completed,
        LocalDateTime dueDate,
        Long creatorId,
        Long flatId
) {
    public static TaskResponse from(HouseholdTask task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getDueDate(),
                task.getCreator() != null ? task.getCreator().getId() : null,
                task.getFlat() != null ? task.getFlat().getId() : null
        );
    }
}