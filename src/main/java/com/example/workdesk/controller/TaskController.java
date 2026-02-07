package com.example.workdesk.controller;

import com.example.workdesk.dto.TaskDTO;
import com.example.workdesk.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<TaskDTO>> getAll() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    // CREATE
    @PostMapping
    public TaskDTO create(@Valid @RequestBody TaskDTO dto) {
        return taskService.createTask(dto);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> update(@PathVariable Long id,
                                          @RequestBody TaskDTO dto) {
        return ResponseEntity.ok(taskService.updateTask(id, dto));
    }

    // SOFT DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully");
    }

    // RESTORE  → MATCHES FRONTEND
    @PutMapping("/{id}/restore")
    public TaskDTO restore(@PathVariable Long id) {
        return taskService.restoreTask(id);
    }
}
