package com.quiz.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateQuizRequestDTO {

    @NotNull(message = "Quiz name cannot be null")
    @Size(min = 3, max = 50, message = "Quiz name must be between 3 and 50 characters")
    private String name;

    @NotNull(message = "Quiz description cannot be null")
    @Size(min = 10, max = 200, message = "Quiz description must be between 10 and 200 characters")
    private String description;
}
