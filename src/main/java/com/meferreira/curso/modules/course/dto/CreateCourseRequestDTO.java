package com.meferreira.curso.modules.course.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateCourseRequestDTO(
        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Category is required")
        String category) {
}
