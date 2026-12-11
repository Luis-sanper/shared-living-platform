package com.sharedliving.platform.task;

import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class HouseholdTaskRepositoryTest {

    @Autowired
    private HouseholdTaskRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FlatRepository flatRepository;

    @Autowired
    private TenantProfileRepository tenantProfileRepository;

    @Test
    void shouldSaveHouseholdTask() {

        HouseholdTask task = new HouseholdTask(
                null,
                "Clean kitchen",
                "Before dinner",
                false,
                LocalDateTime.now().plusDays(1),
                null,
                null
        );

        HouseholdTask savedTask = repository.save(task);

        assertNotNull(savedTask.getId());
    }

    @Test
    void shouldSaveTaskWithCreatorAndFlat() {

        User user = new User(
                null,
                "Luis",
                "luis@test.com"
        );

        User savedUser = userRepository.save(user);

        Flat flat = new Flat(
                null,
                "Test Flat",
                null,
                "Test description"
        );

        Flat savedFlat = flatRepository.save(flat);

        HouseholdTask task = new HouseholdTask(
                null,
                "Clean kitchen",
                "Before dinner",
                false,
                LocalDateTime.now().plusDays(1),
                savedUser,
                savedFlat
        );

        HouseholdTask savedTask = repository.save(task);

        HouseholdTask foundTask =
                repository.findById(savedTask.getId()).orElseThrow();

        assertNotNull(savedTask.getId());
        assertNotNull(foundTask);
        assertNotNull(foundTask.getCreator());
        assertNotNull(foundTask.getFlat());

        assertEquals("Clean kitchen", foundTask.getTitle());
    }

    @Test
    void shouldPersistTenantFlatRelationship() {

        User user = new User(
                null,
                "Luis",
                "luis@test.com"
        );

        User savedUser = userRepository.save(user);

        Flat flat = new Flat(
                null,
                "Test Flat",
                null,
                "Test description"
        );

        Flat savedFlat = flatRepository.save(flat);

        TenantProfile tenant = new TenantProfile(savedUser);

        tenant.joinFlat(savedFlat);

        TenantProfile savedTenant =
                tenantProfileRepository.save(tenant);

        TenantProfile foundTenant =
                tenantProfileRepository
                        .findById(savedTenant.getId())
                        .orElseThrow();

        assertNotNull(foundTenant.getFlat());
    }

}
