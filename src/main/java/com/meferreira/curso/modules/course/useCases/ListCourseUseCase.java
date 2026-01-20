package com.meferreira.curso.modules.course.useCases;

import com.meferreira.curso.modules.course.CourseEntity;
import com.meferreira.curso.modules.course.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListCourseUseCase {

    private final CourseRepository courseRepository;

    public ListCourseUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<CourseEntity> execute(String name, String category) {
        if (name != null) {
            return courseRepository.findByName(name);
        }

        if (category != null) {
            return courseRepository.findByCategory(category);
        }

        return courseRepository.findAll();
    }
}
