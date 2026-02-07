package com.example.workdesk.repository;

import com.example.workdesk.entity.Task;
import com.example.workdesk.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Used in getAllTasks()
    List<Task> findByDeletedFalse();

    // Used in getTaskById()
    Optional<Task> findByIdAndDeletedFalse(Long id);

    // (Optional – for future filter)
    List<Task> findByStatusAndDeletedFalse(TaskStatus status);
}
