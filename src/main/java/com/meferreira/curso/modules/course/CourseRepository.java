package com.meferreira.curso.modules.course;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<CourseEntity, UUID> {
    Optional<CourseEntity> findByNameAndCategory(String name, String category);
    List<CourseEntity> findByName(String name);
    List<CourseEntity> findByCategory(String category);
}
