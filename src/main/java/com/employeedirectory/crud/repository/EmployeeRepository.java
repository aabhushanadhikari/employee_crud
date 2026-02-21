package com.employeedirectory.crud.repository;

import com.employeedirectory.crud.dto.EmployeeListResponseDto;
import com.employeedirectory.crud.entity.Employee;
import com.employeedirectory.crud.enums.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    Boolean existsByEmail(String email);

    Optional<Employee> findByIdAndIsActiveTrue(Integer id);

    @Query("""
    SELECT new com.employeedirectory.crud.dto.EmployeeListResponseDto(
    e.id,
    e.firstName,
    e.lastName,
    e.email,
    e.department,
    e.position,
    e.hiredDate
    ) FROM Employee e WHERE e.isActive = true
    AND (:searchKeyword IS NULL OR LOWER(e.firstName) LIKE LOWER(CONCAT('%',:searchKeyword,'%'))
    OR LOWER(e.lastName) LIKE LOWER(CONCAT('%',:searchKeyword,'%'))
    OR LOWER(e.email) LIKE LOWER(CONCAT('%',:searchKeyword,'%')) )
    AND (:department IS NULL OR :department =e.department)
    AND (CAST(:hiredDate AS LocalDate) IS NULL OR :hiredDate = e.hiredDate)
""")
    Page<EmployeeListResponseDto> getEmployeePaginated(Pageable pageable,
                                                       @Param("department") Department department,
                                                       @Param("hiredDate") LocalDate hiredDate,
                                                       @Param("searchKeyword") String searchKeyword);
}
