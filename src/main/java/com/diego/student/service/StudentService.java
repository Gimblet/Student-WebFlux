package com.diego.student.service;

import com.diego.student.entity.StudentEntity;
import com.diego.student.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Validated
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Flux<StudentEntity> getAllStudents() {
        return Flux.fromIterable(this.studentRepository.findAllActive());
    }

    public Mono<StudentEntity> saveStudent(@Valid StudentEntity studentEntity) {
        return Mono.just(this.studentRepository.save(studentEntity));
    }
}
