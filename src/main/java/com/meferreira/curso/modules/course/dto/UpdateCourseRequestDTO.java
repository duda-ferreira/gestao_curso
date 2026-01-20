package com.meferreira.curso.modules.course.dto;

import jakarta.validation.constraints.Size;

public record UpdateCourseRequestDTO(

        @Size(min = 1, message = "Name must have at least 1 character")
        String name,

        @Size(min = 1, message = "Category must have at least 1 character")
        String category
) {}
