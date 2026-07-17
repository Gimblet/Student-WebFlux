package com.diego.student.exception;

import java.util.List;

public record ValidationErrorResponse(
        int status,
        String message,
        List<FieldErrorResponse> errors
) {
}
