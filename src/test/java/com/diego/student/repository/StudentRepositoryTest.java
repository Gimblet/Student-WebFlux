package com.diego.student.repository;

import com.diego.student.entity.StudentEntity;
import com.diego.student.exception.ValidationException;
import com.diego.student.service.StudentService;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudentRepositoryTest {

    @Autowired
    StudentService studentService;

    @Test
    public void shouldNotSaveStudentWithNegativeId() {
        StudentEntity studentEntity = new StudentEntity(-1,
                "Alexander",
                "Castellon",
                false,
                19);
        Assertions.assertThrows(ConstraintViolationException.class, () -> studentService.saveStudent(studentEntity));
    }

    @Test
    public void shouldNotSaveStudentWithDuplicatedId() {
        StudentEntity studentEntity = new StudentEntity(0,
                "Alexander",
                "Castellon",
                false,
                19);
        Assertions.assertThrows(ValidationException.class, () -> studentService.saveStudent(studentEntity));
    }

    @Test
    public void shouldNotSaveStudentWithEmptyName() {
        StudentEntity studentEntity = new StudentEntity(15,
                "",
                "Castellon",
                false,
                19);
        Assertions.assertThrows(ConstraintViolationException.class, () -> studentService.saveStudent(studentEntity));
    }

    @Test
    public void shouldNotSaveStudentWithEmptyLastname() {
        StudentEntity studentEntity = new StudentEntity(16,
                "Alexander",
                "",
                false,
                19);
        Assertions.assertThrows(ConstraintViolationException.class, () -> studentService.saveStudent(studentEntity));
    }

    @Test
    public void shouldNotSaveStudentWithInvalidActiveStatus() {
        StudentEntity studentEntity = new StudentEntity(17,
                "Alexander",
                "Castellon",
                null,
                19);
        Assertions.assertThrows(ConstraintViolationException.class, () -> studentService.saveStudent(studentEntity));
    }

    @Test
    public void shouldNotSaveStudentLessThan14YearsOld() {
        StudentEntity studentEntity = new StudentEntity(18,
                "Alexander",
                "Castellon",
                false,
                -1);
        Assertions.assertThrows(ConstraintViolationException.class, () -> studentService.saveStudent(studentEntity));
    }

    @Test
    public void shouldNotSaveStudentMoreThan65YearsOld() {
        StudentEntity studentEntity = new StudentEntity(19,
                "Alexander",
                "Castellon",
                false,
                68);
        Assertions.assertThrows(ConstraintViolationException.class, () -> studentService.saveStudent(studentEntity));
    }

    @Test
    public void shouldSaveStudent() {
        StudentEntity studentEntity = new StudentEntity(10,
                "Alexander",
                "Castellon",
                true,
                19);
        Assertions.assertNotNull(studentService.saveStudent(studentEntity));
    }

}
