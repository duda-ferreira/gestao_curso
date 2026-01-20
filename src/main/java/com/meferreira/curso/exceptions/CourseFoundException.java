package com.meferreira.curso.exceptions;

public class CourseFoundException extends RuntimeException{
    public CourseFoundException() {
        super("Course already exists");
    }
}
