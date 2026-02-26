package com.ey.taskapi.config;

import com.ey.taskapi.entity.Task;
import com.ey.taskapi.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final TaskRepository taskRepository;

    @Override
    public void run(String... args) {
        log.info("Loading seed data...");

        List<Task> tasks = List.of(
                Task.builder()
                        .title("Set up CI/CD pipeline")
                        .description("Configure GitHub Actions for automated build, test, and deploy.")
                        .status("IN_PROGRESS")
                        .priority("HIGH")
                        .assignee("Nick")
                        .build(),
                Task.builder()
                        .title("Write API documentation")
                        .description("Document all REST endpoints using OpenAPI / Swagger.")
                        .status("TODO")
                        .priority("MEDIUM")
                        .assignee("Bill")
                        .build(),
                Task.builder()
                        .title("Add unit tests for TaskService")
                        .description("Achieve at least 80% code coverage for the service layer.")
                        .status("TODO")
                        .priority("HIGH")
                        .assignee("Nick")
                        .build(),
                Task.builder()
                        .title("Implement search/filter endpoint")
                        .description("Add GET /api/v1/tasks/search supporting filter by status, priority, and assignee.")
                        .status("TODO")
                        .priority("MEDIUM")
                        .assignee(null)
                        .build(),
                Task.builder()
                        .title("Configure logging standards")
                        .description("Define log levels per package and set up structured JSON logging for production.")
                        .status("DONE")
                        .priority("LOW")
                        .assignee("Nick")
                        .build()
        );

        taskRepository.saveAll(tasks);
        log.info("Seed data loaded: {} tasks created.", tasks.size());
    }
}
