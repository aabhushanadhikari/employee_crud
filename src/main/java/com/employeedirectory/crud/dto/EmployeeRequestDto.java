package com.employeedirectory.crud.dto;

import com.employeedirectory.crud.enums.Department;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EmployeeRequestDto(
        @NotBlank(message ="First name cannot be blank")
        String firstName,

        @NotBlank(message = "Last name cannot be blank")
        String lastName,

        @NotBlank(message = "Email cannot be blank")
        String email,

        @NotBlank(message = "Position cannot be blank")
        String phoneNumber,

        @NotNull(message = "Department cannot be null")
        Department department,

        @NotBlank(message = "Position cannot be blank")
        String position,

        @NotNull(message = "Hired Date cannot be blank")
        LocalDate hiredDate
) {
}
