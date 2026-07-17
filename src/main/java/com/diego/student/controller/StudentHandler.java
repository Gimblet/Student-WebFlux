package com.diego.student.controller;

import com.diego.student.entity.StudentEntity;
import com.diego.student.exception.FieldErrorResponse;
import com.diego.student.service.StudentService;
import com.diego.student.exception.ValidationErrorResponse;
import com.diego.student.exception.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class StudentHandler {
    private final StudentService studentService;
    private final Validator validator;

    public StudentHandler(StudentService studentService, Validator validator) {
        this.studentService = studentService;
        this.validator = validator;
    }

    public Mono<ServerResponse> getStudents(ServerRequest request) {
        Flux<StudentEntity> students = studentService.getAllStudents();
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(students, StudentEntity.class);
    }

    public Mono<ServerResponse> newStudent(ServerRequest request) {
        Mono<StudentEntity> studentMono = request.bodyToMono(StudentEntity.class)
                .doOnNext(this::validateStudent);
        return studentMono
                .flatMap(studentService::saveStudent)
                .flatMap(newUser -> ServerResponse.ok().bodyValue(newUser))
                .onErrorResume(ValidationException.class, exception ->
                        ServerResponse
                                .status(HttpStatus.BAD_REQUEST)
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(exception.getResponse())
                );
    }

    public void validateStudent(StudentEntity studentEntity) {
        Errors errors = new BeanPropertyBindingResult(studentEntity, "studentEntity");
        validator.validate(studentEntity, errors);
        if (errors.hasErrors()) {
            List<FieldErrorResponse> fieldErrors = errors.getFieldErrors()
                    .stream()
                    .map(error -> new FieldErrorResponse(
                            error.getField(),
                            error.getDefaultMessage()
                    ))
                    .toList();

            ValidationErrorResponse response = new ValidationErrorResponse(
                    HttpStatus.BAD_REQUEST.value(),
                    "Validation failed",
                    fieldErrors
            );

            throw new ValidationException(response);
        }
    }
}
