package com.crud.employee_management.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeResponseDTO {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String department;
    private String position;
    private BigDecimal salary;
    private LocalDateTime createdAt;

}
