package com.diego.student.repository;

import com.diego.student.entity.StudentEntity;
import com.diego.student.exception.FieldErrorResponse;
import com.diego.student.exception.ValidationErrorResponse;
import com.diego.student.exception.ValidationException;
import org.springframework.stereotype.Repository;

import java.text.MessageFormat;
import java.util.List;
import java.util.Objects;

@Repository
public class StudentRepository {
    public List<StudentEntity> students;

    public StudentRepository(List<StudentEntity> students) {
        this.students = students;
        students.add(new StudentEntity(0, "Alexander", "Castellon", false, 19));
        students.add(new StudentEntity(1, "Diego", "Villena", false, 19));
        students.add(new StudentEntity(2, "Maria", "Castañeda", true, 26));
        students.add(new StudentEntity(3, "Juan", "Aguilar", false, 19));
        students.add(new StudentEntity(4, "Pedro", "Garcia", true, 22));
        students.add(new StudentEntity(5, "Ana", "Garcia", true, 21));
    }

    public List<StudentEntity> findAllActive() {
        return students
                .stream()
                .filter(student -> student.activo() == true)
                .toList();
    }

    public StudentEntity save(StudentEntity studentEntity) {
        StudentEntity studentExists = students.stream()
                .filter(student -> Objects.equals(student.id(), studentEntity.id()))
                .findAny()
                .orElse(null);

        if (Objects.nonNull(studentExists)) {
            var error = List.of(new FieldErrorResponse("id", MessageFormat.format("An student with id {0} already exists", studentEntity.id())));
            throw new ValidationException(new ValidationErrorResponse(400, "Error while trying to add a new student", error));
        } else {
            students.add(studentEntity);
        }

        return studentEntity;
    }
}
