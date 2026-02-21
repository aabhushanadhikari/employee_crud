package com.employeedirectory.crud.service.impl;

import com.employeedirectory.crud.dto.EmployeeListResponseDto;
import com.employeedirectory.crud.dto.EmployeeRequestDto;
import com.employeedirectory.crud.dto.EmployeeResponseDto;
import com.employeedirectory.crud.entity.Employee;
import com.employeedirectory.crud.enums.Department;
import com.employeedirectory.crud.exceptions.AlreadyExistsException;
import com.employeedirectory.crud.exceptions.NotFoundException;
import com.employeedirectory.crud.repository.EmployeeRepository;
import com.employeedirectory.crud.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    @Override
    public Employee findById(Integer id) {
        return employeeRepository.findByIdAndIsActiveTrue(id).orElseThrow(()->new NotFoundException("Employee with this id does not exist"));
    }

    @Transactional
    @Override
    public void saveEmployee(EmployeeRequestDto employeeRequestDto) {
        Employee employee = new Employee();
        employee.setFirstName(employeeRequestDto.firstName());
        employee.setLastName(employeeRequestDto.lastName());
        if(emailAlreadyExists(employeeRequestDto.email()))
            throw new AlreadyExistsException("Email already exists");
        employee.setEmail(employeeRequestDto.email());
        employee.setPhoneNumber(employeeRequestDto.phoneNumber());
        employee.setDepartment(employeeRequestDto.department());
        employee.setPosition(employeeRequestDto.position());
        employee.setHiredDate(employeeRequestDto.hiredDate());
        employeeRepository.save(employee);
        log.info("Successfully create employee of id {}", employee.getId());

    }

    @Transactional(readOnly = true)
    @Override
    public Page<EmployeeListResponseDto> getEmployeePaginated(int page, int size, Department department, LocalDate hiredDate,String searchKeyword) {
        Pageable pageable = PageRequest.of(page,size);
        return employeeRepository.getEmployeePaginated(pageable,department,hiredDate,searchKeyword);
    }

    @Transactional(readOnly = true)
    @Override
    public EmployeeResponseDto getEmployeeDetails(Integer employeeId) {
        Employee employee = findById(employeeId);
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getDepartment(),
                employee.getPosition(),
                employee.getHiredDate()
        );
    }

    @Transactional
    @Override
    public void updateEmployee(EmployeeRequestDto employeeRequestDto, Integer id) {
        Employee employee = findById(id);
        employee.setFirstName(employeeRequestDto.firstName());
        employee.setLastName(employeeRequestDto.lastName());
        if(!Objects.equals(employee.getEmail(), employeeRequestDto.email())) {
            if (emailAlreadyExists(employeeRequestDto.email()))
                throw new AlreadyExistsException("Email already exists");
        }
        employee.setEmail(employeeRequestDto.email());
        employee.setPhoneNumber(employeeRequestDto.phoneNumber());
        employee.setDepartment(employeeRequestDto.department());
        employee.setPosition(employeeRequestDto.position());
        employee.setHiredDate(employeeRequestDto.hiredDate());
        log.info("Successfully updated employee of id {}",employee.getId());
        employeeRepository.save(employee);

    }

    @Transactional
    @Override
    public void deleteEmployee(Integer employeeId) {
        Employee employee = findById(employeeId);
        employee.setActive(false);
        employeeRepository.save(employee);
    }

    private Boolean emailAlreadyExists(String email){
        return employeeRepository.existsByEmail(email);
    }
}
