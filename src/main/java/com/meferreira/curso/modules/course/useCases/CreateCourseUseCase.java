package com.meferreira.curso.modules.course.useCases;

import com.meferreira.curso.exceptions.CourseFoundException;
import com.meferreira.curso.modules.course.CourseEntity;
import com.meferreira.curso.modules.course.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateCourseUseCase {

    private final CourseRepository courseRepository;

    public CreateCourseUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseEntity execute(String name, String category) {

        var existingCourse = courseRepository.findByNameAndCategory(name, category);

        if (existingCourse.isPresent()) {
            var course = existingCourse.get();

            if (course.isActive()) {
                throw new CourseFoundException();
            }

            course.activate();
            return courseRepository.save(course);
        }

        var newCourse = new CourseEntity();
        newCourse.setName(name);
        newCourse.setCategory(category);
        newCourse.setActive(true);

        return courseRepository.save(newCourse);
    }
}
