
package com.crud.employee_management.service.implementation;

import com.crud.employee_management.dto.EmployeeRequestDTO;
import com.crud.employee_management.dto.EmployeeResponseDTO;
import com.crud.employee_management.entity.Employee;
import com.crud.employee_management.repository.EmployeeRepository;
import com.crud.employee_management.service.EmployeeService;
import com.crud.employee_management.exception.ResourceNotFoundException;
import com.crud.employee_management.exception.DuplicateResourceException;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private  EmployeeRepository employeeRepository;

    // CREATE EMPLOYEE
    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO employee) {

        // Check for duplicate email
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists: " + employee.getEmail()
            );
        }

        // Check for duplicate phone number
        if (employeeRepository.existsByPhoneNumber(employee.getPhoneNumber())) {
            throw new DuplicateResourceException(
                    "Phone number already exists: " + employee.getPhoneNumber()
            );
        }

        // Convert RequestDTO to Employee entity
        Employee employeeEntity = new Employee();

        employeeEntity.setFullName(employee.getFullName());
        employeeEntity.setEmail(employee.getEmail());
        employeeEntity.setDepartment(employee.getDepartment());
        employeeEntity.setPhoneNumber(employee.getPhoneNumber());
        employeeEntity.setPosition(employee.getPosition());
        employeeEntity.setSalary(employee.getSalary());

        // Save employee
        Employee savedEmployee = employeeRepository.save(employeeEntity);

        // Convert saved entity to ResponseDTO
        return mapToResponseDTO(savedEmployee);
    }

    // GET EMPLOYEE BY ID
    @Override
    public EmployeeResponseDTO getEmployeeById(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee", "id", employeeId
                ));

        return mapToResponseDTO(employee);
    }

    // GET ALL EMPLOYEES
    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    // UPDATE EMPLOYEE
    @Override
    public EmployeeResponseDTO updateEmployee(
            Long employeeId, EmployeeRequestDTO employee) {

        Employee existingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee", "id", employeeId
                ));

        // Check whether another employee has this email
        if (employeeRepository.existsByEmailAndIdNot(
                employee.getEmail(), employeeId)) {

            throw new DuplicateResourceException(
                    "Email already exists: " + employee.getEmail()
            );
        }

        // Check whether another employee has this phone number
        if (employeeRepository.existsByPhoneNumberAndIdNot(
                employee.getPhoneNumber(), employeeId)) {

            throw new DuplicateResourceException(
                    "Phone number already exists: " + employee.getPhoneNumber()
            );
        }

        // Update employee details
        existingEmployee.setFullName(employee.getFullName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setPhoneNumber(employee.getPhoneNumber());
        existingEmployee.setPosition(employee.getPosition());
        existingEmployee.setSalary(employee.getSalary());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return mapToResponseDTO(updatedEmployee);
    }

    // DELETE EMPLOYEE
    @Override
    public void deleteEmployee(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee", "id", employeeId
                ));

        employeeRepository.delete(employee);
    }

    // REUSABLE ENTITY TO RESPONSE DTO MAPPER
    private EmployeeResponseDTO mapToResponseDTO(Employee employee) {

        EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

        responseDTO.setId(employee.getId());
        responseDTO.setFullName(employee.getFullName());
        responseDTO.setEmail(employee.getEmail());
        responseDTO.setPhoneNumber(employee.getPhoneNumber());
        responseDTO.setDepartment(employee.getDepartment());
        responseDTO.setPosition(employee.getPosition());
        responseDTO.setSalary(employee.getSalary());
        responseDTO.setCreatedAt(employee.getCreatedAt());

        return responseDTO;
    }
}
