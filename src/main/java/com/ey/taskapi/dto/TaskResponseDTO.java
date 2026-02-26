package com.ey.taskapi.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String assignee;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
