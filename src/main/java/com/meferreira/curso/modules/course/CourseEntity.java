package com.meferreira.curso.modules.course;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "course")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Course name is required")
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    private Boolean active = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public void activate() {
        this.active = true;
    }

    public void toggleActive() {
        this.active = !Boolean.TRUE.equals(this.active);
    }

    public boolean isActive() {
        return Boolean.TRUE.equals(this.active);
    }
}
