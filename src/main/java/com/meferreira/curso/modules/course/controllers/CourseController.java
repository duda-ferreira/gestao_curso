package com.meferreira.curso.modules.course.controllers;

import com.meferreira.curso.modules.course.dto.CourseResponseDTO;
import com.meferreira.curso.modules.course.dto.CreateCourseRequestDTO;
import com.meferreira.curso.modules.course.dto.UpdateCourseRequestDTO;
import com.meferreira.curso.modules.course.useCases.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CreateCourseUseCase createCourseUseCase;
    private final ListCourseUseCase listCourseUseCase;
    private final UpdateCourseUseCase updateCourseUseCase;
    private final DeleteCourseUseCase deleteCourseUseCase;
    private final ToggleCourseActiveUseCase toggleCourseActiveUseCase;

    public CourseController(
            CreateCourseUseCase createCourseUseCase,
            ListCourseUseCase listCourseUseCase,
            UpdateCourseUseCase updateCourseUseCase,
            DeleteCourseUseCase deleteCourseUseCase,
            ToggleCourseActiveUseCase toggleCourseActiveUseCase
    ) {
        this.deleteCourseUseCase = deleteCourseUseCase;
        this.createCourseUseCase = createCourseUseCase;
        this.listCourseUseCase = listCourseUseCase;
        this.updateCourseUseCase = updateCourseUseCase;
        this.toggleCourseActiveUseCase = toggleCourseActiveUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> create(
            @Valid @RequestBody CreateCourseRequestDTO createCourseRequestDTO
    ) {
        createCourseUseCase.execute(
                createCourseRequestDTO.name(),
                createCourseRequestDTO.category()
        );

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category
    ) {
        var courses = listCourseUseCase.execute(name, category);

        var response = courses.stream()
                .map(CourseResponseDTO::fromEntity)
                .toList();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCourseRequestDTO updateCourseRequestDTO
    ) {
        updateCourseUseCase.execute(
                id,
                updateCourseRequestDTO.name(),
                updateCourseRequestDTO.category()
        );

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
       deleteCourseUseCase.execute(id);
       return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<Void> toggleActive(@PathVariable UUID id) {
        toggleCourseActiveUseCase.execute(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
