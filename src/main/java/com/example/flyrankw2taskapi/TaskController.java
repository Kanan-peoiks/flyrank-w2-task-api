package com.example.flyrankw2taskapi;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class TaskController {

    private final List<Task> tasks = new ArrayList<>(List.of(
            new Task(1L, "Learn HTTP methods", true),
            new Task(2L, "Build first CRUD API", false),
            new Task(3L, "Push project to GitHub", false)
    ));

    private final AtomicLong nextId = new AtomicLong(4); //start 4

    @Operation(summary = "Get API metadata and available endpoints")
    @GetMapping("/")
    public Map<String, Object> root() {
        return Map.of(
                "name", "Task API",
                "version", "1.0",
                "endpoints", List.of("/tasks")
        );
    }

    @Operation(summary = "Check if the server is running")
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @Operation(summary = "List all tasks")
    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        return tasks;
    }

    @Operation(summary = "Get a single task by ID")
    @GetMapping("/tasks/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Task " + id + " not found")));
    }

    @Operation(summary = "Create a new task")
    @PostMapping("/tasks")
    public ResponseEntity<?> createTask(@RequestBody(required = false) CreateTaskRequest request) {
        if (request == null || request.title() == null || request.title().isBlank()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Title is required and cannot be empty"));
        }

        Task newTask = new Task(nextId.getAndIncrement(), request.title().trim(), false);
        tasks.add(newTask);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newTask);
    }

    @Operation(summary = "Update an existing task's title and/or status")
    @PutMapping("/tasks/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id,
                                        @RequestBody(required = false) UpdateTaskRequest request) {
        if (request == null || (request.title() == null && request.done() == null)) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "At least title or done must be provided"));
        }
        if (request.title() != null && request.title().isBlank()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Title cannot be empty"));
        }

        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                if (request.title() != null) {
                    task.setTitle(request.title().trim());
                }
                if (request.done() != null) {
                    task.setDone(request.done());
                }
                return ResponseEntity.ok(task);
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Task " + id + " not found"));
    }

    @Operation(summary = "Delete a task by ID")
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        boolean removed = tasks.removeIf(task -> task.getId().equals(id));
        if(!removed) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Task" + id + "not_found"));
        }
        return ResponseEntity.noContent().build();
    }

}
