package com.ey.taskapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @Pattern(
        regexp = "^(TODO|IN_PROGRESS|DONE)$",
        message = "Status must be one of: TODO, IN_PROGRESS, DONE"
    )
    private String status;

    @Pattern(
        regexp = "^(LOW|MEDIUM|HIGH)$",
        message = "Priority must be one of: LOW, MEDIUM, HIGH"
    )
    private String priority;

    private String assignee;
}
