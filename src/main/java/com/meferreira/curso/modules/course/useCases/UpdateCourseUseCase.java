package com.meferreira.curso.modules.course.useCases;

import com.meferreira.curso.modules.course.CourseEntity;
import com.meferreira.curso.modules.course.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UpdateCourseUseCase {

    private final CourseRepository courseRepository;

    public UpdateCourseUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional
    public void execute(UUID id, String name, String category) {

        if (name == null && category == null) {
            throw new RuntimeException("At least one field must be provided");
        }

        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (name != null) {
            course.setName(name);
        }

        if (category != null) {
            course.setCategory(category);
        }

        courseRepository.save(course);
    }
}
