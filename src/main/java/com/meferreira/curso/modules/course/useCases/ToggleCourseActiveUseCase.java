package com.meferreira.curso.modules.course.useCases;

import com.meferreira.curso.modules.course.CourseEntity;
import com.meferreira.curso.modules.course.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ToggleCourseActiveUseCase {

    private final CourseRepository courseRepository;

    public ToggleCourseActiveUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional
    public void execute(UUID id) {
        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.toggleActive();

        courseRepository.save(course);
    }
}
