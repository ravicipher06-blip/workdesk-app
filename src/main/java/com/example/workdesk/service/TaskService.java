package com.example.workdesk.service;

import com.example.workdesk.dto.TaskDTO;
import com.example.workdesk.enums.TaskStatus;
import com.example.workdesk.exception.TaskNotFoundException;
import com.example.workdesk.repository.TaskJooqRepository;

import org.jooq.Record;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskJooqRepository repo;

    public TaskService(TaskJooqRepository repo) {
        this.repo = repo;
    }

    // ================= CREATE =================
    public TaskDTO createTask(TaskDTO dto) {

        Long id = repo.insert(
                dto.getTitle().trim(),
                dto.getDescription(),
                dto.getStatus().name()
        );

        return new TaskDTO(
                id,
                dto.getTitle(),
                dto.getDescription(),
                dto.getStatus(),
                false
        );
    }

    // ================= READ ALL =================
    public List<TaskDTO> getAllTasks() {

        return repo.findAllActive()
                .stream()
                .map(this::mapRecordToDTO)
                .collect(Collectors.toList());
    }

    // ================= READ BY ID =================
    public TaskDTO getTaskById(Long id) {

        Record r = repo.findById(id);

        if (r == null) {
            throw new TaskNotFoundException("Task not found with id: " + id);
        }

        return mapRecordToDTO(r);
    }

    // ================= UPDATE =================
    public TaskDTO updateTask(Long id, TaskDTO dto) {

        // check exists
        Record existing = repo.findById(id);
        if (existing == null) {
            throw new TaskNotFoundException("Task not found with id: " + id);
        }

        repo.update(
                id,
                dto.getTitle().trim(),
                dto.getDescription(),
                dto.getStatus().name()
        );

        return new TaskDTO(
                id,
                dto.getTitle(),
                dto.getDescription(),
                dto.getStatus(),
                false
        );
    }

    // ================= SOFT DELETE =================
    public void deleteTask(Long id) {

        Record existing = repo.findById(id);

        if (existing == null) {
            throw new TaskNotFoundException("Task not found with id: " + id);
        }

        repo.delete(id);
    }

    // ================= HELPER MAPPING =================
    private TaskDTO mapRecordToDTO(Record r) {

        return new TaskDTO(
                r.get("id", Long.class),
                r.get("title", String.class),
                r.get("description", String.class),
                TaskStatus.valueOf(r.get("status", String.class)),
                r.get("deleted", Boolean.class)
        );
    }
}
