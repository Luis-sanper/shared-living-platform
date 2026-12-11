package com.sharedliving.platform.task;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantProfileRepository
        extends JpaRepository<TenantProfile, Long> {
}
