package com.sharedliving.platform.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class TaskControllerTest {

    private MockMvc mockMvc;
    private TaskService taskService;

    private final LocalDateTime dueDate =
            LocalDateTime.of(2027, 1, 15, 18, 0);

    @BeforeEach
    void setUp() {
        taskService = mock(TaskService.class);

        TaskController controller = new TaskController(taskService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    private HouseholdTask createTestTask() {

        User user = new User(1L, "Luis", "luis@test.com");
        Flat flat = new Flat(1L, "Test Flat", null, "Description");

        return new HouseholdTask(
                1L,
                "Clean kitchen",
                "Before dinner",
                false,
                dueDate,
                user,
                flat
        );
    }

    private ResultActions sendTask(
            long tenantId,
            long flatId,
            String title,
            String description
    ) throws Exception {

        return mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "tenantId": %d,
                            "flatId": %d,
                            "title": "%s",
                            "description": "%s",
                            "dueDate": "2027-01-15T18:00:00"
                        }
                        """.formatted(
                        tenantId,
                        flatId,
                        title,
                        description
                )));
    }

    @Test
    void shouldReturnHouseholdTasks() throws Exception {

        when(taskService.getAllTasks())
                .thenReturn(List.of(createTestTask()));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Clean kitchen"))
                .andExpect(jsonPath("$[0].description").value("Before dinner"))
                .andExpect(jsonPath("$[0].completed").value(false))
                .andExpect(jsonPath("$[0].creatorId").value(1))
                .andExpect(jsonPath("$[0].flatId").value(1))
                .andExpect(jsonPath("$[0].flat").doesNotExist());
    }

    @Test
    void shouldCreateHouseholdTask() throws Exception {

        when(taskService.createTask(
                1L, 1L, "Clean kitchen", "Before dinner", dueDate
        )).thenReturn(createTestTask());

        sendTask(1L, 1L, "Clean kitchen", "Before dinner")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Clean kitchen"))
                .andExpect(jsonPath("$.creatorId").value(1))
                .andExpect(jsonPath("$.flatId").value(1))
                .andExpect(jsonPath("$.flat").doesNotExist());
    }

    @Test
    void shouldRejectTaskWithoutTitle() throws Exception {

        when(taskService.createTask(
                1L, 1L, "", "Before dinner", dueDate
        )).thenThrow(
                new IllegalArgumentException("Task title is required.")
        );

        sendTask(1L, 1L, "", "Before dinner")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error")
                        .value("Task title is required."));
    }

    @Test
    void shouldRejectTaskWithoutDescription() throws Exception {

        when(taskService.createTask(
                1L, 1L, "Clean kitchen", "", dueDate
        )).thenThrow(
                new IllegalArgumentException("Task description is required.")
        );

        sendTask(1L, 1L, "Clean kitchen", "")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error")
                        .value("Task description is required."));
    }

    @Test
    void shouldRejectNonExistingFlat() throws Exception {

        when(taskService.createTask(
                1L, 999L, "Clean kitchen", "Before dinner", dueDate
        )).thenThrow(
                new IllegalArgumentException("Flat not found.")
        );

        sendTask(1L, 999L, "Clean kitchen", "Before dinner")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error")
                        .value("Flat not found."));
    }

    @Test
    void shouldRejectTenantFromDifferentFlat() throws Exception {

        when(taskService.createTask(
                1L, 2L, "Clean kitchen", "Before dinner", dueDate
        )).thenThrow(
                new FlatAccessDeniedException(
                        "Tenant does not belong to this flat."
                )
        );

        sendTask(1L, 2L, "Clean kitchen", "Before dinner")
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.error")
                        .value("Tenant does not belong to this flat."));
    }
}