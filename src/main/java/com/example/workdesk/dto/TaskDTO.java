package com.example.workdesk.dto;

import com.example.workdesk.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {

    private Long id;

    @NotBlank(message = "Title cannot be empty")
    private String title;

    private String description;

    @NotNull(message = "Status is required")
    private TaskStatus status;

    // We show this so frontend can know deleted state
    private Boolean deleted;
}
