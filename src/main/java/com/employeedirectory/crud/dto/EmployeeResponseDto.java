package com.employeedirectory.crud.dto;

import com.employeedirectory.crud.enums.Department;

import java.time.LocalDate;

public record EmployeeResponseDto(
        Integer id,

        String firstName,

        String lastName,

        String email,

        String phoneNumber,

        Department department,

        String position,

        LocalDate hiredDate) {
}
