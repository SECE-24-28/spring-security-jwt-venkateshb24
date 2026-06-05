package io.github.venkateshb24.assignment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {

    @NotBlank(message = "Title cannot be empty")
    private String title;

    private boolean completed;
}