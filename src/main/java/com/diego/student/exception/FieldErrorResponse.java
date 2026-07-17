package com.diego.student.exception;

public record FieldErrorResponse(
        String field,
        String message
) {
}
