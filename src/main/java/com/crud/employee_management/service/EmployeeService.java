package com.crud.employee_management.service;

import com.crud.employee_management.dto.EmployeeRequestDTO;
import com.crud.employee_management.dto.EmployeeResponseDTO;


import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employee);

    EmployeeResponseDTO getEmployeeById(Long employeeId);

    List<EmployeeResponseDTO> getAllEmployees();

    EmployeeResponseDTO updateEmployee(Long employeeId, EmployeeRequestDTO employee);

    void deleteEmployee(Long employeeId);
}
