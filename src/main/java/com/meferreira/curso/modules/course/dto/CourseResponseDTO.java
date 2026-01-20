package com.meferreira.curso.modules.course.dto;

import com.meferreira.curso.modules.course.CourseEntity;

import java.util.UUID;

public record CourseResponseDTO(
        UUID id,
        String name,
        String category,
        Boolean active
)  {
    public static CourseResponseDTO fromEntity(CourseEntity course) {
        return new CourseResponseDTO(
                course.getId(),
                course.getName(),
                course.getCategory(),
                course.getActive()
        );
    }
}
