package com.sharedliving.platform.task;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.*;

public class TaskServiceTest {

    @Test
    void createdTaskShouldHaveIdAndStartIncomplete() {
        HouseholdTaskRepository repository = mock(HouseholdTaskRepository.class);

        when(repository.save(any(HouseholdTask.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        TenantProfileRepository tenantRepository = mock(TenantProfileRepository.class);
        FlatRepository flatRepository = mock(FlatRepository.class);

        TaskService taskService = new TaskService(
                repository,
                tenantRepository,
                flatRepository
        );

        User user = new User(1L, "Luis", "luis@test.com");
        TenantProfile tenant = new TenantProfile(user);

        Flat flat = new Flat(1L, "Test Flat",null , "Description");
        tenant.joinFlat(flat);
        flat.addTenant(tenant);

        LocalDateTime dueDate = LocalDateTime.now().plusDays(1);

        HouseholdTask task = taskService.createTask(
                tenant,
                flat,
                "Clean kitchen",
                "Before dinner",
                dueDate
        );

        assertFalse(task.isCompleted());
        assertEquals("Clean kitchen", task.getTitle());
        assertEquals("Before dinner", task.getDescription());

        assertEquals(dueDate, task.getDueDate());
        assertEquals(user, task.getCreator());
        assertEquals(flat, task.getFlat());

        assertTrue(flat.getTasks().contains(task));
    }

    @Test
    void shouldRejectTaskWithoutTitle() {
        HouseholdTaskRepository repository = mock(HouseholdTaskRepository.class);
        TenantProfileRepository tenantRepository = mock(TenantProfileRepository.class);
        FlatRepository flatRepository = mock(FlatRepository.class);

        TaskService taskService = new TaskService(
                repository,
                tenantRepository,
                flatRepository
        );

        User user = new User(1L, "Luis", "luis@test.com");
        TenantProfile tenant = new TenantProfile(user);

        Flat flat = new Flat(1L, "Test Flat", null, "Description");
        tenant.joinFlat(flat);
        flat.addTenant(tenant);

        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.createTask(
                        tenant,
                        flat,
                        "",
                        "Description",
                        LocalDateTime.now().plusDays(1)
                )
        );
    }

    @Test
    void shouldRejectTaskWithoutDescription() {
        HouseholdTaskRepository repository = mock(HouseholdTaskRepository.class);
        TenantProfileRepository tenantRepository = mock(TenantProfileRepository.class);
        FlatRepository flatRepository = mock(FlatRepository.class);

        TaskService taskService = new TaskService(
                repository,
                tenantRepository,
                flatRepository
        );

        User user = new User(1L, "Luis", "luis@test.com");
        TenantProfile tenant = new TenantProfile(user);

        Flat flat = new Flat(1L, "Test Flat", null, "Description");
        tenant.joinFlat(flat);
        flat.addTenant(tenant);

        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.createTask(
                        tenant,
                        flat,
                        "Clean kitchen",
                        "",
                        LocalDateTime.now().plusDays(1)
                )
        );
    }

    @Test
    void shouldRejectTenantFromDifferentFlat() {
        HouseholdTaskRepository repository = mock(HouseholdTaskRepository.class);
        TenantProfileRepository tenantRepository = mock(TenantProfileRepository.class);
        FlatRepository flatRepository = mock(FlatRepository.class);

        TaskService taskService = new TaskService(
                repository,
                tenantRepository,
                flatRepository
        );

        User user = new User(1L, "Luis", "luis@test.com");
        TenantProfile tenant = new TenantProfile(user);

        Flat tenantFlat = new Flat(1L, "Flat 1", null, "Description");
        tenant.joinFlat(tenantFlat);
        tenantFlat.addTenant(tenant);

        Flat otherFlat = new Flat(2L, "Flat 2", null, "Description");

        assertThrows(
                IllegalStateException.class,
                () -> taskService.createTask(
                        tenant,
                        otherFlat,
                        "Clean kitchen",
                        "Before dinner",
                        LocalDateTime.now().plusDays(1)
                )
        );
    }
}