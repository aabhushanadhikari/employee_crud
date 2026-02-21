package com.employeedirectory.crud.dto;

import com.employeedirectory.crud.enums.Department;

import java.time.LocalDate;

public record EmployeeListResponseDto(
        Integer employeeId,
        String firstName,
        String lastName,
        String email,
        Department department,
        String position,
        LocalDate hiredDate
) {
}
