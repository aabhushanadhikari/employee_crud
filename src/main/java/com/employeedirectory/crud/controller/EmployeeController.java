package com.employeedirectory.crud.controller;

import com.employeedirectory.crud.dto.EmployeeListResponseDto;
import com.employeedirectory.crud.dto.EmployeeRequestDto;
import com.employeedirectory.crud.dto.EmployeeResponseDto;
import com.employeedirectory.crud.enums.Department;
import com.employeedirectory.crud.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<String> saveEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto) {
        employeeService.saveEmployee(employeeRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Employee Created Successfully");
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<String> updateEmployee(@PathVariable Integer employeeId, @Valid @RequestBody EmployeeRequestDto employeeRequestDto) {
        employeeService.updateEmployee(employeeRequestDto, employeeId);
        return ResponseEntity.status(HttpStatus.OK).body("Employee Updated Successfully");
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeDetails(@PathVariable Integer employeeId) {
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeeDetails(employeeId));
    }

    @GetMapping
    public ResponseEntity<Page<EmployeeListResponseDto>> getEmployeeListPaginated(@RequestParam(defaultValue = "0") int page,
                                                                                  @RequestParam(defaultValue = "10") int size,
                                                                                  @RequestParam(required = false) LocalDate hiredDate,
                                                                                  @RequestParam(required = false) Department department,
                                                                                  @RequestParam(required = false) String searchKeyword) {
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getEmployeePaginated(page, size, department, hiredDate,searchKeyword));
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Integer employeeId) {
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
