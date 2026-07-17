package com.diego.student.exception;

import lombok.Getter;

@Getter
public class ValidationException extends RuntimeException {
    private final ValidationErrorResponse response;

    public ValidationException(ValidationErrorResponse response) {
        super(response.message());
        this.response = response;
    }

}
