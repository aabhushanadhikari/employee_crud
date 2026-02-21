package com.employeedirectory.crud.entity;

import com.employeedirectory.crud.enums.Department;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "employee_seq_gen")
    @SequenceGenerator(name = "employee_seq_gen" , sequenceName = "employee_seq", allocationSize = 1)
    private Integer id;

    @Column(name = "first_name",nullable = false)
    private String firstName;

    @Column(name = "last_name",nullable = false)
    private String lastName;

    @Column(name = "email",nullable = false,unique = true)
    private String email;

    @Column(name = "phone_number",nullable = false)
    private String phoneNumber;

    @Column(name = "department",nullable = false)
    @Enumerated(EnumType.STRING)
    private Department department;

    @Column(name = "position",nullable = false)
    private String position;

    @Column(name ="hire_date",nullable = false)
    private LocalDate hiredDate;

    @Column(name = "is_active",columnDefinition = "boolean default true",nullable = false,insertable = false)
    private boolean isActive;
}
