package com.employeedirectory.crud.service;

import com.employeedirectory.crud.dto.EmployeeListResponseDto;
import com.employeedirectory.crud.dto.EmployeeRequestDto;
import com.employeedirectory.crud.dto.EmployeeResponseDto;
import com.employeedirectory.crud.entity.Employee;
import com.employeedirectory.crud.enums.Department;
import org.springframework.data.domain.Page;

import java.time.LocalDate;

public interface EmployeeService {

    Employee findById(Integer id);

    void saveEmployee(EmployeeRequestDto employeeRequestDto);

    Page<EmployeeListResponseDto> getEmployeePaginated(int page , int size , Department department, LocalDate hiredDate,String searchKeyword);

    EmployeeResponseDto getEmployeeDetails(Integer employeeId);

    void updateEmployee(EmployeeRequestDto employeeRequestDto, Integer id);

    void deleteEmployee(Integer employeeId);

}
