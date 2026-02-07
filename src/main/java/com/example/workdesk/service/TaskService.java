package com.example.workdesk.service;

import com.example.workdesk.dto.TaskDTO;
import com.example.workdesk.entity.Task;
import com.example.workdesk.enums.TaskStatus;
import com.example.workdesk.exception.TaskNotFoundException;
import com.example.workdesk.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE
    public TaskDTO createTask(TaskDTO dto) {

        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .deleted(false)
                .build();

        Task saved = taskRepository.save(task);

        return mapToDTO(saved);
    }

    // READ ALL
    public List<TaskDTO> getAllTasks() {

        return taskRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // READ BY ID
    public TaskDTO getTaskById(Long id) {

        Task task = taskRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));

        return mapToDTO(task);
    }

    // UPDATE
    public TaskDTO updateTask(Long id, TaskDTO dto) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());

        Task updated = taskRepository.save(task);

        return mapToDTO(updated);
    }

    // SOFT DELETE
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id));

        task.setDeleted(true);

        taskRepository.save(task);
    }

    // RESTORE TASK
    public TaskDTO restoreTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with id: " + id));

        task.setDeleted(false);

        Task restored = taskRepository.save(task);

        return mapToDTO(restored);
    }

    // Helper method – Entity → DTO
    private TaskDTO mapToDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDeleted()
        );
    }
}
