package com.diego.student.entity;

import jakarta.validation.constraints.*;

public record StudentEntity(
        @NotNull(message = "ID is mandatory")
        @PositiveOrZero(message = "ID cannot be less than 0")
        Integer id,

        @NotEmpty(message = "Name cannot be blank/null")
        String nombre,

        @NotEmpty(message = "Lastname cannot be blank/null")
        String apellido,

        @NotNull(message = "Active status cannot be blank/null")
        Boolean activo,

        @Min(value = 14, message = "Age must be greater than 18")
        @Max(value = 65, message = "Age must be less than 65")
        @NotNull(message = "Age cannot be blank/null")
        Integer edad
) {
}
