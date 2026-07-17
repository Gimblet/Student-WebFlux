package com.diego.student.controller;

import com.diego.student.entity.StudentEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@Tag(name = "Student API")
public class StudentDocumentation {
    @GetMapping(value = "/students")
    @Operation(summary = "Get all students")
    public List<StudentEntity> getStudents() {
        return new ArrayList<>();
    }

    @PostMapping(value = "/students/new")
    @Operation(summary = "Add a new student")
    public StudentEntity newStudent(@RequestBody StudentEntity studentEntity) {
        return studentEntity;
    }
}
