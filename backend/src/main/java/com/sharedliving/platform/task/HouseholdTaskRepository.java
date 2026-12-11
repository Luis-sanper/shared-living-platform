package com.sharedliving.platform.task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HouseholdTaskRepository
        extends JpaRepository<HouseholdTask, Long> {
}
